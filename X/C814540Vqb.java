package X;

import Y.ACListenerS40S0100000_2;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pad.framework.VerticalScale;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.PadUISizeChangeFrom;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.LargeScreenRightSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.listen.v2.experiment.LAFeedMusicCoverStyleAB;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Vqb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814540Vqb extends AbstractC814770Vqy {
    public static float LIZ = 44.0f;

    @Override // X.AbstractC814770Vqy
    public final void LJIIIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        UiSizeChangeExtKt.LJIIJJI(UiSizeChangeExtKt.LJIIZILJ(R.id.rq1, root), Float.valueOf(9.0f), null, 2);
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        UiSizeChangeExtKt.LJIIJJI(UiSizeChangeExtKt.LJIIZILJ(R.id.rq1, root), Float.valueOf(9.0f), null, 2);
    }

    @Override // X.AbstractC814770Vqy
    public final void LIZLLL(PadUISizeChangeFrom from, final View root) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(root, "root");
        final View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.v_3, root);
        if (viewLJIIZILJ != null && from == PadUISizeChangeFrom.VIEW_CREATED) {
            viewLJIIZILJ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Vqh
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int i9;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    int width = view.getWidth() / 2;
                    Intrinsics.checkNotNull(view);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        i9 = marginLayoutParams.rightMargin;
                    } else {
                        i9 = 0;
                    }
                    int i10 = width + i9;
                    int i11 = LargeScreenRightSizeHelper.LIZ;
                    UiSizeChangeExtKt.LJIIL(UiSizeChangeExtKt.LJIIZILJ(R.id.rq1, root), Integer.valueOf(i10 - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LargeScreenRightSizeHelper.LIZJ(C814870Vr8.LIZIZ(root.getHeight()).getContent().LIZIZ, 6), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2)), null);
                }
            });
            viewLJIIZILJ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Vqi
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    float scaleX;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.oy7, root);
                    if (viewLJIIZILJ2 == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIIZILJ2, new ACListenerS40S0100000_2(root, 3021));
                    int i9 = LargeScreenRightSizeHelper.LIZ;
                    float fLIZJ = LargeScreenRightSizeHelper.LIZJ(C814870Vr8.LIZIZ(root.getHeight()).getContent().LIZIZ, 6);
                    int i10 = 0;
                    if (viewLJIIZILJ.getScaleX() == 0.0f) {
                        scaleX = 1.0f;
                    } else {
                        scaleX = viewLJIIZILJ.getScaleX();
                    }
                    int width = view.getWidth() / 2;
                    Intrinsics.checkNotNull(view);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        i10 = marginLayoutParams.rightMargin;
                    }
                    int iRoundToInt = ((int) (((width + i10) - ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * scaleX) / 2)) / scaleX)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (viewLJIIZILJ2.getWidth() != iRoundToInt) {
                        UiSizeChangeExtKt.LJIIL(viewLJIIZILJ2, Integer.valueOf(iRoundToInt), null);
                    }
                    if (viewLJIIZILJ2.getHeight() != MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                        UiSizeChangeExtKt.LJIIL(viewLJIIZILJ2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    }
                }
            });
        }
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIILIIL(View root, View view, VerticalScale verticalScale) {
        int i;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(verticalScale, "verticalScale");
        float fLIZJ = LargeScreenRightSizeHelper.LIZJ(verticalScale, 6);
        LIZ = fLIZJ;
        float fLIZJ2 = LargeScreenRightSizeHelper.LIZJ(verticalScale, 7);
        UiSizeChangeExtKt.LJIIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.oy8, root), Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.oy__res_0x7f0a63c2);
        boolean z = false;
        if (textView != null) {
            float f = 10.0f * fLIZJ2;
            C807130Vee c807130VeeLJIJJ = C21620319cc.LIZIZ.LIZJ().LJIJJ();
            if (c807130VeeLJIJJ != null && (i = c807130VeeLJIJJ.LIZJ) > 0) {
                f = i;
            } else if (LAFeedMusicCoverStyleAB.LIZ() == 1) {
                f = 12.0f * fLIZJ2;
            }
            textView.setTextSize(1, f);
        }
        if (LAFeedMusicCoverStyleAB.LIZ() == 1) {
            z = true;
        }
        if (z) {
            UiSizeChangeExtKt.LIZLLL(root, R.id.oy__res_0x7f0a63c0, Float.valueOf(24.0f), Float.valueOf(24.0f), fLIZJ2);
        } else {
            UiSizeChangeExtKt.LIZLLL(root, R.id.oy__res_0x7f0a63c0, Float.valueOf(20.0f), Float.valueOf(20.0f), fLIZJ2);
        }
    }
}
