package X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;

/* renamed from: X.1Iml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397641Iml extends AbstractC452850Hia {
    public final int[] y = {R.attr.textSize, R.attr.textColor, R.attr.gravity, R.attr.background, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginBottom, R.attr.minHeight, R.attr.layout_marginHorizontal, R.attr.fontWeight, R.attr.paddingBottom, R.attr.paddingRight, R.attr.paddingTop, R.attr.paddingLeft, R.attr.fontFamily};

    @Override // X.AbstractC452850Hia
    public final String LJIIIZ() {
        return "OriginOsCustomPermissionDialogAbility";
    }

    @Override // X.AbstractC452850Hia
    public final C452870Hic LJIIIIZZ() {
        return this.i;
    }

    @Override // X.AbstractC452850Hia
    public final String LJIIJJI(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isAvailable]mAvailable:");
        sb.append(this.h);
        C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", StringBuilderCache.release(sb));
        try {
            String strLJIILJJIL = LJIILJJIL(context);
            if (!TextUtils.equals(strLJIILJJIL, ProfileManager.VERSION)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[isAvailable]return false because superAvailable:");
                sb2.append(strLJIILJJIL);
                C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", StringBuilderCache.release(sb2));
                this.h = strLJIILJJIL;
                return strLJIILJJIL;
            }
            this.i.LIZ = C837690Wmq.LIZIZ(this.k, "dialog_padding_bottom", this.j);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[isAvailable]mSysDialogAttrs.mSysDialogButtonBottomY:");
            sb3.append(this.i.LIZ);
            C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", StringBuilderCache.release(sb3));
            C452870Hic c452870Hic = this.i;
            if (c452870Hic.LIZ < 0.0f) {
                C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogAttrs.mSysDialogButtonBottomY<0");
                this.h = "mSysDialogAttrs.mSysDialogButtonBottomY<0";
                return "mSysDialogAttrs.mSysDialogButtonBottomY<0";
            }
            c452870Hic.LJFF = C837690Wmq.LIZIZ(this.k, "permissionDialogMargin", this.j);
            if (this.i.LJFF < 0) {
                int iLIZIZ = C837690Wmq.LIZIZ(this.k, "permissionDialogWidth", this.j);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[isAvailable]permissionDialogWidth:");
                sb4.append(iLIZIZ);
                C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", StringBuilderCache.release(sb4));
                if (iLIZIZ < 0) {
                    C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", "[isAvailable]return false because dialogHorizontalMargin<0 and permissionDialogWidth<0");
                    this.h = "dialogHorizontalMargin<0 and permissionDialogWidth<0";
                    return "dialogHorizontalMargin<0 and permissionDialogWidth<0";
                }
                C452870Hic c452870Hic2 = this.i;
                c452870Hic2.LJFF = (c452870Hic2.LIZIZ - iLIZIZ) / 2;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[isAvailable]dialogHorizontalMargin:");
            sb5.append(this.i.LJFF);
            C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", StringBuilderCache.release(sb5));
            C452870Hic c452870Hic3 = this.i;
            if (c452870Hic3.LJFF < 0) {
                C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", "[isAvailable]return false because dialogHorizontalMargin<0");
                this.h = "dialogHorizontalMargin<0";
                return "dialogHorizontalMargin<0";
            }
            c452870Hic3.LJI = C837690Wmq.LIZIZ(this.k, "permission_bg_drawable_radius", this.j);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[isAvailable]mSysDialogAttrs.dialogRadius:");
            sb6.append(this.i.LJI);
            C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", StringBuilderCache.release(sb6));
            if (this.i.LJI < 0) {
                C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogAttrs.dialogRadius<0");
                this.h = "mSysDialogAttrs.dialogRadius<0";
                return "mSysDialogAttrs.dialogRadius<0";
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "VivoPermissionGrantDialog", "style", this.j);
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier <= 0) {
                C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", "[isAvailable]return false because sysDialogStyleId<0");
                this.h = "sysDialogStyleId<0";
                return "sysDialogStyleId<0";
            }
            TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier, new int[]{R.attr.background});
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            if (drawable instanceof ColorDrawable) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(((ColorDrawable) drawable).getColor());
                this.i.LJII = gradientDrawable;
            } else if (drawable instanceof GradientDrawable) {
                this.i.LJII = drawable;
            } else {
                C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", "[isAvailable]return false because sysDialogBackground is invalid");
                this.h = "sysDialogBackground is invalid";
                return "sysDialogBackground is invalid";
            }
            typedArrayObtainStyledAttributes.recycle();
            GradientDrawable gradientDrawable2 = (GradientDrawable) this.i.LJII;
            gradientDrawable2.setShape(0);
            gradientDrawable2.setCornerRadius(this.i.LJI);
            if (!TextUtils.isEmpty(this.f.LJIJJ)) {
                gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.f.LJIJJ));
            }
            this.i.LJIJJLI = C837690Wmq.LIZIZ(this.k, "padding_value_for_edge", this.j);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("[isAvailable]mSysDialogAttrs.mButtonListPaddingBottom:");
            sb7.append(this.i.LJIJJLI);
            C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", StringBuilderCache.release(sb7));
            if (this.i.LJIJJLI < 0) {
                C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogAttrs.mButtonListPaddingBottom<0");
                this.h = "mButtonListPaddingBottom<0";
                return "mButtonListPaddingBottom<0";
            }
            Resources resources = this.k.getResources();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "VivoPermissionGrantButton", "style", this.j);
            this.l = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2;
            this.f1595m = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("[isAvailable]vvPermissionGrantButtonStyleId:");
            sb8.append(this.l);
            C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", StringBuilderCache.release(sb8));
            TypedArray typedArrayObtainStyledAttributes2 = this.k.obtainStyledAttributes(this.l, this.y);
            if (typedArrayObtainStyledAttributes2.length() != this.y.length) {
                C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", "[isAvailable]return false because invalid typedArray length");
                this.h = "invalid typedArray length";
                return "invalid typedArray length";
            }
            Button button = new Button(context);
            button.setText("允许");
            C837690Wmq.LJ(button, context, resources, typedArrayObtainStyledAttributes2, this.y);
            typedArrayObtainStyledAttributes2.recycle();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
            if (layoutParams != null) {
                C452870Hic c452870Hic4 = this.i;
                int i = layoutParams.bottomMargin;
                c452870Hic4.LJIIJJI = i;
                int i2 = layoutParams.leftMargin;
                c452870Hic4.LJIIIIZZ = i2;
                int i3 = layoutParams.rightMargin;
                c452870Hic4.LJIIJ = i3;
                int i4 = layoutParams.topMargin;
                c452870Hic4.LJIIIZ = i4;
                c452870Hic4.LJIILL = i;
                c452870Hic4.LJIIL = i2;
                c452870Hic4.LJIILJJIL = i3;
                c452870Hic4.LJIILIIL = i4;
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("[isAvailable]buttonMarginBottom:");
            sb9.append(this.i.LJIIJJI);
            C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", StringBuilderCache.release(sb9));
            this.h = ProfileManager.VERSION;
            return ProfileManager.VERSION;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.cus2.di.OriginOsCustomPermissionDialogAbility", "isAvailable", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("[isAvailable]return false because exception:");
            sb10.append(th.getLocalizedMessage());
            C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", StringBuilderCache.release(sb10));
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("exception:");
            sb11.append(th.getLocalizedMessage());
            String strRelease = StringBuilderCache.release(sb11);
            this.h = strRelease;
            return strRelease;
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
        linearLayout.addView(view);
        LinearLayout linearLayout2 = new LinearLayout(googleNotificationPermissionRequestActivity);
        linearLayout2.setId(4);
        SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.bytedance.android.push.permission.boot.custom.dialog.OriginOsCustomPermissionDialogAbility.addButtonToFinalView()");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, this.i.LJIJJLI);
        linearLayout2.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
        linearLayout2.setOrientation(1);
        Button button = new Button(googleNotificationPermissionRequestActivity);
        button.setId(2);
        SceneContextHookUtil.setViewInvokePoint(button, "com.bytedance.android.push.permission.boot.custom.dialog.OriginOsCustomPermissionDialogAbility.addButtonToFinalView()");
        button.setTypeface(null, 1);
        TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(this.l, this.y);
        button.setText(LJI());
        C837690Wmq.LJ(button, googleNotificationPermissionRequestActivity, this.k.getResources(), typedArrayObtainStyledAttributes, this.y);
        typedArrayObtainStyledAttributes.recycle();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams2.topMargin = layoutParams2.bottomMargin;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams2);
        linearLayout2.addView(button);
        Button button2 = new Button(googleNotificationPermissionRequestActivity);
        button2.setId(3);
        SceneContextHookUtil.setViewInvokePoint(button2, "com.bytedance.android.push.permission.boot.custom.dialog.OriginOsCustomPermissionDialogAbility.addButtonToFinalView()");
        button2.setTypeface(null, 1);
        TypedArray typedArrayObtainStyledAttributes2 = this.k.obtainStyledAttributes(this.f1595m, this.y);
        button2.setText(LJII());
        C837690Wmq.LJ(button2, googleNotificationPermissionRequestActivity, this.k.getResources(), typedArrayObtainStyledAttributes2, this.y);
        typedArrayObtainStyledAttributes2.recycle();
        if (!AbstractC452850Hia.LJIILL()) {
            layoutParams2.leftMargin = 0;
            layoutParams2.rightMargin = 0;
            layoutParams2.width = (int) (this.i.LIZIZ * 0.54d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius(this.i.LJI);
            int defaultColor = button.getTextColors().getDefaultColor();
            gradientDrawable.setStroke(3, defaultColor);
            button.setBackground(gradientDrawable);
            button2.measure(View.MeasureSpec.makeMeasureSpec(this.i.LIZIZ, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.i.LIZJ, Integer.MIN_VALUE));
            int measuredHeight = button2.getMeasuredHeight();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[addButtonToFinalView]originRejectButtonHeight:");
            sb.append(measuredHeight);
            C0HZA.LIZIZ("OriginOsCustomPermissionDialogAbility", StringBuilderCache.release(sb));
            LinearLayout linearLayout3 = new LinearLayout(googleNotificationPermissionRequestActivity);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button2.getLayoutParams();
            layoutParams3.width = -2;
            layoutParams3.height = -2;
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
            int i2 = layoutParams3.bottomMargin;
            layoutParams3.bottomMargin = 0;
            button2.setMinimumHeight(0);
            button2.setMinHeight(0);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, measuredHeight + i2);
            layoutParams4.gravity = 49;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams4);
            C837460WmT c837460WmT = new C837460WmT(C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 8.0f));
            c837460WmT.LIZJ = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 3.0f);
            c837460WmT.invalidateSelf();
            c837460WmT.LIZLLL = i2;
            c837460WmT.invalidateSelf();
            c837460WmT.LJ = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 12.0f);
            c837460WmT.LJFF = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 5.0f);
            int iLIZ = C451610Hga.LIZ(googleNotificationPermissionRequestActivity, 10.0f);
            c837460WmT.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
            c837460WmT.setColor(defaultColor);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button2, layoutParams3);
            button2.setText(this.f.LJIJI);
            button2.setTextSize(0, button2.getTextSize() * 0.8f);
            button2.setTextColor(-1);
            button2.setBackground(c837460WmT);
            linearLayout3.addView(button2);
            linearLayout2.addView(linearLayout3);
        } else {
            linearLayout2.addView(button2);
        }
        linearLayout.addView(linearLayout2);
        super.LIZ(googleNotificationPermissionRequestActivity, linearLayout);
        return linearLayout;
    }
}
