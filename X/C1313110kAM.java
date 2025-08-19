package X;

import Y.AObjectS165S0100000_28;
import android.text.Layout;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenScrollMentionTextView;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.base.TeenLongDescContext;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenLongDescVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0kAM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313110kAM implements InterfaceC1312940kA5 {
    public static final C1313110kAM LIZIZ = new C1313110kAM();

    @Override // X.InterfaceC1312940kA5
    public final boolean LIZJ(Aweme aweme, TeenLongDescContext context) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1312940kA5
    public final void LIZ(Fragment fragment, TeenLongDescContext context) {
        MutableLiveData<TeenLongDescVM.Status> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        TeenLongDescVM teenLongDescVM = context.LJ;
        if (teenLongDescVM != null && (mutableLiveData = teenLongDescVM.a) != null) {
            mutableLiveData.observe(fragment, new AObjectS165S0100000_28(context, 249));
        }
    }

    @Override // X.InterfaceC1312940kA5
    public final void LIZIZ(Aweme aweme, TeenLongDescContext context) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        DuxTextView duxTextView = context.LIZJ().LIZLLL;
        if (duxTextView == null) {
            return;
        }
        duxTextView.setText(R.string.__res_0x7f1188c0);
    }

    public static void LIZLLL(DuxTextView duxTextView, ViewGroup viewGroup, TeenLongDescContext teenLongDescContext, boolean z) {
        Layout layout;
        CharSequence text;
        int lineCount;
        FrameLayout.LayoutParams layoutParams;
        float lineWidth;
        int iRoundToInt;
        int iRoundToInt2;
        if (viewGroup.getVisibility() != 0) {
            return;
        }
        duxTextView.setVisibility(0);
        TeenScrollMentionTextView teenScrollMentionTextView = teenLongDescContext.LIZJ().LIZIZ;
        if (teenScrollMentionTextView == null || (layout = teenScrollMentionTextView.getLayout()) == null || (text = teenScrollMentionTextView.getText()) == null || text.length() == 0 || (lineCount = layout.getLineCount() - 1) < 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjustTogglePosition, ");
        sb.append(z);
        CrashlyticsWrapper.log(4, "TeenFeedDescPresenter", StringBuilderCache.release(sb));
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.setMarginStart(0);
            layoutParams.gravity = 8388693;
            if (teenScrollMentionTextView.getText().charAt(teenScrollMentionTextView.length() - 1) == '\n') {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                CrashlyticsWrapper.log(4, "TeenFeedDescPresenter", "end with blank line");
                return;
            }
            if (z && !teenLongDescContext.LIZIZ().LJIIJJI) {
                int iLIZ = C1313140kAP.LIZ(teenLongDescContext);
                try {
                    lineWidth = layout.getLineWidth(lineCount);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.q.lon2.ut.tee10", "glin1wid1saf1", "java/lang/Exception", ProfileManager.VERSION);
                    lineWidth = 0.0f;
                }
                float width = teenScrollMentionTextView.getWidth() - lineWidth;
                if (Float.isNaN(width)) {
                    iRoundToInt = (int) width;
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(width);
                }
                if (iRoundToInt > iLIZ && (iRoundToInt2 = (MathKt__MathJVMKt.roundToInt(lineWidth) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) > 0) {
                    layoutParams.gravity = 8388691;
                    layoutParams.setMarginStart(iRoundToInt2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("bottom&start, margin: ");
                    sb2.append(iRoundToInt2);
                    CrashlyticsWrapper.log(4, "TeenFeedDescPresenter", StringBuilderCache.release(sb2));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            CrashlyticsWrapper.log(4, "TeenFeedDescPresenter", "bottom&end");
        }
    }
}
