package Y;

import android.text.TextUtils;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class AOSubscribeS88S1100000_24 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<GamecpSubscriberJsEvent> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, X.0doT, com.bytedance.ies.xbridge.event.JsEventSubscriber, java.lang.Object] */
    public static final void subscribe$0(AOSubscribeS88S1100000_24 aOSubscribeS88S1100000_24, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aOSubscribeS88S1100000_24.l1;
        ?? r1 = new JsEventSubscriber() { // from class: X.0doT
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                ObservableEmitter<GamecpSubscriberJsEvent> observableEmitter = emitter;
                String eventName = jsEvent.getEventName();
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                observableEmitter.onNext(new GamecpSubscriberJsEvent(eventName, map));
            }
        };
        objectRef.element = r1;
        String str = aOSubscribeS88S1100000_24.s0;
        Intrinsics.checkNotNull(r1);
        EventCenter.registerJsEventSubscriber(str, r1);
    }

    public static final void subscribe$1(AOSubscribeS88S1100000_24 aOSubscribeS88S1100000_24, ObservableEmitter observableEmitter) {
        String uid;
        int followStatus;
        Aweme aweme = (Aweme) aOSubscribeS88S1100000_24.l1;
        String str = aOSubscribeS88S1100000_24.s0;
        try {
            String aid = aweme.getAid();
            User author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = "";
            }
            int followerStatus = 0;
            if (author == null) {
                followStatus = 0;
            } else {
                followStatus = author.getFollowStatus();
                followerStatus = author.getFollowerStatus();
            }
            AwemeStatsApi.LIZ(Integer.valueOf(followStatus), Integer.valueOf(followerStatus), Integer.valueOf(TextUtils.equals(str, "fast_window") ? 1 : 0), aid, uid);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.awe29", "lam4famawssta32", "java/lang/Exception", ProfileManager.VERSION);
        } catch (Throwable th) {
            observableEmitter.onComplete();
            throw th;
        }
        observableEmitter.onComplete();
    }

    public AOSubscribeS88S1100000_24(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
