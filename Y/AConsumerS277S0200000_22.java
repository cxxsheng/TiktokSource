package Y;

import X.C921400ZyZ;
import X.C921460Zyf;
import X.C921580Zyr;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.room.BackendData;
import com.bytedance.android.livesdkapi.feed.ILiveFeedParamService;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.ObservableEmitter;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AConsumerS277S0200000_22 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS277S0200000_22 aConsumerS277S0200000_22, Object obj) {
        Map map = (Map) obj;
        C921460Zyf c921460Zyf = (C921460Zyf) aConsumerS277S0200000_22.l1;
        c921460Zyf.a++;
        BackendGeneratedData backendGeneratedDataLIZ = c921460Zyf.LIZ((BackendData) aConsumerS277S0200000_22.l0);
        for (Class<?> cls : map.keySet()) {
            BackendItem backendItem = (BackendItem) map.get(cls);
            if (backendItem != null) {
                backendGeneratedDataLIZ.setBackendItem(cls, backendItem);
                C921400ZyZ c921400ZyZLIZIZ = C921400ZyZ.LIZIZ();
                C921580Zyr c921580Zyr = (C921580Zyr) ((HashMap) c921400ZyZLIZIZ.LIZ).get(cls);
                if (c921580Zyr == null) {
                    c921580Zyr = new C921580Zyr();
                    ((HashMap) c921400ZyZLIZIZ.LIZ).put(cls, c921580Zyr);
                }
                ObservableEmitter<BackendItem> observableEmitter = c921580Zyr.LIZIZ;
                if (observableEmitter != null) {
                    observableEmitter.onNext(backendItem);
                    c921580Zyr.LIZLLL = true;
                }
                backendGeneratedDataLIZ.roomId = backendItem.actualRoomId;
            }
        }
        C921460Zyf c921460Zyf2 = (C921460Zyf) aConsumerS277S0200000_22.l1;
        if (c921460Zyf2.a == c921460Zyf2.b) {
            backendGeneratedDataLIZ.hasDataAllEmitted = true;
            C921400ZyZ.LIZIZ().LIZ();
        }
    }

    public static final void accept$1(AConsumerS277S0200000_22 aConsumerS277S0200000_22, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generateBackendData error: ");
        sb.append(th);
        if (StringBuilderCache.release(sb) != null) {
            message = th.getMessage();
        } else {
            message = "null";
        }
        ALogger.i("EnterRoomController", message);
        C921460Zyf c921460Zyf = (C921460Zyf) aConsumerS277S0200000_22.l1;
        c921460Zyf.a++;
        BackendGeneratedData backendGeneratedDataLIZ = c921460Zyf.LIZ((BackendData) aConsumerS277S0200000_22.l0);
        C921460Zyf c921460Zyf2 = (C921460Zyf) aConsumerS277S0200000_22.l1;
        if (c921460Zyf2.a == c921460Zyf2.b) {
            backendGeneratedDataLIZ.hasDataAllEmitted = true;
            C921400ZyZ.LIZIZ().LIZ();
        }
    }

    public static final void accept$2(AConsumerS277S0200000_22 aConsumerS277S0200000_22, Object obj) {
        User userLJJJJ;
        User userLJJJJ2;
        long j;
        Boolean bool = (Boolean) obj;
        FeedLiveAvatarPresenter feedLiveAvatarPresenter = (FeedLiveAvatarPresenter) aConsumerS277S0200000_22.l0;
        if (feedLiveAvatarPresenter.x && feedLiveAvatarPresenter.g != null && feedLiveAvatarPresenter.h != null) {
            if ((LiveOuterService.LLLLLLIL() != null && LiveOuterService.LLLLLLIL().inLivingRoom()) || (userLJJJJ = ((FeedLiveAvatarPresenter) aConsumerS277S0200000_22.l0).LJJJJ()) == null || !userLJJJJ.isLive()) {
                return;
            }
            String str = "0";
            if (bool.booleanValue()) {
                FeedLiveAvatarPresenter feedLiveAvatarPresenter2 = (FeedLiveAvatarPresenter) aConsumerS277S0200000_22.l0;
                if (feedLiveAvatarPresenter2.h != null && (userLJJJJ2 = feedLiveAvatarPresenter2.LJJJJ()) != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("live_scene", "video_head");
                    eventMapBuilderNewBuilder.appendParam("anchor_id", userLJJJJ2.getUid());
                    eventMapBuilderNewBuilder.appendParam("room_id", userLJJJJ2.roomId);
                    eventMapBuilderNewBuilder.appendParam("request_id", feedLiveAvatarPresenter2.h.getRequestId());
                    eventMapBuilderNewBuilder.appendParam("enter_from_merge", feedLiveAvatarPresenter2.i);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "video_head");
                    eventMapBuilderNewBuilder.appendParam("watch_duration", "0");
                    if (feedLiveAvatarPresenter2.LJJJIL()) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_session_terminate_live", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter", "com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter", "logAppSessionBackground", "()V", "0");
                    }
                    Object liveSettingValue = LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_session_log2", Boolean.TRUE);
                    Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
                    if (((Boolean) liveSettingValue).booleanValue()) {
                        if (feedLiveAvatarPresenter2.B) {
                            j = feedLiveAvatarPresenter2.D;
                        } else {
                            j = feedLiveAvatarPresenter2.C;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() - j;
                        if (jCurrentTimeMillis > 0) {
                            eventMapBuilderNewBuilder.appendParam("watch_duration", String.valueOf(jCurrentTimeMillis));
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_session_terminate_live_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter", "com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter", "logAppSessionBackground", "()V", "0");
                    }
                    feedLiveAvatarPresenter2.B = false;
                }
                if (((ILiveFeedParamService) aConsumerS277S0200000_22.l1) == null || userLJJJJ.getUid() == null) {
                    return;
                }
                try {
                    ILiveFeedParamService iLiveFeedParamService = (ILiveFeedParamService) aConsumerS277S0200000_22.l1;
                    long j2 = userLJJJJ.roomId;
                    String uid = userLJJJJ.getUid();
                    if (uid != null) {
                        str = uid;
                    }
                    iLiveFeedParamService.LIZIZ(j2, "video_head", str, true);
                    return;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ext6.FeedLiveAvatarPresenter$registerAppMonitor$1", "accept", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    return;
                }
            }
            if (((ILiveFeedParamService) aConsumerS277S0200000_22.l1) != null && userLJJJJ.getUid() != null) {
                try {
                    ILiveFeedParamService iLiveFeedParamService2 = (ILiveFeedParamService) aConsumerS277S0200000_22.l1;
                    long j3 = userLJJJJ.roomId;
                    String uid2 = userLJJJJ.getUid();
                    if (uid2 != null) {
                        str = uid2;
                    }
                    iLiveFeedParamService2.LIZIZ(j3, "video_head", str, false);
                } catch (NumberFormatException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ext6.FeedLiveAvatarPresenter$registerAppMonitor$1", "accept", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            }
            FeedLiveAvatarPresenter feedLiveAvatarPresenter3 = (FeedLiveAvatarPresenter) aConsumerS277S0200000_22.l0;
            if (!feedLiveAvatarPresenter3.LJJJIL()) {
                return;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_app_launch_background_live", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter", "com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter", "logAppSessionForeground", "()V", "0");
            feedLiveAvatarPresenter3.C = System.currentTimeMillis();
        }
    }

    public AConsumerS277S0200000_22(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }
}
