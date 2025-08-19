package Y;

import X.C0MDW;
import X.C19922112qO;
import X.C20166313og;
import X.C20175513qA;
import X.C20187213s3;
import android.os.SystemClock;
import com.bytedance.apm.ApmAgent;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class ACallableS60S0101000_40 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final Object call$2(ACallableS60S0101000_40 aCallableS60S0101000_40) {
        C19922112qO c19922112qO = (C19922112qO) aCallableS60S0101000_40.l0;
        return MicroAppApi.getLandingPageMiniAppList(aCallableS60S0101000_40.i1, 30, c19922112qO.d, c19922112qO.e);
    }

    public static final Object call$0(ACallableS60S0101000_40 aCallableS60S0101000_40) {
        FeedItemList feedItemListM841clone;
        FeedItemList feedItemListM841clone2;
        List<Aweme> items;
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        FeedItemList feedItemList = (FeedItemList) aCallableS60S0101000_40.l0;
        Integer numValueOf = null;
        if (feedItemList != null) {
            feedItemListM841clone = feedItemList.m841clone();
        } else {
            feedItemListM841clone = null;
        }
        C20187213s3.LJ = feedItemListM841clone;
        FeedItemList feedItemList2 = (FeedItemList) aCallableS60S0101000_40.l0;
        if (feedItemList2 != null) {
            feedItemListM841clone2 = feedItemList2.m841clone();
        } else {
            feedItemListM841clone2 = null;
        }
        Lazy lazy = OfflineKevaUtils.LIZ;
        FeedItemList feedItemList3 = C20187213s3.LJ;
        if (feedItemList3 != null && (items = feedItemList3.getItems()) != null) {
            numValueOf = Integer.valueOf(items.size());
        }
        Intrinsics.checkNotNull(numValueOf);
        OfflineKevaUtils.LJIJJ(numValueOf.intValue());
        C0MDW.LIZIZ(aCallableS60S0101000_40.i1, feedItemListM841clone2);
        if (C20166313og.LIZ()) {
            C20187213s3.LIZLLL(false);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS60S0101000_40 aCallableS60S0101000_40) {
        C20175513qA c20175513qA = (C20175513qA) aCallableS60S0101000_40.l0;
        int i = aCallableS60S0101000_40.i1;
        c20175513qA.getClass();
        if (ApmAgent.getServiceSwitch("weak_network_action") && c20175513qA.LIZJ) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, c20175513qA.LIZ);
            eventMapBuilderNewBuilder.appendParam("waiting_time", SystemClock.elapsedRealtime() - c20175513qA.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("action_type", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("weak_network_action", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.WeakNetBehaviorReport", "com.ss.android.ugc.aweme.utils.WeakNetBehaviorReport", "lambda$reportWeakAction$2", "(I)Ljava/lang/Object;", "0");
            c20175513qA.LIZJ = false;
            return null;
        }
        return null;
    }

    public ACallableS60S0101000_40(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
