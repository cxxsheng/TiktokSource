package Y;

import X.C1299460joL;
import X.C21621719cq;
import X.C868340XvB;
import X.C880680YZz;
import X.C880740Ya5;
import X.C882720YdH;
import X.ViewOnAttachStateChangeListenerC868360XvD;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.partshow.helper.SearchPartShowPlayHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.functions.Function0;

/* loaded from: classes15.dex */
public class AObjectS501S0100000_21 implements Function0 {
    public final int $t;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS501S0100000_21 aObjectS501S0100000_21) {
        return ((C882720YdH) aObjectS501S0100000_21.l0).mItems;
    }

    public static final Object invoke$1(AObjectS501S0100000_21 aObjectS501S0100000_21) {
        SearchPartShowPlayHelper.LIZJ(((C880740Ya5) aObjectS501S0100000_21.l0).e);
        return null;
    }

    public static final Object invoke$2(AObjectS501S0100000_21 aObjectS501S0100000_21) {
        SearchPartShowPlayHelper.LIZJ(((C880680YZz) aObjectS501S0100000_21.l0).e);
        return null;
    }

    public static final Object invoke$4(AObjectS501S0100000_21 aObjectS501S0100000_21) {
        return ((C868340XvB) aObjectS501S0100000_21.l0).X4();
    }

    public static final Object invoke$3(AObjectS501S0100000_21 aObjectS501S0100000_21) {
        Fragment fragment = (Fragment) aObjectS501S0100000_21.l0;
        if (fragment.getActivity() != null) {
            C1299460joL.Zk1(fragment.getActivity()).al1();
            return null;
        }
        return null;
    }

    public static final Object invoke$6(AObjectS501S0100000_21 aObjectS501S0100000_21) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS501S0100000_21.l0;
        if (C21621719cq.LJIIJ(videoItemParams.getAweme()) && TextUtils.equals(videoItemParams.getEventType(), "general_search")) {
            EventBusWrapper.post(new Object() { // from class: X.0YOd
            });
            return null;
        }
        return null;
    }

    public static final Object invoke$5(AObjectS501S0100000_21 aObjectS501S0100000_21) {
        IAwemeCollectEventDispatcher.CollectEventReason collectEventReason;
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) aObjectS501S0100000_21.l0;
        boolean zIsCollected = viewOnAttachStateChangeListenerC868360XvD.b.isCollected();
        if (zIsCollected) {
            CollectHelper collectHelper = viewOnAttachStateChangeListenerC868360XvD.H0;
            collectHelper.getClass();
            CollectHelper.sendUnCollectEvent$default(collectHelper, null, null, 3, null);
        } else {
            viewOnAttachStateChangeListenerC868360XvD.H0.sendCollectEvent(null, viewOnAttachStateChangeListenerC868360XvD.R2());
        }
        IAwemeService iAwemeService = viewOnAttachStateChangeListenerC868360XvD.P0;
        Aweme aweme = viewOnAttachStateChangeListenerC868360XvD.b;
        int i = !zIsCollected ? 1 : 0;
        if (zIsCollected) {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT;
        } else {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.COLLECT;
        }
        iAwemeService.LJIILL(aweme, i, collectEventReason);
        viewOnAttachStateChangeListenerC868360XvD.L0.sendRequest(2, viewOnAttachStateChangeListenerC868360XvD.b.getAid(), Integer.valueOf(i));
        return null;
    }

    public AObjectS501S0100000_21(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
