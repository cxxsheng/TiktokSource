package X;

import Y.ACListenerS213S0000000_53;
import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity;
import com.bytedance.android.push.permission.boot.model.GoogleDialogPredictResult;
import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.1Imm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2397651Imm extends AbstractC452850Hia {
    public int A;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f5043J;
    public int K;
    public C2397691Imq L;
    public int z;
    public final int[] y = {R.attr.layout_marginTop, R.attr.minHeight};
    public int B = -1;
    public int C = -1;
    public int D = -1;
    public int E = -1;
    public int F = -1;

    @Override // X.AbstractC452850Hia
    public String LJIIIZ() {
        return "MagicOsCustomPermissionDialogAbility";
    }

    public int LJIILLIIL(LinearLayout linearLayout) {
        C452870Hic c452870Hic = this.i;
        int i = c452870Hic.LIZIZ - (c452870Hic.LJFF * 2);
        int i2 = (this.C * 2) + this.A;
        int paddingStart = linearLayout.getPaddingStart() + linearLayout.getPaddingEnd();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getOrientation]dialogWidth：");
        sb.append(i);
        sb.append(" buttonSpaceWidth:");
        sb.append(i2);
        sb.append(" buttonListHorPadding:");
        sb.append(paddingStart);
        sb.append(" usefulWidth:");
        sb.append(((i - paddingStart) - i2) / 2);
        C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb));
        int childCount = linearLayout.getChildCount();
        int i3 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = linearLayout.getChildAt(i4);
            if (childAt.getVisibility() == 0 && (childAt instanceof TextView)) {
                i3++;
                if (i3 > 2) {
                    return 1;
                }
                TextView textView = (TextView) childAt;
                int paddingStart2 = textView.getPaddingStart() + textView.getPaddingEnd();
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    paddingStart2 = paddingStart2 + marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
                }
                float fMeasureText = textView.getPaint().measureText(textView.getText().toString().toUpperCase(Locale.getDefault()));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[getOrientation]paddingHorizontalOfButton:");
                sb2.append(paddingStart2);
                sb2.append(" textWidth:");
                sb2.append(fMeasureText);
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb2));
                if (fMeasureText >= r7 - paddingStart2) {
                    return 1;
                }
            }
        }
        return 0;
    }

    @Override // X.AbstractC452850Hia
    public String LJIIJJI(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isAvailable]mAvailable:");
        sb.append(this.h);
        C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb));
        try {
            String strLJIILJJIL = LJIILJJIL(context);
            if (!TextUtils.equals(strLJIILJJIL, ProfileManager.VERSION)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[isAvailable]return false because superAvailable:");
                sb2.append(strLJIILJJIL);
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb2));
                this.h = strLJIILJJIL;
                return strLJIILJJIL;
            }
            C2397691Imq c2397691Imq = (C2397691Imq) C0HW1.LIZ(C2397691Imq.class, this.f.LJJIJIIJI);
            this.L = c2397691Imq;
            if (c2397691Imq == null) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mMagicOsExtraConfig is null");
                this.h = "mMagicOsExtraConfig is null";
                return "mMagicOsExtraConfig is null";
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "Hn.PermissionGrantSingleton", "style", this.j);
            int[] iArr = {R.attr.paddingTop, R.attr.paddingBottom, R.attr.paddingStart, R.attr.paddingEnd};
            TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier, iArr);
            this.i.LIZ = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
            if (this.i.LIZ == -1.0f) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogButtonBottomY is -1");
                this.h = "mSysDialogButtonBottomY is -1";
                return "mSysDialogButtonBottomY is -1";
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1);
            if (dimensionPixelSize != dimensionPixelSize2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[isAvailable]return false because dialogPaddingStart!=dialogPaddingEnd,dialogPaddingStart:");
                sb3.append(dimensionPixelSize);
                sb3.append(" dialogPaddingEnd:");
                sb3.append(dimensionPixelSize2);
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb3));
                this.h = "dialogPaddingStart!=dialogPaddingEnd";
                return "dialogPaddingStart!=dialogPaddingEnd";
            }
            this.i.LJFF = dimensionPixelSize;
            if (dimensionPixelSize == -1) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mDialogHorizontalMargin is -1");
                this.h = "mDialogHorizontalMargin is -1";
                return "mDialogHorizontalMargin is -1";
            }
            this.i.LJII = this.k.obtainStyledAttributes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "HnPermissionGrantDialog", "style", this.j), new int[]{R.attr.background}).getDrawable(0);
            C452870Hic c452870Hic = this.i;
            if (c452870Hic.LJII == null) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because dialogBackgroundDrawable is null");
                this.h = "dialogBackgroundDrawable is null";
                return "dialogBackgroundDrawable is null";
            }
            c452870Hic.LJI = C837690Wmq.LIZIZ(this.k, "magic_corner_radius_dialog", this.j);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[isAvailable]dialogCornerRadius:");
            sb4.append(this.i.LJI);
            C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb4));
            if (this.i.LJI == -1) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because dialogCornerRadius is -1");
                this.h = "dialogCornerRadius is -1";
                return "dialogCornerRadius is -1";
            }
            TypedArray typedArrayObtainStyledAttributes2 = this.k.obtainStyledAttributes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "Hn.PermissionGrantButtonList", "style", this.j), iArr);
            this.i.LJIJJ = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1);
            this.i.LJIJJLI = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, -1);
            this.i.LJIILLIIL = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, -1);
            this.i.LJIIZILJ = typedArrayObtainStyledAttributes2.getDimensionPixelSize(3, -1);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[isAvailable]mButtonListPaddingStart:");
            sb5.append(this.i.LJIILLIIL);
            sb5.append(" mButtonListPaddingEnd:");
            sb5.append(this.i.LJIIZILJ);
            C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb5));
            C452870Hic c452870Hic2 = this.i;
            if (c452870Hic2.LJIJJLI == -1) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mButtonListPaddingBottom is -1");
                this.h = "mButtonListPaddingBottom is -1";
                return "mButtonListPaddingBottom is -1";
            }
            if (c452870Hic2.LJIJJ == -1) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mButtonListPaddingTop is -1");
                this.h = "mButtonListPaddingTop is -1";
                return "mButtonListPaddingTop is -1";
            }
            if (c452870Hic2.LJIILLIIL == -1) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mButtonListPaddingStart is -1");
                this.h = "mButtonListPaddingStart is -1";
                return "mButtonListPaddingStart is -1";
            }
            if (c452870Hic2.LJIIZILJ == -1) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mButtonListPaddingEnd is -1");
                this.h = "mButtonListPaddingEnd is -1";
                return "mButtonListPaddingEnd is -1";
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "Hn.PermissionGrantButtonDeny", "style", this.j);
            this.f1595m = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2;
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 <= 0) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mRejectButtonStyleId<0");
                this.h = "mRejectButtonStyleId<0";
                return "mRejectButtonStyleId<0";
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "Hn.PermissionGrantButtonAllow", "style", this.j);
            this.l = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3;
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3 <= 0) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mGrantButtonStyleId<0");
                this.h = "mGrantButtonStyleId<0";
                return "mGrantButtonStyleId<0";
            }
            this.i.LJIL = this.k.obtainStyledAttributes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "Hn.PermissionGrantButton", "style", this.j), new int[]{R.attr.layout_marginTop}).getDimensionPixelSize(0, -1);
            if (this.i.LJIL <= 0) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mButtonMarginTop<0");
                this.h = "mButtonMarginTop<0";
                return "mButtonMarginTop<0";
            }
            this.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "parentPanel", "id", "android");
            this.f5043J = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "button1", "id", "android");
            this.K = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "button2", "id", "android");
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "androidhnext:style/Theme.Magic.Dialog", null, null);
            this.H = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier4;
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier4 <= 0) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogStyleId<0");
                this.h = "mSysDialogStyleId<0";
                return "mSysDialogStyleId<0";
            }
            this.A = C837690Wmq.LIZIZ(this.k, this.L.LIZ, this.j);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[isAvailable]mSpaceBetweenButtonWidth:");
            sb6.append(this.A);
            C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb6));
            if (this.A < 0) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mSpaceBetweenButton<0");
                this.h = "mSpaceBetweenButton<0";
                return "mSpaceBetweenButton<0";
            }
            if (!TextUtils.isEmpty(this.L.LIZIZ)) {
                int iLIZIZ = C837690Wmq.LIZIZ(this.k, this.L.LIZIZ, this.j);
                this.B = iLIZIZ;
                if (iLIZIZ < 0) {
                    C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mSpaceBetweenButtonHeight<0");
                    this.h = "mSpaceBetweenButtonHeight<0";
                    return "mSpaceBetweenButtonHeight<0";
                }
            }
            if (!TextUtils.isEmpty(this.L.LIZJ)) {
                int iLIZIZ2 = C837690Wmq.LIZIZ(this.k, this.L.LIZJ, this.j);
                this.C = iLIZIZ2;
                if (iLIZIZ2 < 0) {
                    C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mSpaceBetweenButtonMarginHor<0");
                    this.h = "mSpaceBetweenButtonMarginHor<0";
                    return "mSpaceBetweenButtonMarginHor<0";
                }
            }
            if (!TextUtils.isEmpty(this.L.LIZLLL)) {
                int iLIZIZ3 = C837690Wmq.LIZIZ(this.k, this.L.LIZLLL, this.j);
                this.D = iLIZIZ3;
                if (iLIZIZ3 < 0) {
                    C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mSpaceBetweenButtonMarginBottom<0");
                    this.h = "mSpaceBetweenButtonMarginBottom<0";
                    return "mSpaceBetweenButtonMarginBottom<0";
                }
            }
            if (!TextUtils.isEmpty(this.L.LJ)) {
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), this.L.LJ, "color", this.j);
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier5 < 0) {
                    C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mSpaceBetweenButtonBackgroundColorId<0");
                    this.h = "mSpaceBetweenButtonBackgroundColorId<0";
                    return "mSpaceBetweenButtonBackgroundColorId<0";
                }
                this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.k.getResources(), iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier5);
            }
            if (!TextUtils.isEmpty(this.L.LJFF)) {
                int iLIZIZ4 = C837690Wmq.LIZIZ(this.k, this.L.LJFF, this.j);
                this.E = iLIZIZ4;
                if (iLIZIZ4 < 0) {
                    C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mHorButtonListPaddingHor<0");
                    this.h = "mHorButtonListPaddingHor<0";
                    return "mHorButtonListPaddingHor<0";
                }
            }
            if (!TextUtils.isEmpty(this.L.LJI)) {
                int iLIZIZ5 = C837690Wmq.LIZIZ(this.k, this.L.LJI, this.j);
                this.F = iLIZIZ5;
                if (iLIZIZ5 < 0) {
                    C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mVerButtonListPaddingHor<0");
                    this.h = "mVerButtonListPaddingHor<0";
                    return "mVerButtonListPaddingHor<0";
                }
            }
            int i = Integer.parseInt(this.k.obtainStyledAttributes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "Hn.Theme.PermissionGrantDialog", "style", this.j), new int[]{R.attr.buttonStyle}).getString(0).substring(1));
            this.z = i;
            if (i <= 0) {
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogButtonStyleId<0");
                this.h = "mSysDialogButtonStyleId<0";
                return "mSysDialogButtonStyleId<0";
            }
            Map<String, String> map = this.f.LJIIZILJ;
            if (map == null) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because agreeButtonText for orientation map is null");
                this.h = "agreeButtonText for orientation is null";
                return "agreeButtonText for orientation is null";
            }
            GoogleDialogPredictResult googleDialogPredictResult = GoogleDialogPredictResult.FIRST_SHOW;
            if (TextUtils.isEmpty(map.get(googleDialogPredictResult.showType))) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because first agree button text for orientation is null");
                this.h = "first agree button text for orientation is null";
                return "first agree button text for orientation is null";
            }
            GoogleDialogPredictResult googleDialogPredictResult2 = GoogleDialogPredictResult.SECOND_SHOW;
            if (TextUtils.isEmpty(map.get(googleDialogPredictResult2.showType))) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because second agree button text for orientation is null");
                this.h = "second agree button text for orientation is null";
                return "second agree button text for orientation is null";
            }
            Map<String, String> map2 = this.f.LJIJ;
            if (map2 == null) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because rejectButtonText map for orientation is null");
                this.h = "rejectButtonText for orientation is null";
                return "rejectButtonText for orientation is null";
            }
            if (TextUtils.isEmpty(map2.get(googleDialogPredictResult.showType))) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because first reject button text for orientation is null");
                this.h = "first reject text for orientation is null";
                return "first reject text for orientation is null";
            }
            if (TextUtils.isEmpty(map2.get(googleDialogPredictResult2.showType))) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because second reject button text for orientation is null");
                this.h = "second reject text for orientation is null";
                return "second reject text for orientation is null";
            }
            this.h = ProfileManager.VERSION;
            return ProfileManager.VERSION;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.cus2.di.MagicOsCustomPermissionDialogAbility", "isAvailable", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("[isAvailable]return false because exception:");
            sb7.append(th.getLocalizedMessage());
            C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("exception:");
            sb8.append(th.getLocalizedMessage());
            String strRelease = StringBuilderCache.release(sb8);
            this.h = strRelease;
            return strRelease;
        }
    }

    @Override // X.AbstractC452850Hia
    public final View LIZ(GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity, View view) throws Resources.NotFoundException, NumberFormatException {
        int i;
        int i2;
        GradientDrawable gradientDrawable;
        AlertDialog.Builder builder = new AlertDialog.Builder(googleNotificationPermissionRequestActivity, this.H);
        builder.setPositiveButton(LJI(), new ACListenerS213S0000000_53(0));
        builder.setNegativeButton(LJII(), new ACListenerS213S0000000_53(1));
        AlertDialog alertDialogCreate = builder.create();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
        View view2 = (View) alertDialogCreate.findViewById(this.I).getParent().getParent().getParent();
        if (!TextUtils.isEmpty(this.f.LJIJJ) && (gradientDrawable = (GradientDrawable) ((DrawableWrapper) view2.getBackground()).getDrawable()) != null && gradientDrawable.getColorFilter() != null) {
            Drawable drawable = this.i.LJII;
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.f.LJIJJ));
            }
        }
        view2.setVisibility(4);
        Button button = (Button) alertDialogCreate.findViewById(this.f5043J);
        button.setId(2);
        SceneContextHookUtil.setViewInvokePoint(button, "com.bytedance.android.push.permission.boot.custom.dialog.MagicOsCustomPermissionDialogAbility.addButtonToFinalView()");
        Button button2 = (Button) alertDialogCreate.findViewById(this.K);
        button2.setId(3);
        SceneContextHookUtil.setViewInvokePoint(button2, "com.bytedance.android.push.permission.boot.custom.dialog.MagicOsCustomPermissionDialogAbility.addButtonToFinalView()");
        int defaultColor = button.getTextColors().getDefaultColor();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[addButtonToFinalView]sysDialogButtonTextColor:");
        sb.append(defaultColor);
        C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb));
        alertDialogCreate.dismiss();
        LinearLayout linearLayout = new LinearLayout(googleNotificationPermissionRequestActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        if (this.f.LJJIIZ && (i2 = this.i.LJI) > 0) {
            linearLayout.setPadding(0, i2, 0, 0);
        }
        linearLayout.addView(view, 0);
        LinearLayout linearLayout2 = new LinearLayout(googleNotificationPermissionRequestActivity);
        linearLayout2.setId(4);
        SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.bytedance.android.push.permission.boot.custom.dialog.MagicOsCustomPermissionDialogAbility.addButtonToFinalView()");
        linearLayout2.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) button.getParent(), button);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) button2.getParent(), button2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        C452870Hic c452870Hic = this.i;
        linearLayout2.setPadding(c452870Hic.LJIILLIIL, c452870Hic.LJIJJ, c452870Hic.LJIIZILJ, c452870Hic.LJIJJLI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
        View view3 = new View(googleNotificationPermissionRequestActivity);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.A, this.B);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
        view3.setVisibility(8);
        layoutParams2.gravity = 80;
        if (!TextUtils.isEmpty(this.L.LJ)) {
            view3.setBackgroundColor(this.G);
        }
        int i3 = this.C;
        if (i3 > -1) {
            layoutParams2.setMargins(i3, 0, i3, 0);
        }
        int i4 = this.D;
        if (i4 > -1) {
            layoutParams2.bottomMargin = i4;
        }
        int[] iArr = {R.attr.paddingStart, R.attr.paddingEnd, R.attr.paddingTop, R.attr.paddingBottom};
        TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(this.z, iArr);
        linearLayout2.addView(button2);
        linearLayout2.addView(view3);
        linearLayout2.addView(button);
        TypedArray typedArrayObtainStyledAttributes2 = this.k.obtainStyledAttributes(this.l, this.y);
        C837690Wmq.LJ(button, googleNotificationPermissionRequestActivity, this.k.getResources(), typedArrayObtainStyledAttributes2, this.y);
        typedArrayObtainStyledAttributes2.recycle();
        button.setVisibility(0);
        TypedArray typedArrayObtainStyledAttributes3 = this.k.obtainStyledAttributes(this.f1595m, this.y);
        C837690Wmq.LJ(button2, googleNotificationPermissionRequestActivity, this.k.getResources(), typedArrayObtainStyledAttributes3, this.y);
        typedArrayObtainStyledAttributes3.recycle();
        C837690Wmq.LJ(button, googleNotificationPermissionRequestActivity, this.k.getResources(), typedArrayObtainStyledAttributes, iArr);
        C837690Wmq.LJ(button2, googleNotificationPermissionRequestActivity, this.k.getResources(), typedArrayObtainStyledAttributes, iArr);
        typedArrayObtainStyledAttributes.recycle();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) googleNotificationPermissionRequestActivity.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[isAvailable]widthPixels:");
        sb2.append(displayMetrics.widthPixels);
        sb2.append(" heightPixels:");
        sb2.append(displayMetrics.heightPixels);
        C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb2));
        GoogleDialogPredictResult googleDialogPredictResult = ((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LJIILLIIL;
        if (googleDialogPredictResult != null && googleDialogPredictResult.canShow()) {
            button.setText(this.f.LJIIZILJ.get(googleDialogPredictResult.showType));
            GoogleDialogPredictResult googleDialogPredictResult2 = ((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LJIILLIIL;
            if (googleDialogPredictResult2 != null && googleDialogPredictResult2.canShow()) {
                button2.setText(this.f.LJIJ.get(googleDialogPredictResult2.showType));
                int iLJIILLIIL = LJIILLIIL(linearLayout2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[addButtonToFinalView]orientation：");
                sb3.append(iLJIILLIIL);
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb3));
                linearLayout2.setOrientation(iLJIILLIIL);
                button.setText(LJI());
                button2.setText(LJII());
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button.getLayoutParams();
                layoutParams3.setMargins(0, this.i.LJIL, 0, 0);
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) button2.getLayoutParams();
                layoutParams4.setMargins(0, this.i.LJIL, 0, 0);
                if (iLJIILLIIL == 0) {
                    if (this.f.LJII == 0) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[addButtonToFinalView]update sysDialogEnterAnimDuration to ");
                        sb4.append(this.L.LJII);
                        C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb4));
                        this.f.LJII = this.L.LJII;
                    }
                    i = this.E;
                    layoutParams3.width = 0;
                    layoutParams3.weight = 1.0f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams3);
                    button.setGravity(17);
                    button2.setGravity(17);
                    button.setForegroundGravity(17);
                    button2.setForegroundGravity(17);
                    layoutParams4.width = 0;
                    layoutParams4.weight = 1.0f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button2, layoutParams4);
                    view3.setVisibility(0);
                } else {
                    i = this.F;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout2, button2);
                    linearLayout2.addView(button2);
                }
                if (i != -1) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[addButtonToFinalView]update buttonListLayout paddingStart from ");
                    sb5.append(this.i.LJIILLIIL);
                    sb5.append(" to ");
                    sb5.append(i);
                    C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", StringBuilderCache.release(sb5));
                    linearLayout2.setPadding(i, linearLayout2.getPaddingTop(), i, linearLayout2.getPaddingBottom());
                }
                linearLayout.addView(linearLayout2);
                super.LIZ(googleNotificationPermissionRequestActivity, linearLayout);
                return linearLayout;
            }
            String strLJIIIZ = LJIIIZ();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[getRejectButtonText]invalid googleDialogPredictResult:");
            sb6.append(googleDialogPredictResult2);
            C0HZA.LJ(strLJIIIZ, StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("invalid googleDialogPredictResult:");
            sb7.append(googleDialogPredictResult2);
            throw new RuntimeException(StringBuilderCache.release(sb7));
        }
        String strLJIIIZ2 = LJIIIZ();
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("[getAgreeButtonText]invalid googleDialogPredictResult:");
        sb8.append(googleDialogPredictResult);
        C0HZA.LJ(strLJIIIZ2, StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("invalid googleDialogPredictResult:");
        sb9.append(googleDialogPredictResult);
        throw new RuntimeException(StringBuilderCache.release(sb9));
    }
}
