package Y;

import X.C1FQ0;
import X.C1FQA;
import X.C1GBC;
import X.C1GBE;
import X.C1GBK;
import X.C2332201GAt;
import X.C2332211GAu;
import X.C2332391GBm;
import X.InterfaceC1101290eei;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ACallableS73S0300000_50 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS73S0300000_50 aCallableS73S0300000_50) {
        final List<InterfaceC1101290eei> listLJIIIZ = ((HistoryMsgAIMiddleware) aCallableS73S0300000_50.l0).LJIIIZ(((HistoryMsgAIMiddleware) aCallableS73S0300000_50.l0).LJI.LIZJ().LJIILJJIL(((Long) aCallableS73S0300000_50.l1).longValue()), AFLambdaS438S0000000_25.get$arr$(10));
        final HistoryMsgAIMiddleware historyMsgAIMiddleware = (HistoryMsgAIMiddleware) aCallableS73S0300000_50.l0;
        TransmitHandler transmitHandler = historyMsgAIMiddleware.LJIIJ;
        final Function1 function1 = (Function1) aCallableS73S0300000_50.l2;
        return Boolean.valueOf(transmitHandler.post(new Runnable() { // from class: X.1FtN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                historyMsgAIMiddleware.LJII = null;
                function1.invoke(listLJIIIZ);
            }
        }));
    }

    public static final Object call$2(ACallableS73S0300000_50 aCallableS73S0300000_50) {
        C2332201GAt c2332201GAt = (C2332201GAt) aCallableS73S0300000_50.l0;
        C2332211GAu c2332211GAu = (C2332211GAu) aCallableS73S0300000_50.l1;
        C1GBE c1gbe = (C1GBE) aCallableS73S0300000_50.l2;
        c2332201GAt.LJI = c2332211GAu;
        c2332201GAt.LJII = c1gbe;
        C2332391GBm c2332391GBmLIZ = c2332201GAt.LIZ();
        if (c2332391GBmLIZ != null) {
            C1GBC.LIZIZ.LIZ(c2332391GBmLIZ);
            c2332391GBmLIZ.LJII();
        }
        C1GBK.LJFF("[Runtime] warmup finish.");
        return c2332391GBmLIZ;
    }

    public static final Object call$1(ACallableS73S0300000_50 aCallableS73S0300000_50) {
        C1FQA c1fqaNewFissionFeedPendantManager;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        FrameLayout frameLayout;
        FragmentActivity fragmentActivity;
        C1FQ0 c1fq0 = (C1FQ0) aCallableS73S0300000_50.l0;
        IRecommendFeedComponentService iRecommendFeedComponentService = (IRecommendFeedComponentService) aCallableS73S0300000_50.l1;
        FragmentActivity fragmentActivity2 = null;
        if (iRecommendFeedComponentService != null && (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentService.LIZ()) != null) {
            WeakReference<FrameLayout> weakReference = ((C1FQ0) aCallableS73S0300000_50.l0).b;
            if (weakReference != null) {
                frameLayout = weakReference.get();
            } else {
                frameLayout = null;
            }
            Intrinsics.checkNotNull(frameLayout);
            WeakReference<FragmentActivity> weakReference2 = ((C1FQ0) aCallableS73S0300000_50.l0).a;
            if (weakReference2 != null) {
                fragmentActivity = weakReference2.get();
            } else {
                fragmentActivity = null;
            }
            Intrinsics.checkNotNull(fragmentActivity);
            c1fqaNewFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.newFissionFeedPendantManager(frameLayout, fragmentActivity, (UgAwemeActivitySetting) aCallableS73S0300000_50.l2);
        } else {
            c1fqaNewFissionFeedPendantManager = null;
        }
        c1fq0.f = c1fqaNewFissionFeedPendantManager;
        if (((C1FQ0) aCallableS73S0300000_50.l0).f != null) {
            CampaignLogger.INSTANCE.d("GlobalAcViewModel", "initFeedPendantManager:实例化成功");
            C1FQ0 c1fq02 = (C1FQ0) aCallableS73S0300000_50.l0;
            C1FQA c1fqa = c1fq02.f;
            if (c1fqa == null) {
                return null;
            }
            WeakReference<FragmentActivity> weakReference3 = c1fq02.a;
            if (weakReference3 != null) {
                fragmentActivity2 = weakReference3.get();
            }
            c1fqa.LJIILJJIL(fragmentActivity2);
            return Unit.INSTANCE;
        }
        CampaignLogger.INSTANCE.w("GlobalAcViewModel", "initFeedPendantManager:实例化失败");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS73S0300000_50(Object obj, HistoryMsgAIMiddleware historyMsgAIMiddleware, Long l, Function1<? super List<? extends InterfaceC1101290eei>, Unit> function1) {
        this.$t = function1;
        this.l0 = obj;
        this.l1 = historyMsgAIMiddleware;
        this.l2 = l;
    }
}
