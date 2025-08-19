package Y;

import X.C1229530hzY;
import X.InterfaceC997203oN;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskNickNameAndBlankPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes12.dex */
public class ACallableS0S1100000_1 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static final Object call$0(ACallableS0S1100000_1 aCallableS0S1100000_1) {
        Iterator it = ((ArrayList) aCallableS0S1100000_1.l1).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC997203oN) it.next()).LIZIZ(aCallableS0S1100000_1.s0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.por.api.PortraitCenterService$onPortraitChanged$$inlined$let$lambda$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S1100000_1 aCallableS0S1100000_1) {
        String eventType;
        String aid;
        QLiveData<Long> qLiveData;
        Long value;
        Aweme aweme;
        String authorUid;
        Aweme aweme2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        ClickDescLayerMaskPopViewFragment clickDescLayerMaskPopViewFragment = (ClickDescLayerMaskPopViewFragment) aCallableS0S1100000_1.l1;
        String str = aCallableS0S1100000_1.s0;
        VideoItemParams videoItemParams = clickDescLayerMaskPopViewFragment.videoItemParams;
        String str2 = "";
        if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        VideoItemParams videoItemParams2 = clickDescLayerMaskPopViewFragment.videoItemParams;
        if (videoItemParams2 == null || (aweme2 = videoItemParams2.getAweme()) == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        VideoItemParams videoItemParams3 = clickDescLayerMaskPopViewFragment.videoItemParams;
        if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null && (authorUid = aweme.getAuthorUid()) != null) {
            str2 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam("close_method", str);
        C1229530hzY c1229530hzY = clickDescLayerMaskPopViewFragment.feedLayerMaskVM;
        if (c1229530hzY != null && (qLiveData = c1229530hzY.k) != null && (value = qLiveData.getValue()) != null) {
            long jLongValue = value.longValue();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime > jLongValue) {
                eventMapBuilderNewBuilder.appendParam("toast_play_time", jElapsedRealtime - jLongValue);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("title_toast_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment$titleToastCloseEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS0S1100000_1 aCallableS0S1100000_1) {
        String aid;
        QLiveData<Long> qLiveData;
        Long value;
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        ClickDescFeedLayerMaskNickNameAndBlankPresenter clickDescFeedLayerMaskNickNameAndBlankPresenter = (ClickDescFeedLayerMaskNickNameAndBlankPresenter) aCallableS0S1100000_1.l1;
        String str = aCallableS0S1100000_1.s0;
        String eventType = clickDescFeedLayerMaskNickNameAndBlankPresenter.LJJIZ().getEventType();
        String str2 = "";
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        Aweme aweme = clickDescFeedLayerMaskNickNameAndBlankPresenter.LJJIZ().getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = clickDescFeedLayerMaskNickNameAndBlankPresenter.LJJIZ().getAweme();
        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
            str2 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam("close_method", str);
        C1229530hzY c1229530hzY = (C1229530hzY) clickDescFeedLayerMaskNickNameAndBlankPresenter.s.getValue();
        if (c1229530hzY != null && (qLiveData = c1229530hzY.k) != null && (value = qLiveData.getValue()) != null) {
            long jLongValue = value.longValue();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime > jLongValue) {
                eventMapBuilderNewBuilder.appendParam("toast_play_time", jElapsedRealtime - jLongValue);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("title_toast_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskNickNameAndBlankPresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskNickNameAndBlankPresenter$titleToastCloseEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS0S1100000_1(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
