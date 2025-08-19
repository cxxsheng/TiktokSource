package X;

import android.graphics.Rect;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.settings.PopularRecommendClickBlockList;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.model.card.FeedbackData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0hlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220780hlR extends IFeedbackEntrance {
    public final InterfaceC1170040gRb LIZIZ;
    public FeedbackData LIZJ;
    public final int[] LIZLLL;

    @Override // com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance
    public final boolean LIZJ() {
        FeedbackData feedbackData = this.LIZJ;
        if (feedbackData != null) {
            return feedbackData.isShowFeedback();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance
    public final void LIZLLL(FeedbackData feedbackData) {
        this.LIZJ = feedbackData;
    }

    @Override // X.InterfaceC887030YkE
    public final boolean LIZ(MotionEvent event, C887370Ykm view) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        for (C1220800hlT c1220800hlT : (C1220800hlT[]) PopularRecommendClickBlockList.LIZIZ.getValue()) {
            String strLIZIZ = c1220800hlT.LIZIZ();
            C1220790hlS c1220790hlSLIZ = c1220800hlT.LIZ();
            if (c1220790hlSLIZ == null) {
                c1220790hlSLIZ = new C1220790hlS();
            }
            InterfaceC1170040gRb interfaceC1170040gRb = this.LIZIZ;
            if (interfaceC1170040gRb != null && (lynxView = interfaceC1170040gRb.getLynxView()) != null && (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(strLIZIZ)) != null) {
                Rect rectToWindow = lynxBaseUIFindUIByIdSelector.getRectToWindow();
                rectToWindow.left -= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) c1220790hlSLIZ.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                rectToWindow.top -= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) c1220790hlSLIZ.LIZLLL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                rectToWindow.right += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) c1220790hlSLIZ.LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                rectToWindow.bottom += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) c1220790hlSLIZ.LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int i = -ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
                rectToWindow.inset(i, i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, this.LIZLLL);
                int[] iArr = this.LIZLLL;
                iArr[0] = iArr[0] + ((int) event.getX());
                int[] iArr2 = this.LIZLLL;
                iArr2[1] = iArr2[1] + ((int) event.getY());
                int[] iArr3 = this.LIZLLL;
                if (rectToWindow.contains(iArr3[0], iArr3[1])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1220780hlR(AbsSearchViewHolder viewHolder, AbsSearchViewHolder mobParamsHolder, InterfaceC1170040gRb interfaceC1170040gRb) {
        super(mobParamsHolder);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(mobParamsHolder, "mobParamsHolder");
        this.LIZIZ = interfaceC1170040gRb;
        this.LIZLLL = new int[2];
    }
}
