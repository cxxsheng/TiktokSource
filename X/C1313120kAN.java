package X;

import Y.AObjectS165S0100000_28;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenScrollMentionTextView;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.base.TeenLongDescContext;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenLongDescVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313120kAN implements InterfaceC1312940kA5 {
    public static final C1313120kAN LIZIZ = new C1313120kAN();

    @Override // X.InterfaceC1312940kA5
    public final boolean LIZJ(Aweme aweme, TeenLongDescContext context) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1312940kA5
    public final void LIZ(Fragment fragment, TeenLongDescContext context) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<TeenLongDescVM.Status> mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        TeenLongDescVM teenLongDescVM = context.LJ;
        if (teenLongDescVM != null && (mutableLiveData2 = teenLongDescVM.a) != null) {
            mutableLiveData2.observe(fragment, new AObjectS165S0100000_28(context, 250));
        }
        TeenLongDescVM teenLongDescVM2 = context.LJ;
        if (teenLongDescVM2 != null && (mutableLiveData = teenLongDescVM2.b) != null) {
            mutableLiveData.observe(fragment, new AObjectS165S0100000_28(context, 251));
        }
    }

    @Override // X.InterfaceC1312940kA5
    public final void LIZIZ(Aweme aweme, TeenLongDescContext context) {
        Layout layout;
        int lineCount;
        float lineWidth;
        int lineEnd;
        int lineStart;
        int iCoerceAtLeast;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        TeenScrollMentionTextView teenScrollMentionTextView = context.LIZJ().LIZIZ;
        if (teenScrollMentionTextView != null && (layout = teenScrollMentionTextView.getLayout()) != null && (lineCount = layout.getLineCount()) != 0 && lineCount > 4) {
            context.LIZIZ().LIZIZ = true;
            int iMin = Math.min(3, lineCount - 1);
            context.LIZIZ().LJIIL = iMin;
            SpannableStringBuilder spannableStringBuilder = context.LIZIZ().LIZLLL;
            try {
                lineWidth = layout.getLineWidth(iMin);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.q.lon2.ut.tee10", "glin1wid1saf1", "java/lang/Exception", ProfileManager.VERSION);
                lineWidth = 0.0f;
            }
            try {
                lineEnd = layout.getLineEnd(iMin);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.com12.q.lon2.ut.tee10", "glin1endsaf1", "java/lang/Exception", ProfileManager.VERSION);
                lineEnd = 0;
            }
            try {
                lineStart = layout.getLineStart(iMin);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.te.com12.q.lon2.ut.tee10", "glin1stsaf1", "java/lang/Exception", ProfileManager.VERSION);
                lineStart = 0;
            }
            int i = lineEnd - lineStart;
            float width = layout.getWidth() - lineWidth;
            float fIntValue = ((Number) context.LJFF.getValue()).intValue();
            if (width >= fIntValue) {
                iCoerceAtLeast = lineEnd;
            } else {
                iCoerceAtLeast = lineEnd - RangesKt___RangesKt.coerceAtLeast(C1313140kAP.LIZIZ(teenScrollMentionTextView, spannableStringBuilder, lineEnd, i, MathKt__MathJVMKt.roundToInt(fIntValue - width)), 0);
            }
            CharSequence charSequenceRemoveSuffix = StringsKt__StringsKt.removeSuffix(C1313160kAR.LIZIZ(spannableStringBuilder, 0, iCoerceAtLeast), "\n");
            CrashlyticsWrapper.log(4, "TeenFeedDescPresenter", "toughlyTransform: oldEndInx: " + lineEnd + ", newEndInx: " + iCoerceAtLeast);
            context.LIZIZ().LJFF = charSequenceRemoveSuffix;
            context.LIZIZ().LJI = iCoerceAtLeast;
            context.LIZLLL(charSequenceRemoveSuffix);
        }
    }
}
