package Y;

import X.C20234613zh;
import X.C817760Vvn;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$startCountdown$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPostRootModule;
import com.ss.android.ugc.aweme.feed.ui.bottom.BottomSpace;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public class AObjectS487S0100000_4 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$0(AObjectS487S0100000_4 aObjectS487S0100000_4) {
        return PopCardViewModel$startCountdown$1.lambda$semisugar$invokeSuspend$lambda$0$0((Ref.LongRef) aObjectS487S0100000_4.l0);
    }

    public static final Object invoke$6(AObjectS487S0100000_4 aObjectS487S0100000_4) {
        return BaseListFragmentPanel.lambda$isDouLiteSplashAdShow$2((Aweme) aObjectS487S0100000_4.l0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS487S0100000_4 aObjectS487S0100000_4) {
        Iterator it = ((List) aObjectS487S0100000_4.l0).iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new IllegalArgumentException("MvImageChooseAdapter#dispatchUpdates newMediaModelList contains null，只在debug 抛出。请联系@zhoubo.deskid");
            }
        }
        return null;
    }

    public static final Object invoke$10(AObjectS487S0100000_4 aObjectS487S0100000_4) {
        DmtToast.makeNeutralToast(((VideoItemParams) aObjectS487S0100000_4.l0).feedItemFragment.getActivity(), C817760Vvn.LJFF(R.string.__res_0x7f115e64)).show();
        return null;
    }

    public static final Object invoke$3(AObjectS487S0100000_4 aObjectS487S0100000_4) {
        Exception exc = (Exception) aObjectS487S0100000_4.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiTypePagerAdapter instantiateItem->");
        sb.append(exc);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$5(AObjectS487S0100000_4 aObjectS487S0100000_4) {
        int[] iArr = new int[2];
        BottomSpace bottomSpace = ((C20234613zh) aObjectS487S0100000_4.l0).mBottomSpace;
        if (bottomSpace != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(bottomSpace, iArr);
        }
        return Integer.valueOf(iArr[1]);
    }

    public static final Object invoke$8(AObjectS487S0100000_4 aObjectS487S0100000_4) {
        Exception exc = (Exception) aObjectS487S0100000_4.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadMoreFrameLayoutonFinishInflate->");
        sb.append(exc);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$9(AObjectS487S0100000_4 aObjectS487S0100000_4) {
        DmtToast.makeNeutralToast(((VideoItemParams) aObjectS487S0100000_4.l0).feedItemFragment.getActivity(), C817760Vvn.LJFF(R.string.__res_0x7f115e64)).show();
        return null;
    }

    public static final Object invoke$2(AObjectS487S0100000_4 aObjectS487S0100000_4) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS487S0100000_4.l0;
        videoViewHolder.x2.init(new FeedPostRootModule(), videoViewHolder.I);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoViewHolder.C, R.id._4hy_res_0x7f0ac5e9)).addView(videoViewHolder.x2.rootView());
        return 0;
    }

    public static final Object invoke$4(AObjectS487S0100000_4 aObjectS487S0100000_4) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS487S0100000_4.l0;
        videoViewHolder.x2.init(new FeedPostRootModule(), videoViewHolder.I);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoViewHolder.C, R.id._4hy_res_0x7f0ac5e9)).addView(videoViewHolder.x2.rootView());
        return null;
    }

    public static final Object invoke$7(AObjectS487S0100000_4 aObjectS487S0100000_4) {
        View view = (View) aObjectS487S0100000_4.l0;
        view.animate().scaleX(1.02f).scaleY(1.02f).setDuration(150L).withEndAction(new ARunnableS343S0100000_4(view, 9)).start();
        return 0;
    }

    public AObjectS487S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
