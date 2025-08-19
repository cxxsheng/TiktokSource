package X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;

/* renamed from: X.1Imk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397631Imk extends AbstractC452850Hia {
    public int A;
    public final int[] y = {R.attr.textSize, R.attr.textColor, R.attr.textAppearance, R.attr.fontFamily};
    public int z;

    @Override // X.AbstractC452850Hia
    public final String LJIIIZ() {
        return "ColorOsV2CustomPermissionDialogAbility";
    }

    @Override // X.AbstractC452850Hia
    public final String LJIIJJI(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isAvailable]mAvailable:");
        sb.append(this.h);
        C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb));
        try {
            String strLJIILJJIL = LJIILJJIL(context);
            if (!TextUtils.equals(strLJIILJJIL, ProfileManager.VERSION)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[isAvailable]return false because superAvailable:");
                sb2.append(strLJIILJJIL);
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb2));
                this.h = strLJIILJJIL;
                return strLJIILJJIL;
            }
            String strLIZLLL = C0HI4.LIZLLL("persist.sys.permission.enable");
            if (!TextUtils.equals(strLIZLLL, "true")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[isAvailable]return false because permissionEnable is false:");
                sb3.append(strLIZLLL);
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb3));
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
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("validOpDevice:");
                sb6.append(strLIZ);
                String strRelease2 = StringBuilderCache.release(sb6);
                this.h = strRelease2;
                return strRelease2;
            }
            if (this.k.getResources().getConfiguration().screenWidthDp >= 600) {
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", "[isAvailable]return false because screenWidthDp>=BP_MEDIUM_WINDOW_BASE_WIDTH");
                this.h = "screenWidthDp>=BP_MEDIUM_WINDOW_BASE_WIDTH";
                return "screenWidthDp>=BP_MEDIUM_WINDOW_BASE_WIDTH";
            }
            this.i.LJI = C837690Wmq.LIZIZ(this.k, "coui_dialog_background_corner_radius", this.j);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("[isAvailable]dialogCornerRadius:");
            sb7.append(this.i.LJI);
            C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb7));
            if (this.i.LJI == -1) {
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", "[isAvailable]return false because dialogCornerRadius is -1");
                this.h = "dialogCornerRadius is -1";
                return "dialogCornerRadius is -1";
            }
            this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "OplusGrantPermissions.FilterTouches", "style", this.j);
            this.A = this.k.obtainStyledAttributes(this.z, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "couiColorSurface", "attr", this.j)}).getColor(0, 3);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("[isAvailable]colorBackground:");
            sb8.append(this.A);
            C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb8));
            if (this.A == 3) {
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", "[isAvailable]return false because colorBackground is translucentColor");
                this.h = "colorBackground is translucentColor";
                return "colorBackground is translucentColor";
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(this.A);
            gradientDrawable.setCornerRadius(this.i.LJI);
            C452870Hic c452870Hic = this.i;
            c452870Hic.LJII = gradientDrawable;
            c452870Hic.LJIJJLI = C451610Hga.LIZ(context, 14.0f);
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("[isAvailable]mButtonListPaddingBottom:");
            sb9.append(this.i.LJIJJLI);
            C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb9));
            int i = this.k.getResources().getDisplayMetrics().widthPixels;
            float fLIZIZ = C837690Wmq.LIZIZ(this.k, "oplus_grant_permissions_dialog_margin_side", this.j);
            if (fLIZIZ < 0.0f) {
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", "[isAvailable]return false because oPlusGrantPermissionsDialogMarginSide<0");
                this.h = "oPlusGrantPermissionsDialogMarginSide<0";
                return "oPlusGrantPermissionsDialogMarginSide<0";
            }
            float fLIZIZ2 = C837690Wmq.LIZIZ(this.k, "permission_dialog_max_width", this.j);
            if (fLIZIZ2 < 0.0f) {
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", "[isAvailable]return false because permissionDialogMaxWidth<0");
                this.h = "permissionDialogMaxWidth<0";
                return "permissionDialogMaxWidth<0";
            }
            float f = i;
            float f2 = f - (fLIZIZ * 2.0f);
            float fMin = Math.min(fLIZIZ2, f2);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("[isAvailable]permissionDialogMaxWidth:");
            sb10.append(fLIZIZ2);
            sb10.append(" maybeDialogWidth:");
            sb10.append(f2);
            sb10.append(" finalDialogWidth:");
            sb10.append(fMin);
            C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb10));
            this.i.LJFF = (int) ((f - fMin) / 2.0f);
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("[isAvailable]dialogHorizontalMargin:");
            sb11.append(this.i.LJFF);
            C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb11));
            if (this.i.LJFF < 0) {
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", "[isAvailable]return false because dialogHorizontalMargin<0");
                this.h = "dialogHorizontalMargin<0";
                return "dialogHorizontalMargin<0";
            }
            this.f1595m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "OplusPermissionGrantButtonDeny", "style", this.j);
            this.k.obtainStyledAttributes(this.f1595m, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "drawableColor", "attr", this.j), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "drawableRadius", "attr", this.j)}).recycle();
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "OplusPermissionGrantButtonAllow", "style", this.j);
            this.i.LIZ = C451610Hga.LIZ(context, 24.0f);
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("[isAvailable]mSysDialogButtonBottomY:");
            sb12.append(this.i.LIZ);
            C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb12));
            this.h = ProfileManager.VERSION;
            return ProfileManager.VERSION;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.cus2.di.ColorOsV2CustomPermissionDialogAbility", "isAvailable", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("[isAvailable]return false because exception:");
            sb13.append(th.getLocalizedMessage());
            C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb13));
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("exception:");
            sb14.append(th.getLocalizedMessage());
            String strRelease3 = StringBuilderCache.release(sb14);
            this.h = strRelease3;
            return strRelease3;
        }
    }

    public static void LJIILLIIL(GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity, Button button) {
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).bottomMargin = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 8.0f);
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).bottomMargin = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 8.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams);
    }

    @Override // X.AbstractC452850Hia
    public final View LIZ(GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity, View view) throws Resources.NotFoundException, NumberFormatException {
        int i;
        LayoutInflater layoutInflater = (LayoutInflater) googleNotificationPermissionRequestActivity.getSystemService("layout_inflater");
        LinearLayout linearLayout = new LinearLayout(googleNotificationPermissionRequestActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        if (this.f.LJJIIZ && (i = this.i.LJI) > 0) {
            linearLayout.setPadding(0, i, 0, 0);
        }
        linearLayout.addView(view);
        LinearLayout linearLayout2 = new LinearLayout(googleNotificationPermissionRequestActivity);
        linearLayout2.setId(4);
        SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.bytedance.android.push.permission.boot.custom.dialog.ColorOsV2CustomPermissionDialogAbility.addButtonToFinalView()");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, this.i.LJIJJLI);
        linearLayout2.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
        linearLayout2.setOrientation(1);
        Button button = (Button) layoutInflater.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0700, (ViewGroup) null);
        button.setId(3);
        SceneContextHookUtil.setViewInvokePoint(button, "com.bytedance.android.push.permission.boot.custom.dialog.ColorOsV2CustomPermissionDialogAbility.addButtonToFinalView()");
        button.setText(LJII());
        int[] iArr = {R.attr.paddingLeft, R.attr.paddingRight, R.attr.layout_width, R.attr.layout_height, R.attr.minWidth, R.attr.minHeight};
        TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(this.l, iArr);
        Button button2 = (Button) layoutInflater.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0700, (ViewGroup) null);
        button2.setId(2);
        SceneContextHookUtil.setViewInvokePoint(button2, "com.bytedance.android.push.permission.boot.custom.dialog.ColorOsV2CustomPermissionDialogAbility.addButtonToFinalView()");
        TypedArray typedArrayObtainStyledAttributes2 = this.k.obtainStyledAttributes(this.l, this.y);
        button2.setText(LJI());
        Context context = this.k;
        C837690Wmq.LJFF(button2, context, context.getResources(), typedArrayObtainStyledAttributes2, this.y, this.z);
        typedArrayObtainStyledAttributes2.recycle();
        Context context2 = this.k;
        C837690Wmq.LJFF(button2, context2, context2.getResources(), typedArrayObtainStyledAttributes, iArr, this.z);
        typedArrayObtainStyledAttributes.recycle();
        Button button3 = (Button) layoutInflater.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0700, (ViewGroup) null);
        button3.setId(3);
        SceneContextHookUtil.setViewInvokePoint(button3, "com.bytedance.android.push.permission.boot.custom.dialog.ColorOsV2CustomPermissionDialogAbility.addButtonToFinalView()");
        button3.setText(LJII());
        TypedArray typedArrayObtainStyledAttributes3 = this.k.obtainStyledAttributes(this.f1595m, this.y);
        TypedArray typedArrayObtainStyledAttributes4 = this.k.obtainStyledAttributes(this.f1595m, iArr);
        Context context3 = this.k;
        C837690Wmq.LJFF(button3, context3, context3.getResources(), typedArrayObtainStyledAttributes3, this.y, this.z);
        Context context4 = this.k;
        C837690Wmq.LJFF(button3, context4, context4.getResources(), typedArrayObtainStyledAttributes4, iArr, this.z);
        Context context5 = this.k;
        C837690Wmq.LJFF(button, context5, context5.getResources(), typedArrayObtainStyledAttributes3, this.y, this.z);
        Context context6 = this.k;
        C837690Wmq.LJFF(button, context6, context6.getResources(), typedArrayObtainStyledAttributes4, iArr, this.z);
        typedArrayObtainStyledAttributes3.recycle();
        typedArrayObtainStyledAttributes4.recycle();
        button.setBackground(null);
        button2.setBackground(null);
        button3.setBackground(null);
        button2.setTypeface(null, 1);
        LJIILLIIL(googleNotificationPermissionRequestActivity, button2);
        LJIILLIIL(googleNotificationPermissionRequestActivity, button);
        linearLayout2.addView(button2);
        if (!AbstractC452850Hia.LJIILL()) {
            int i2 = this.f.LJJIJIIJIL;
            if (i2 == 1) {
                int defaultColor = button2.getTextColors().getDefaultColor();
                button2.setTextColor(-1);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(defaultColor);
                gradientDrawable.setCornerRadius(this.i.LJI);
                button2.setBackground(gradientDrawable);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button2.getLayoutParams();
                layoutParams2.topMargin = layoutParams2.bottomMargin;
                layoutParams2.leftMargin = 0;
                layoutParams2.rightMargin = 0;
                layoutParams2.width = (int) (this.i.LIZIZ * 0.59d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button2, layoutParams2);
                button2.measure(View.MeasureSpec.makeMeasureSpec(this.i.LIZIZ, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.i.LIZJ, Integer.MIN_VALUE));
                int measuredHeight = button2.getMeasuredHeight();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[addButtonToFinalView]originRejectButtonHeight:");
                sb.append(measuredHeight);
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb));
                LinearLayout linearLayout3 = new LinearLayout(googleNotificationPermissionRequestActivity);
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button.getLayoutParams();
                layoutParams3.width = -2;
                layoutParams3.height = -2;
                layoutParams3.leftMargin = 0;
                layoutParams3.rightMargin = 0;
                int i3 = layoutParams3.bottomMargin;
                layoutParams3.bottomMargin = 0;
                button.setMinimumHeight(0);
                button.setMinHeight(0);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, measuredHeight + i3);
                layoutParams4.gravity = 49;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams3);
                button.setText(this.f.LJIJI);
                button.setTextSize(0, button.getTextSize() * 0.8f);
                button.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B7B7B7"));
                linearLayout3.addView(button);
                linearLayout2.addView(linearLayout3);
            } else if (i2 == 2) {
                int defaultColor2 = button2.getTextColors().getDefaultColor();
                button2.setTextColor(-1);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setColor(defaultColor2);
                gradientDrawable2.setCornerRadius(this.i.LJI);
                button2.setBackground(gradientDrawable2);
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) button2.getLayoutParams();
                layoutParams5.topMargin = layoutParams5.bottomMargin;
                layoutParams5.leftMargin = 0;
                layoutParams5.rightMargin = 0;
                layoutParams5.width = (int) (this.i.LIZIZ * 0.59d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button2, layoutParams5);
                button2.measure(View.MeasureSpec.makeMeasureSpec(this.i.LIZIZ, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.i.LIZJ, Integer.MIN_VALUE));
                int measuredHeight2 = button2.getMeasuredHeight();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[addButtonToFinalView]originRejectButtonHeight:");
                sb2.append(measuredHeight2);
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb2));
                LinearLayout linearLayout4 = new LinearLayout(googleNotificationPermissionRequestActivity);
                LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) button.getLayoutParams();
                layoutParams6.width = -2;
                layoutParams6.height = -2;
                layoutParams6.leftMargin = 0;
                layoutParams6.rightMargin = 0;
                int i4 = layoutParams6.bottomMargin;
                layoutParams6.bottomMargin = 0;
                button.setMinimumHeight(0);
                button.setMinHeight(0);
                LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, measuredHeight2 + i4);
                layoutParams7.gravity = 49;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout4, layoutParams7);
                C837460WmT c837460WmT = new C837460WmT(C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 8.0f));
                c837460WmT.LIZJ = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 3.0f);
                c837460WmT.invalidateSelf();
                c837460WmT.LIZLLL = i4;
                c837460WmT.invalidateSelf();
                c837460WmT.LJ = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 12.0f);
                c837460WmT.LJFF = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 10.0f);
                int iLIZ = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 10.0f);
                c837460WmT.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
                c837460WmT.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F6F6F6"));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams6);
                button.setText(this.f.LJIJI);
                button.setTextSize(0, button.getTextSize() * 0.9f);
                button.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                button.setBackground(c837460WmT);
                linearLayout4.addView(button);
                linearLayout2.addView(linearLayout4);
            } else {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setShape(0);
                gradientDrawable3.setColor(0);
                gradientDrawable3.setCornerRadius(this.i.LJI);
                int defaultColor3 = button2.getTextColors().getDefaultColor();
                gradientDrawable3.setStroke(3, defaultColor3);
                button2.setBackground(gradientDrawable3);
                LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) button2.getLayoutParams();
                layoutParams8.topMargin = layoutParams8.bottomMargin;
                layoutParams8.leftMargin = 0;
                layoutParams8.rightMargin = 0;
                layoutParams8.width = (int) (this.i.LIZIZ * 0.54d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button2, layoutParams8);
                button2.measure(View.MeasureSpec.makeMeasureSpec(this.i.LIZIZ, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.i.LIZJ, Integer.MIN_VALUE));
                int measuredHeight3 = button2.getMeasuredHeight();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[addButtonToFinalView]originRejectButtonHeight:");
                sb3.append(measuredHeight3);
                C0HZA.LIZIZ("ColorOsV2CustomPermissionDialogAbility", StringBuilderCache.release(sb3));
                LinearLayout linearLayout5 = new LinearLayout(googleNotificationPermissionRequestActivity);
                LinearLayout.LayoutParams layoutParams9 = (LinearLayout.LayoutParams) button.getLayoutParams();
                layoutParams9.width = -2;
                layoutParams9.height = -2;
                layoutParams9.leftMargin = 0;
                layoutParams9.rightMargin = 0;
                int i5 = layoutParams9.bottomMargin;
                layoutParams9.bottomMargin = 0;
                button.setMinimumHeight(0);
                button.setMinHeight(0);
                LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, measuredHeight3 + i5);
                layoutParams10.gravity = 49;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout5, layoutParams10);
                C837460WmT c837460WmT2 = new C837460WmT(C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 8.0f));
                c837460WmT2.LIZJ = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 3.0f);
                c837460WmT2.invalidateSelf();
                c837460WmT2.LIZLLL = i5;
                c837460WmT2.invalidateSelf();
                c837460WmT2.LJ = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 12.0f);
                c837460WmT2.LJFF = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 10.0f);
                int iLIZ2 = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 10.0f);
                c837460WmT2.setPadding(iLIZ2, iLIZ2, iLIZ2, iLIZ2);
                c837460WmT2.setColor(defaultColor3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams9);
                button.setText(this.f.LJIJI);
                button.setTextSize(0, button.getTextSize() * 0.8f);
                button.setTextColor(-1);
                button.setBackground(c837460WmT2);
                linearLayout5.addView(button);
                linearLayout2.addView(linearLayout5);
            }
        } else {
            linearLayout2.addView(button);
        }
        linearLayout.addView(linearLayout2);
        super.LIZ(googleNotificationPermissionRequestActivity, linearLayout);
        return linearLayout;
    }
}
