package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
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

/* renamed from: X.1Imp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397681Imp extends AbstractC452850Hia {
    public GradientDrawable A;
    public int y;
    public final int z = 12;

    @Override // X.AbstractC452850Hia
    public final String LJIIIZ() {
        return "HyperOsCustomPermissionDialogAbility";
    }

    public C2397681Imp() {
        this.j = "com.lbe.security.miui";
    }

    @Override // X.AbstractC452850Hia
    public final String LJIIJJI(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isAvailable]mAvailable:");
        sb.append(this.h);
        C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", StringBuilderCache.release(sb));
        try {
            String strLJIILJJIL = LJIILJJIL(context);
            if (!TextUtils.equals(strLJIILJJIL, ProfileManager.VERSION)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[isAvailable]return false because superAvailable:");
                sb2.append(strLJIILJJIL);
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", StringBuilderCache.release(sb2));
                this.h = strLJIILJJIL;
                return strLJIILJJIL;
            }
            this.i.LJI = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_dialog_bg_corner_radius", this.j);
            if (this.i.LJI < 0) {
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", "[isAvailable]return false because mDialogRadius<0");
                this.h = "mDialogRadius<0";
                return "mDialogRadius<0";
            }
            Resources resources = this.k.getResources();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "miuix_appcompat_dialog_default_bg_color_light", "color", this.j));
            int iLIZIZ = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_dialog_panel_vertical_padding", this.j);
            if (iLIZIZ < 0) {
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", "[isAvailable]return false because dialogVerticalPadding<0");
                this.h = "dialogVerticalPadding<0";
                return "dialogVerticalPadding<0";
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            gradientDrawable.setCornerRadius(this.i.LJI);
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                gradientDrawable.setPadding(0, iLIZIZ, 0, iLIZIZ);
            }
            C452870Hic c452870Hic = this.i;
            c452870Hic.LJII = gradientDrawable;
            c452870Hic.LIZ = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_dialog_btn_margin_horizontal", this.j);
            C452870Hic c452870Hic2 = this.i;
            float f = c452870Hic2.LIZ;
            if (f < 0.0f) {
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogButtonBottomY<0");
                this.h = "mSysDialogButtonBottomY<0";
                return "mSysDialogButtonBottomY<0";
            }
            c452870Hic2.LJFF = (int) f;
            int iLIZIZ2 = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_dialog_button_panel_horizontal_margin", this.j);
            if (iLIZIZ2 < 0) {
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", "[isAvailable]return false because buttonGroupHorizontalPadding<0");
                this.h = "buttonGroupHorizontalPadding<0";
                return "buttonGroupHorizontalPadding<0";
            }
            C452870Hic c452870Hic3 = this.i;
            c452870Hic3.LJIILLIIL = iLIZIZ2;
            c452870Hic3.LJIIZILJ = iLIZIZ2;
            int iLIZIZ3 = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_dialog_panel_horizontal_small_padding", this.j);
            if (iLIZIZ3 < 0) {
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", "[isAvailable]return false because contentPanelPaddingBottom<0");
                this.h = "contentPanelPaddingBottom<0";
                return "contentPanelPaddingBottom<0";
            }
            this.i.LJIJJ = iLIZIZ3;
            int iLIZIZ4 = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_button_height", this.j);
            this.y = iLIZIZ4;
            if (iLIZIZ4 <= 0) {
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", "[isAvailable]return false because mButtonHeight<=0");
                this.h = "mButtonHeight<=0";
                return "mButtonHeight<=0";
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "miuix_appcompat_btn_bg_color_light", "color", this.j);
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier <= 0) {
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", "[isAvailable]return false because buttonBackgroundColorId<=0");
                this.h = "buttonBackgroundColorId<=0";
                return "buttonBackgroundColorId<=0";
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            int iLIZIZ5 = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_button_bg_corner_radius", this.j);
            if (iLIZIZ5 < 0) {
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", "[isAvailable]return false because buttonBackgroundRadius<0");
                this.h = "buttonBackgroundRadius<0";
                return "buttonBackgroundRadius<0";
            }
            int iLIZIZ6 = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_button_content_safe_padding", this.j);
            if (iLIZIZ6 < 0) {
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", "[isAvailable]return false because buttonHorPadding<0");
                this.h = "buttonHorPadding<0";
                return "buttonHorPadding<0";
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            this.A = gradientDrawable2;
            gradientDrawable2.setShape(0);
            this.A.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            this.A.setCornerRadius(iLIZIZ5);
            if (i >= 29) {
                this.A.setPadding(iLIZIZ6, 0, iLIZIZ6, 0);
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "dialog_enter_duration", "integer", this.j);
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 < 0) {
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", "[isAvailable]return false because dialogEnterDurationId<0");
                this.h = "dialogEnterDurationId<0";
                return "dialogEnterDurationId<0";
            }
            int integer = this.k.getResources().getInteger(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2);
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "dialog_exit_duration", "integer", this.j);
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3 < 0) {
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", "[isAvailable]return false because dialogExitDurationId<0");
                this.h = "dialogExitDurationId<0";
                return "dialogExitDurationId<0";
            }
            int integer2 = this.k.getResources().getInteger(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[isAvailable]dialogEnterDuration:");
            sb3.append(integer);
            sb3.append(" dialogExitDuration:");
            sb3.append(integer2);
            C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", StringBuilderCache.release(sb3));
            if (this.f.LJII == 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[isAvailable]update sysDialogEnterAnimDuration to ");
                sb4.append(integer);
                C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", StringBuilderCache.release(sb4));
                this.f.LJII = integer;
            }
            this.h = ProfileManager.VERSION;
            return ProfileManager.VERSION;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.cus2.di.HyperOsCustomPermissionDialogAbility", "isAvailable", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[isAvailable]return false because exception:");
            sb5.append(th.getLocalizedMessage());
            C0HZA.LIZIZ("HyperOsCustomPermissionDialogAbility", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("exception:");
            sb6.append(th.getLocalizedMessage());
            String strRelease = StringBuilderCache.release(sb6);
            this.h = strRelease;
            return strRelease;
        }
    }

    @Override // X.AbstractC452850Hia
    public final View LIZ(GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity, View view) {
        if (!this.f.LJJIIZ) {
            GradientDrawable gradientDrawable = (GradientDrawable) this.i.LJII;
            Rect rect = new Rect();
            gradientDrawable.getPadding(rect);
            if (Build.VERSION.SDK_INT >= 29) {
                gradientDrawable.setPadding(rect.left, 0, rect.right, rect.bottom);
            }
        }
        LinearLayout linearLayout = new LinearLayout(googleNotificationPermissionRequestActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        linearLayout.addView(view);
        LinearLayout linearLayout2 = new LinearLayout(googleNotificationPermissionRequestActivity);
        linearLayout2.setId(4);
        SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.bytedance.android.push.permission.boot.custom.dialog.HyperOsCustomPermissionDialogAbility.addButtonToFinalView()");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        C452870Hic c452870Hic = this.i;
        linearLayout2.setPadding(c452870Hic.LJIILLIIL, c452870Hic.LJIJJ, c452870Hic.LJIIZILJ, c452870Hic.LJIJJLI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
        linearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, this.y, 1.0f);
        Button button = new Button(googleNotificationPermissionRequestActivity);
        button.setId(3);
        SceneContextHookUtil.setViewInvokePoint(button, "com.bytedance.android.push.permission.boot.custom.dialog.HyperOsCustomPermissionDialogAbility.addButtonToFinalView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams2);
        button.setBackground(this.A);
        button.setText(LJII());
        linearLayout2.addView(button);
        View view2 = new View(googleNotificationPermissionRequestActivity);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(C451610Hga.LIZ(googleNotificationPermissionRequestActivity, this.z), this.y);
        layoutParams3.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
        view2.setVisibility(4);
        linearLayout2.addView(view2);
        Button button2 = new Button(googleNotificationPermissionRequestActivity);
        button2.setId(2);
        SceneContextHookUtil.setViewInvokePoint(button2, "com.bytedance.android.push.permission.boot.custom.dialog.HyperOsCustomPermissionDialogAbility.addButtonToFinalView()");
        button2.setBackground(this.A);
        button2.setText(LJI());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button2, layoutParams2);
        linearLayout2.addView(button2);
        linearLayout.addView(linearLayout2);
        super.LIZ(googleNotificationPermissionRequestActivity, linearLayout);
        return linearLayout;
    }
}
