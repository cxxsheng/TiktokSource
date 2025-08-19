package X;

import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.aweme.discover.model.LeaderBoard;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290210BIy implements C0YK6 {
    public final Integer LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public ProductRecommendInfo LJFF;

    @Override // X.C0YK6
    public final View getContainerView() {
        return LIZJ();
    }

    public final View LIZJ() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final TextView LIZLLL() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // X.C0YK6
    public final boolean LIZ(ProductRecommendInfo recommendInfo) {
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        if (recommendInfo.getLeaderBoard() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0YK6
    public final void LIZIZ(ProductRecommendInfo recommendInfo, int i) {
        String title;
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        this.LJFF = recommendInfo;
        LeaderBoard leaderBoard = recommendInfo.getLeaderBoard();
        if (leaderBoard != null && (title = leaderBoard.getTitle()) != null && title.length() != 0) {
            LIZJ().setVisibility(0);
            Integer num = this.LIZ;
            if (num != null) {
                int iIntValue = num.intValue();
                try {
                    TextView textViewLIZLLL = LIZLLL();
                    Context context = LIZLLL().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textViewLIZLLL.setTextColor(C1184560gp1.LIZIZ(context, R.color.TextSecondary, iIntValue, false));
                    Object value = this.LIZLLL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    Context context2 = LIZLLL().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ((TextView) value).setTextColor(C1184560gp1.LIZIZ(context2, R.color.TextSecondary, iIntValue, false));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.rec2.lea12", "bi", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            TextView textViewLIZLLL2 = LIZLLL();
            Object value2 = this.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            C302970BnQ.LIZ(textViewLIZLLL2, (TextView) value2, leaderBoard.getTitle(), leaderBoard.getTextSplitIndex());
            return;
        }
        LIZJ().setVisibility(8);
    }

    public C290210BIy(ViewGroup container, RecommendListener host, Integer num) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = num;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(container, 156));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 289));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 290));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 288));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(), new ACListenerS19S0200000_6(this, host, 82));
    }
}
