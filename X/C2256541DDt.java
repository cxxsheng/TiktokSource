package X;

import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.experiment.PadAdaptPanelGridExperiment;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1DDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256541DDt {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final int LJFF;
    public static final int LJI;
    public static final int LJII;
    public static final int LJIIIIZZ;
    public static final int LJIIIZ;
    public static final int LJIIJ;
    public static final int LJIIJJI;
    public static final int LJIIL;
    public static final int LJIILIIL;
    public static final int LJIILJJIL;
    public static final int LJIILL;
    public static final int LJIILLIIL;
    public static final int LJIIZILJ;
    public static final int LJIJ;
    public static final int LJIJI;
    public static final int LJIJJ;
    public static final int LJIJJLI;
    public static final int LJIL;
    public static final int LJJ;

    public static boolean LIZ() {
        if (C965900b8L.LIZ()) {
            if (!PadAdaptPanelGridExperiment.LIZ() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                return false;
            }
            return true;
        }
        return PadAdaptPanelGridExperiment.LIZ();
    }

    public static boolean LIZIZ() {
        if (C965900b8L.LIZ()) {
            if (!IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && !C0IIG.LIZ()) {
                return false;
            }
            return true;
        }
        return C0IIG.LIZ();
    }

    public static int LJIIIIZZ() {
        float f;
        float f2;
        if (LIZ()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            return LJII(DuxWindowAdaptManager.LJI(null));
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (PadUiUtil.LIZJ(applicationContext)) {
            f = applicationContext.getResources().getDisplayMetrics().heightPixels;
            f2 = 0.7f;
        } else {
            f = applicationContext.getResources().getDisplayMetrics().heightPixels;
            f2 = 0.5f;
        }
        return (int) (f * f2);
    }

    static {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 308, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 320, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 420, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 540, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 47, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f = 13;
        LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJ = iRoundToInt3;
        LJFF = iRoundToInt2;
        LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJII = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIIIIZZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIIIZ = iRoundToInt;
        LJIIJ = iRoundToInt2;
        LJIIJJI = iRoundToInt;
        LJIIL = iRoundToInt2;
        LJIILIIL = iRoundToInt3;
        LJIILJJIL = iRoundToInt;
        LJIILL = iRoundToInt2;
        LJIILLIIL = iRoundToInt2;
        LJIIZILJ = iRoundToInt3;
        LJIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 220, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 260, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIJJLI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 400, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 460, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 520, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static boolean LIZJ(Object dialog) {
        C1DE8 c1de8;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (dialog instanceof InterfaceC2256481DDn) {
            if ((!(dialog instanceof C1DE8) || (c1de8 = (C1DE8) dialog) == null || c1de8.getPadBubbleAnchorConfig() == null) && !(dialog instanceof C1D8O)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static Function4 LJFF(final ConstraintLayout containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        final ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.swo);
        final boolean z = true;
        return new Function4<Float, Integer, Integer, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.util.PadDialogAdaptController$getKeyboardVisibilityChangeCallback$keyboardChangeCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Integer num, Integer num2, Boolean bool) {
                float f2;
                float fFloatValue = f.floatValue();
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                boolean zBooleanValue = bool.booleanValue();
                ConstraintLayout constraintLayout2 = constraintLayout;
                if (!zBooleanValue) {
                    f2 = iIntValue2 - ((iIntValue2 + iIntValue) * fFloatValue);
                } else {
                    f2 = (-(iIntValue2 + iIntValue)) * fFloatValue;
                }
                constraintLayout2.setTranslationY(f2);
                if (z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.swm).setAlpha(1.0f - fFloatValue);
                }
                return Unit.INSTANCE;
            }
        };
    }

    public static Activity LIZLLL(Object obj) {
        if (!(obj instanceof BottomSheetDialog)) {
            return null;
        }
        Dialog dialog = (Dialog) obj;
        if (dialog.getContext() instanceof Activity) {
            Context context = dialog.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            return (Activity) context;
        }
        if (dialog.getContext() instanceof ContextThemeWrapper) {
            Context context2 = dialog.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.view.ContextThemeWrapper");
            ContextWrapper contextWrapper = (ContextWrapper) context2;
            if (contextWrapper.getBaseContext() instanceof Activity) {
                Context baseContext = contextWrapper.getBaseContext();
                Intrinsics.checkNotNull(baseContext, "null cannot be cast to non-null type android.app.Activity");
                return (Activity) baseContext;
            }
        }
        return ActivityStack.getValidTopActivity();
    }

    public static int LJII(AvailableWindowSize currentPageSize) {
        int i;
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        if (C965900b8L.LIZ()) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, currentPageSize.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (iRoundToInt < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 704, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                return Math.min((int) (iRoundToInt * 0.73d), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 560, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 560, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        int i2 = currentPageSize.LIZLLL - LJIJ;
        if (currentPageSize.getHeight() <= 258.0f) {
            i = LJIJI;
        } else if (currentPageSize.getHeight() <= 300.0f) {
            i = LJIJJ;
        } else if (currentPageSize.getHeight() <= 516.0f) {
            i = LJIJJLI;
        } else if (currentPageSize.getHeight() <= 640.0f) {
            i = LJIL;
        } else {
            i = LJJ;
        }
        return Math.min(i, i2);
    }

    public static int LJI(Activity activity, BreakPointClass breakPointClass) {
        if (C965900b8L.LIZ()) {
            return C10D1.LIZ(C10D1.LIZIZ(activity, breakPointClass));
        }
        InterfaceC192417109k.LIZ.getClass();
        if (!Intrinsics.areEqual(breakPointClass, C192418109l.LIZIZ) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJ)) {
            return LJIIJ;
        }
        return LJIIIZ;
    }

    public static void LJIIJ(ConstraintLayout containerView, InterfaceC2256481DDn dialogAdapter, C2256591DDy config) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dialogAdapter, "dialogAdapter");
        Intrinsics.checkNotNullParameter(config, "config");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.swn);
        imageView.setVisibility(0);
        if (TiktokSkinHelper.isNightMode() && !config.LIZIZ && config.LIZ != -1) {
            DrawableCompat.setTint(imageView.getDrawable(), -1);
        } else {
            DrawableCompat.setTint(imageView.getDrawable(), ViewCompat.MEASURED_STATE_MASK);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(config, dialogAdapter, 847));
    }

    public static void LJIIIZ(ConstraintSet rootViewConstraint, PadBubbleDialogAnchorConfig anchorConfig, int i, int i2) {
        int i3;
        int i4;
        int iIntValue;
        int iDp2px;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(rootViewConstraint, "rootViewConstraint");
        Intrinsics.checkNotNullParameter(anchorConfig, "anchorConfig");
        boolean useStartTopPosMargin = anchorConfig.getUseStartTopPosMargin();
        if (useStartTopPosMargin) {
            i3 = 6;
            i4 = 3;
            iIntValue = anchorConfig.getAnchorPosition().getFirst().intValue();
        } else {
            i3 = 7;
            i4 = 4;
            iIntValue = (i - anchorConfig.getAnchorPosition().getFirst().intValue()) - anchorConfig.getAnchorSize().getFirst().intValue();
        }
        if (anchorConfig.getPortraitOffset() < 0) {
            iDp2px = ((LIZ / 2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, anchorConfig.getArrowOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - (anchorConfig.getAnchorSize().getSecond().intValue() / 2);
        } else {
            iDp2px = UnitUtils.dp2px(anchorConfig.getPortraitOffset());
        }
        if (useStartTopPosMargin) {
            iIntValue2 = anchorConfig.getAnchorPosition().getSecond().intValue() + iDp2px;
        } else {
            iIntValue2 = ((i2 - anchorConfig.getAnchorPosition().getSecond().intValue()) - anchorConfig.getAnchorSize().getSecond().intValue()) - iDp2px;
        }
        rootViewConstraint.clear(R.id.swl);
        rootViewConstraint.constrainWidth(R.id.swl, anchorConfig.getAnchorSize().getFirst().intValue());
        rootViewConstraint.constrainHeight(R.id.swl, anchorConfig.getAnchorSize().getSecond().intValue());
        rootViewConstraint.connect(R.id.swl, i3, 0, i3);
        rootViewConstraint.connect(R.id.swl, i4, 0, i4);
        rootViewConstraint.setMargin(R.id.swl, i3, iIntValue);
        rootViewConstraint.setMargin(R.id.swl, i4, iIntValue2);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJ(android.app.Activity r11, X.InterfaceC2256481DDn r12, boolean r13, boolean r14, com.bytedance.dux.window.bean.BreakPointClass r15) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2256541DDt.LJ(android.app.Activity, X.1DDn, boolean, boolean, com.bytedance.dux.window.bean.BreakPointClass):int");
    }
}
