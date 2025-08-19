package X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;

/* renamed from: X.1Imj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397621Imj extends AbstractC452850Hia {
    public final int[] y = {R.attr.textSize, R.attr.textColor, R.attr.background, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.minWidth, R.attr.minHeight, R.attr.fontFamily};

    @Override // X.AbstractC452850Hia
    public final String LJIIIZ() {
        return "ColorOsCustomPermissionDialogAbility";
    }

    @Override // X.AbstractC452850Hia
    public final boolean LJIIL(View view) {
        super.LJIIL(view);
        if (AbstractC452850Hia.LJIILL()) {
            return false;
        }
        Context context = view.getContext();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, 4);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, 3);
        int height = textView.getHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onFinalDialogViewFinishShow]originRejectButtonHeight:");
        sb.append(height);
        C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", StringBuilderCache.release(sb));
        int iLIZ = C451610Hga.LIZ(context, 5.0f);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.gravity = 81;
        LinearLayout linearLayout = new LinearLayout(view.getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, height);
        layoutParams2.gravity = 49;
        layoutParams2.topMargin = layoutParams.topMargin;
        layoutParams2.bottomMargin = layoutParams.bottomMargin;
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0066FF");
        C837460WmT c837460WmT = new C837460WmT(C451610Hga.LIZ(context, 8.0f));
        c837460WmT.LIZJ = C451610Hga.LIZ(context, 3.0f);
        c837460WmT.invalidateSelf();
        c837460WmT.LIZLLL = iLIZ;
        c837460WmT.invalidateSelf();
        c837460WmT.LJ = C451610Hga.LIZ(context, 12.0f);
        c837460WmT.LJFF = C451610Hga.LIZ(context, 10.0f);
        c837460WmT.setPadding(C451610Hga.LIZ(context, 10.0f), C451610Hga.LIZ(context, 8.0f), C451610Hga.LIZ(context, 10.0f), C451610Hga.LIZ(context, 8.0f));
        c837460WmT.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        textView.setText(this.f.LJIJI);
        textView.setTextSize(0, textView.getTextSize() * 0.9f);
        textView.setTextColor(-1);
        textView.setBackground(c837460WmT);
        textView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, textView);
        linearLayout.addView(textView);
        viewGroup.addView(linearLayout);
        return true;
    }

    @Override // X.AbstractC452850Hia
    public final String LJIIJJI(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isAvailable]mAvailable:");
        sb.append(this.h);
        C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", StringBuilderCache.release(sb));
        try {
            String strLJIILJJIL = LJIILJJIL(context);
            if (!TextUtils.equals(strLJIILJJIL, ProfileManager.VERSION)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[isAvailable]return false because superAvailable:");
                sb2.append(strLJIILJJIL);
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", StringBuilderCache.release(sb2));
                this.h = strLJIILJJIL;
                return strLJIILJJIL;
            }
            String strLIZLLL = C0HI4.LIZLLL("persist.sys.permission.enable");
            if (!TextUtils.equals(strLIZLLL, "false")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[isAvailable]return false because permissionEnable is true:");
                sb3.append(strLIZLLL);
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("invalid PermissionEnable:");
                sb4.append(strLIZLLL);
                String strRelease = StringBuilderCache.release(sb4);
                this.h = strRelease;
                return strRelease;
            }
            String strLIZ = C0HJ2.LIZ(context);
            if (!TextUtils.equals(strLIZ, ProfileManager.VERSION)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[isAvailable]return false because validOpDevice:");
                sb5.append(strLIZ);
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("validOpDevice:");
                sb6.append(strLIZ);
                String strRelease2 = StringBuilderCache.release(sb6);
                this.h = strRelease2;
                return strRelease2;
            }
            if (this.k.getResources().getConfiguration().screenWidthDp >= 600) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because screenWidthDp>=BP_MEDIUM_WINDOW_BASE_WIDTH");
                this.h = "screenWidthDp>=BP_MEDIUM_WINDOW_BASE_WIDTH";
                return "screenWidthDp>=BP_MEDIUM_WINDOW_BASE_WIDTH";
            }
            TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "PermissionGrantDialog", "style", this.j), new int[]{R.attr.dialogCornerRadius, R.attr.colorBackground});
            this.i.LJI = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("[isAvailable]dialogCornerRadius:");
            sb7.append(this.i.LJI);
            C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", StringBuilderCache.release(sb7));
            if (this.i.LJI == -1) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because dialogCornerRadius is -1");
                this.h = "dialogCornerRadius is -1";
                return "dialogCornerRadius is -1";
            }
            int color = typedArrayObtainStyledAttributes.getColor(1, -1);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("[isAvailable]colorBackground:");
            sb8.append(color);
            C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", StringBuilderCache.release(sb8));
            if (color == -1) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because colorBackground is -1");
                this.h = "colorBackground is -1";
                return "colorBackground is -1";
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(color);
            float f = this.i.LJI;
            gradientDrawable.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
            this.i.LJII = gradientDrawable;
            int i = this.k.getResources().getDisplayMetrics().widthPixels;
            float fLIZIZ = C837690Wmq.LIZIZ(this.k, "oplus_grant_permissions_dialog_margin_side", this.j);
            if (fLIZIZ < 0.0f) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because oPlusGrantPermissionsDialogMarginSide<0");
                this.h = "oPlusGrantPermissionsDialogMarginSide<0";
                return "oPlusGrantPermissionsDialogMarginSide<0";
            }
            float fLIZIZ2 = C837690Wmq.LIZIZ(this.k, "permission_dialog_max_width", this.j);
            if (fLIZIZ2 < 0.0f) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because permissionDialogMaxWidth<0");
                this.h = "permissionDialogMaxWidth<0";
                return "permissionDialogMaxWidth<0";
            }
            float f2 = i;
            float f3 = f2 - (fLIZIZ * 2.0f);
            float fMin = Math.min(fLIZIZ2, f3);
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("[isAvailable]permissionDialogMaxWidth:");
            sb9.append(fLIZIZ2);
            sb9.append(" maybeDialogWidth:");
            sb9.append(f3);
            sb9.append(" finalDialogWidth:");
            sb9.append(fMin);
            C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", StringBuilderCache.release(sb9));
            this.i.LJFF = ((int) ((f2 - fMin) / 2.0f)) + C451610Hga.LIZ(context, 16.0f);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("[isAvailable]dialogHorizontalMargin:");
            sb10.append(this.i.LJFF);
            C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", StringBuilderCache.release(sb10));
            if (this.i.LJFF < 0) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because dialogHorizontalMargin<0");
                this.h = "dialogHorizontalMargin<0";
                return "dialogHorizontalMargin<0";
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "PermissionGrantButtonDenyMaterial3", "style", this.j);
            this.f1595m = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
            TypedArray typedArrayObtainStyledAttributes2 = this.k.obtainStyledAttributes(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier, this.y);
            this.i.LJIIL = typedArrayObtainStyledAttributes2.getDimensionPixelSize(5, -1);
            this.i.LJIILIIL = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, -1);
            this.i.LJIILJJIL = typedArrayObtainStyledAttributes2.getDimensionPixelSize(7, -1);
            this.i.LJIILL = typedArrayObtainStyledAttributes2.getDimensionPixelSize(8, -1);
            typedArrayObtainStyledAttributes2.recycle();
            C452870Hic c452870Hic = this.i;
            if (c452870Hic.LJIIL == -1) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogAttrs.mRejectButtonMarginLeft=-1");
                this.h = "mSysDialogAttrs.mRejectButtonMarginLeft=-1";
                return "mSysDialogAttrs.mRejectButtonMarginLeft=-1";
            }
            if (c452870Hic.LJIILIIL == -1) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because denyButtonMarginTop=-1");
                this.h = "denyButtonMarginTop=-1";
                return "denyButtonMarginTop=-1";
            }
            if (c452870Hic.LJIILJJIL == -1) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogAttrs.mRejectButtonMarginRight=-1");
                this.h = "mSysDialogAttrs.mRejectButtonMarginRight=-1";
                return "mSysDialogAttrs.mRejectButtonMarginRight=-1";
            }
            if (c452870Hic.LJIILL == -1) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogAttrs.mRejectButtonMarginBottom=-1");
                this.h = "mSysDialogAttrs.mRejectButtonMarginBottom=-1";
                return "mSysDialogAttrs.mRejectButtonMarginBottom=-1";
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "PermissionGrantButtonAllowMaterial3", "style", this.j);
            this.l = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2;
            TypedArray typedArrayObtainStyledAttributes3 = this.k.obtainStyledAttributes(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2, this.y);
            this.i.LJIIIIZZ = typedArrayObtainStyledAttributes3.getDimensionPixelSize(5, -1);
            this.i.LJIIIZ = typedArrayObtainStyledAttributes3.getDimensionPixelSize(6, -1);
            this.i.LJIIJ = typedArrayObtainStyledAttributes3.getDimensionPixelSize(7, -1);
            this.i.LJIIJJI = typedArrayObtainStyledAttributes3.getDimensionPixelSize(8, -1);
            typedArrayObtainStyledAttributes3.recycle();
            C452870Hic c452870Hic2 = this.i;
            if (c452870Hic2.LJIIIIZZ == -1) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogAttrs.mAllowButtonMarginLeft=-1");
                this.h = "mSysDialogAttrs.mAllowButtonMarginLeft=-1";
                return "mSysDialogAttrs.mAllowButtonMarginLeft=-1";
            }
            if (c452870Hic2.LJIIIZ == -1) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogAttrs.mAllowButtonMarginTop=-1");
                this.h = "mSysDialogAttrs.mAllowButtonMarginTop=-1";
                return "mSysDialogAttrs.mAllowButtonMarginTop=-1";
            }
            if (c452870Hic2.LJIIJ == -1) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogAttrs.mAllowButtonMarginRight=-1");
                this.h = "mSysDialogAttrs.mAllowButtonMarginRight=-1";
                return "mSysDialogAttrs.mAllowButtonMarginRight=-1";
            }
            if (c452870Hic2.LJIIJJI == -1) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogAttrs.mAllowButtonMarginBottom=-1");
                this.h = "mSysDialogAttrs.mAllowButtonMarginBottom=-1";
                return "mSysDialogAttrs.mAllowButtonMarginBottom=-1";
            }
            c452870Hic2.LIZ = C451610Hga.LIZ(context, 16.0f);
            this.i.LJIJJLI = this.k.obtainStyledAttributes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "PermissionGrantButtonListMaterial3", "style", this.j), new int[]{R.attr.paddingBottom}).getDimensionPixelSize(0, -1);
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("[isAvailable]buttonListPaddingBottom:");
            sb11.append(this.i.LJIJJLI);
            C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", StringBuilderCache.release(sb11));
            if (this.i.LJIJJLI == -1) {
                C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", "[isAvailable]return false because buttonListPaddingBottom is -1");
                this.h = "buttonListPaddingBottom is -1";
                return "buttonListPaddingBottom is -1";
            }
            this.h = ProfileManager.VERSION;
            return ProfileManager.VERSION;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.cus2.di.ColorOsCustomPermissionDialogAbility", "isAvailable", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("[isAvailable]return false because exception:");
            sb12.append(th.getLocalizedMessage());
            C0HZA.LIZIZ("ColorOsCustomPermissionDialogAbility", StringBuilderCache.release(sb12));
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("exception:");
            sb13.append(th.getLocalizedMessage());
            String strRelease3 = StringBuilderCache.release(sb13);
            this.h = strRelease3;
            return strRelease3;
        }
    }

    @Override // X.AbstractC452850Hia
    public final View LIZ(GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity, View view) throws Resources.NotFoundException, NumberFormatException {
        int i;
        LinearLayout linearLayout = new LinearLayout(googleNotificationPermissionRequestActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        if (this.f.LJJIIZ && (i = this.i.LJI) > 0) {
            linearLayout.setPadding(0, i, 0, 0);
        }
        if (this.i.LIZ > 0.0f) {
            linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getTop(), linearLayout.getRight(), (int) this.i.LIZ);
            this.i.LIZ = 0.0f;
        }
        linearLayout.addView(view, 0);
        LinearLayout linearLayout2 = new LinearLayout(googleNotificationPermissionRequestActivity);
        linearLayout2.setId(4);
        SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.bytedance.android.push.permission.boot.custom.dialog.ColorOsCustomPermissionDialogAbility.addButtonToFinalView()");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout2.setPadding(0, 0, 0, this.i.LJIJJLI);
        linearLayout2.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
        linearLayout2.setOrientation(1);
        LayoutInflater layoutInflater = (LayoutInflater) googleNotificationPermissionRequestActivity.getSystemService("layout_inflater");
        Button button = (Button) layoutInflater.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d06ff, (ViewGroup) null);
        button.setId(3);
        SceneContextHookUtil.setViewInvokePoint(button, "com.bytedance.android.push.permission.boot.custom.dialog.ColorOsCustomPermissionDialogAbility.addButtonToFinalView()");
        button.setText(LJII());
        Button button2 = (Button) layoutInflater.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d06ff, (ViewGroup) null);
        button2.setId(2);
        SceneContextHookUtil.setViewInvokePoint(button2, "com.bytedance.android.push.permission.boot.custom.dialog.ColorOsCustomPermissionDialogAbility.addButtonToFinalView()");
        TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(this.l, this.y);
        button2.setText(LJI());
        C837690Wmq.LJ(button2, googleNotificationPermissionRequestActivity, this.k.getResources(), typedArrayObtainStyledAttributes, this.y);
        C837690Wmq.LJ(button, googleNotificationPermissionRequestActivity, this.k.getResources(), typedArrayObtainStyledAttributes, this.y);
        typedArrayObtainStyledAttributes.recycle();
        int[] iArr = {R.attr.gravity};
        TypedArray typedArrayObtainStyledAttributes2 = this.k.obtainStyledAttributes(this.l, iArr);
        int i2 = typedArrayObtainStyledAttributes2.getInt(0, -1);
        if (i2 != -1) {
            button2.setGravity(i2);
        }
        typedArrayObtainStyledAttributes2.recycle();
        Button button3 = (Button) layoutInflater.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d06ff, (ViewGroup) null);
        TypedArray typedArrayObtainStyledAttributes3 = this.k.obtainStyledAttributes(this.f1595m, this.y);
        button3.setText(LJII());
        C837690Wmq.LJ(button3, googleNotificationPermissionRequestActivity, this.k.getResources(), typedArrayObtainStyledAttributes3, this.y);
        typedArrayObtainStyledAttributes3.recycle();
        int i3 = this.k.obtainStyledAttributes(this.l, iArr).getInt(0, -1);
        if (i3 != -1) {
            button3.setGravity(i3);
        }
        typedArrayObtainStyledAttributes2.recycle();
        button3.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(googleNotificationPermissionRequestActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(-2, -2));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        TextView textView = new TextView(googleNotificationPermissionRequestActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        textView.setText(this.f.LJIJI);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(googleNotificationPermissionRequestActivity.getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f06096b));
        textView.setTextSize(0, googleNotificationPermissionRequestActivity.getResources().getDimensionPixelSize(com.ss.android.ugc.aweme.R.dimen.__res_0x7f070332));
        textView.setGravity(17);
        frameLayout.addView(button3);
        frameLayout.addView(textView);
        if (AbstractC452850Hia.LJIILL()) {
            linearLayout2.addView(button);
            linearLayout2.addView(button2);
            linearLayout2.addView(frameLayout);
        } else {
            Drawable drawable = this.i.LJII;
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setColor(-1);
            }
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0066FF");
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) (this.i.LIZIZ * 0.54d), -2);
            layoutParams3.gravity = 17;
            layoutParams3.topMargin = ((LinearLayout.LayoutParams) button2.getLayoutParams()).topMargin;
            layoutParams3.bottomMargin = ((LinearLayout.LayoutParams) button2.getLayoutParams()).bottomMargin;
            Button button4 = new Button(googleNotificationPermissionRequestActivity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button4, layoutParams3);
            button4.setId(2);
            SceneContextHookUtil.setViewInvokePoint(button4, "com.bytedance.android.push.permission.boot.custom.dialog.ColorOsCustomPermissionDialogAbility.addButtonToFinalView()");
            button4.setText(LJI());
            button4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            int paddingTop = button2.getPaddingTop();
            button4.setPadding(button2.getPaddingLeft(), paddingTop, button2.getPaddingRight(), paddingTop);
            button4.setTextSize(0, (float) (button2.getTextSize() * 1.2d));
            button2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius(this.i.LJI);
            gradientDrawable.setStroke(5, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            button4.setBackground(gradientDrawable);
            linearLayout2.addView(button4);
            button.setVisibility(4);
            linearLayout2.addView(button);
        }
        linearLayout.addView(linearLayout2);
        super.LIZ(googleNotificationPermissionRequestActivity, linearLayout);
        return linearLayout;
    }
}
