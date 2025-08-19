package X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity;
import com.bytedance.android.push.permission.boot.model.GoogleDialogPredictResult;
import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;

/* renamed from: X.1Imo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397671Imo extends AbstractC452850Hia {
    public int B;
    public GradientDrawable C;
    public int y;
    public final int z = 12;
    public final int[] A = {R.attr.textSize, R.attr.textColor, R.attr.textAppearance, R.attr.fontFamily};

    @Override // X.AbstractC452850Hia
    public final String LJIIIZ() {
        return "MiuiOsCustomPermissionDialogAbility";
    }

    public C2397671Imo() {
        this.j = "com.lbe.security.miui";
    }

    @Override // X.AbstractC452850Hia
    public final String LJIIJJI(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isAvailable]mAvailable:");
        sb.append(this.h);
        C0HZA.LIZIZ("MiuiOsCustomPermissionDialogAbility", StringBuilderCache.release(sb));
        try {
            String strLJIILJJIL = LJIILJJIL(context);
            if (!TextUtils.equals(strLJIILJJIL, ProfileManager.VERSION)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[isAvailable]return false because superAvailable:");
                sb2.append(strLJIILJJIL);
                C0HZA.LIZIZ("MiuiOsCustomPermissionDialogAbility", StringBuilderCache.release(sb2));
                this.h = strLJIILJJIL;
                return strLJIILJJIL;
            }
            this.i.LJI = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_dialog_bg_corner_radius", this.j);
            if (this.i.LJI < 0) {
                C0HZA.LIZIZ("MiuiOsCustomPermissionDialogAbility", "[isAvailable]return false because mDialogRadius<0");
                this.h = "mDialogRadius<0";
                return "mDialogRadius<0";
            }
            Resources resources = this.k.getResources();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "miuix_appcompat_dialog_default_bg_color_light", "color", this.j));
            int iLIZIZ = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_dialog_panel_vertical_padding", this.j);
            if (iLIZIZ < 0) {
                C0HZA.LIZIZ("MiuiOsCustomPermissionDialogAbility", "[isAvailable]return false because dialogVerticalPadding<0");
                this.h = "dialogVerticalPadding<0";
                return "dialogVerticalPadding<0";
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            gradientDrawable.setCornerRadius(this.i.LJI);
            if (Build.VERSION.SDK_INT >= 29) {
                gradientDrawable.setPadding(0, iLIZIZ, 0, iLIZIZ);
            }
            C452870Hic c452870Hic = this.i;
            c452870Hic.LJII = gradientDrawable;
            c452870Hic.LIZ = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_dialog_content_margin_bottom", this.j);
            C452870Hic c452870Hic2 = this.i;
            float f = c452870Hic2.LIZ;
            if (f < 0.0f) {
                C0HZA.LIZIZ("MiuiOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogButtonBottomY<0");
                this.h = "mSysDialogButtonBottomY<0";
                return "mSysDialogButtonBottomY<0";
            }
            c452870Hic2.LJFF = (int) f;
            int iLIZIZ2 = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_dialog_button_panel_horizontal_margin", this.j);
            if (iLIZIZ2 < 0) {
                C0HZA.LIZIZ("MiuiOsCustomPermissionDialogAbility", "[isAvailable]return false because buttonGroupHorizontalPadding<0");
                this.h = "buttonGroupHorizontalPadding<0";
                return "buttonGroupHorizontalPadding<0";
            }
            C452870Hic c452870Hic3 = this.i;
            c452870Hic3.LJIILLIIL = iLIZIZ2;
            c452870Hic3.LJIIZILJ = iLIZIZ2;
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "AlertDialog.Theme.DayNight", "style", this.j);
            this.B = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier <= 0) {
                C0HZA.LIZIZ("MiuiOsCustomPermissionDialogAbility", "[isAvailable]return false because mDialogStyleId<=0");
                this.h = "mDialogStyleId<=0";
                return "mDialogStyleId<=0";
            }
            int iLIZIZ3 = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_button_height", this.j);
            this.y = iLIZIZ3;
            if (iLIZIZ3 <= 0) {
                C0HZA.LIZIZ("MiuiOsCustomPermissionDialogAbility", "[isAvailable]return false because mButtonHeight<=0");
                this.h = "mButtonHeight<=0";
                return "mButtonHeight<=0";
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "miuix_appcompat_btn_bg_color_light", "color", this.j);
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 <= 0) {
                C0HZA.LIZIZ("MiuiOsCustomPermissionDialogAbility", "[isAvailable]return false because buttonBackgroundColorId<=0");
                this.h = "buttonBackgroundColorId<=0";
                return "buttonBackgroundColorId<=0";
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2);
            int iLIZIZ4 = C837690Wmq.LIZIZ(this.k, "miuix_appcompat_button_bg_corner_radius", this.j);
            if (iLIZIZ4 < 0) {
                C0HZA.LIZIZ("MiuiOsCustomPermissionDialogAbility", "[isAvailable]return false because buttonBackgroundRadius<0");
                this.h = "buttonBackgroundRadius<0";
                return "buttonBackgroundRadius<0";
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            this.C = gradientDrawable2;
            gradientDrawable2.setShape(0);
            this.C.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            this.C.setCornerRadius(iLIZIZ4);
            this.h = ProfileManager.VERSION;
            return ProfileManager.VERSION;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.cus2.di.MiuiOsCustomPermissionDialogAbility", "isAvailable", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[isAvailable]return false because exception:");
            sb3.append(th.getLocalizedMessage());
            C0HZA.LIZIZ("MiuiOsCustomPermissionDialogAbility", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("exception:");
            sb4.append(th.getLocalizedMessage());
            String strRelease = StringBuilderCache.release(sb4);
            this.h = strRelease;
            return strRelease;
        }
    }

    @Override // X.AbstractC452850Hia
    public final View LIZ(GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity, View view) throws Resources.NotFoundException, NumberFormatException {
        int i;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        if (!this.f.LJJIIZ) {
            GradientDrawable gradientDrawable = (GradientDrawable) this.i.LJII;
            Rect rect = new Rect();
            gradientDrawable.getPadding(rect);
            if (Build.VERSION.SDK_INT >= 29) {
                gradientDrawable.setPadding(rect.left, 0, rect.right, rect.bottom);
            }
        }
        if (((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LJIILLIIL == GoogleDialogPredictResult.FIRST_SHOW) {
            i = 0;
        } else {
            i = 1;
        }
        LinearLayout linearLayout = new LinearLayout(googleNotificationPermissionRequestActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        linearLayout.addView(view);
        LinearLayout linearLayout2 = new LinearLayout(googleNotificationPermissionRequestActivity);
        linearLayout2.setId(4);
        SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.bytedance.android.push.permission.boot.custom.dialog.MiuiOsCustomPermissionDialogAbility.addButtonToFinalView()");
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        C452870Hic c452870Hic = this.i;
        linearLayout2.setPadding(c452870Hic.LJIILLIIL, c452870Hic.LJIJJ, c452870Hic.LJIIZILJ, c452870Hic.LJIJJLI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams3);
        linearLayout2.setOrientation(i);
        int i2 = this.y;
        if (i == 1) {
            layoutParams = new LinearLayout.LayoutParams(-1, i2);
        } else {
            layoutParams = new LinearLayout.LayoutParams(0, i2, 1.0f);
        }
        TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(this.B, new int[]{R.attr.buttonBarButtonStyle});
        TypedArray typedArrayObtainStyledAttributes2 = this.k.obtainStyledAttributes(Integer.parseInt(typedArrayObtainStyledAttributes.getString(0).substring(1)), this.A);
        typedArrayObtainStyledAttributes.recycle();
        Button button = new Button(googleNotificationPermissionRequestActivity);
        button.setId(3);
        SceneContextHookUtil.setViewInvokePoint(button, "com.bytedance.android.push.permission.boot.custom.dialog.MiuiOsCustomPermissionDialogAbility.addButtonToFinalView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams);
        button.setBackground(this.C);
        button.setText(LJII());
        Context context = this.k;
        C837690Wmq.LJFF(button, context, context.getResources(), typedArrayObtainStyledAttributes2, this.A, this.B);
        linearLayout2.addView(button);
        View view2 = new View(googleNotificationPermissionRequestActivity);
        if (i == 1) {
            layoutParams2 = new LinearLayout.LayoutParams(-1, C451610Hga.LIZ(googleNotificationPermissionRequestActivity, this.z));
        } else {
            layoutParams2 = new LinearLayout.LayoutParams(C451610Hga.LIZ(googleNotificationPermissionRequestActivity, this.z), this.y);
        }
        layoutParams2.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        view2.setVisibility(4);
        linearLayout2.addView(view2);
        Button button2 = new Button(googleNotificationPermissionRequestActivity);
        button2.setId(2);
        SceneContextHookUtil.setViewInvokePoint(button2, "com.bytedance.android.push.permission.boot.custom.dialog.MiuiOsCustomPermissionDialogAbility.addButtonToFinalView()");
        button2.setBackground(this.C);
        button2.setText(LJI());
        Context context2 = this.k;
        C837690Wmq.LJFF(button2, context2, context2.getResources(), typedArrayObtainStyledAttributes2, this.A, this.B);
        typedArrayObtainStyledAttributes2.recycle();
        button2.setPadding(0, 0, 0, 0);
        button.setPadding(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button2, layoutParams);
        linearLayout2.addView(button2);
        linearLayout.addView(linearLayout2);
        super.LIZ(googleNotificationPermissionRequestActivity, linearLayout);
        return linearLayout;
    }
}
