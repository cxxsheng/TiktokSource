package Y;

import X.C1606010rmm;
import X.C1EOB;
import X.C1EOC;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C286270B3u;
import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.feed.ApiCallBack;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.NetworkUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AConsumerS35S0110000_49 implements Consumer {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS35S0110000_49 aConsumerS35S0110000_49, Object obj) {
        ApiCallBack.ApiType apiType;
        C1EOB c1eob = (C1EOB) aConsumerS35S0110000_49.l0;
        boolean z = aConsumerS35S0110000_49.z1;
        Throwable th = (Throwable) obj;
        ApiCallBack apiCallBack = c1eob.j;
        if (z) {
            apiType = ApiCallBack.ApiType.REFRESH;
        } else {
            apiType = ApiCallBack.ApiType.LOAD_MORE;
        }
        ((BaseFeedRepository) apiCallBack).LIZ(apiType, th);
    }

    public static final void accept$0(AConsumerS35S0110000_49 aConsumerS35S0110000_49, Object obj) {
        ApiCallBack.ApiType apiType;
        ApiCallBack.ApiType apiType2;
        C1EOC c1eoc = (C1EOC) aConsumerS35S0110000_49.l0;
        boolean z = aConsumerS35S0110000_49.z1;
        Throwable th = (Throwable) obj;
        c1eoc.getClass();
        HashMap map = new HashMap();
        if (RoomContext.vo1() != null && RoomContext.vo1().Tn1()) {
            map.put("is_match", "true");
        }
        if (RoomContext.vo1() != null && RoomContext.vo1().Tn1()) {
            ApiCallBack apiCallBack = c1eoc.n;
            if (z) {
                apiType2 = ApiCallBack.ApiType.REFRESH;
            } else {
                apiType2 = ApiCallBack.ApiType.LOAD_MORE;
            }
            BaseFeedRepository baseFeedRepository = (BaseFeedRepository) apiCallBack;
            baseFeedRepository.getClass();
            if (apiType2 == ApiCallBack.ApiType.REFRESH) {
                baseFeedRepository.d.onNext(BaseFeedRepository.ApiDataStatus.FAIL);
                if (baseFeedRepository.f != null && NetworkUtils.isNetworkAvailable(C1606010rmm.LIZ)) {
                    C286270B3u c286270B3u = baseFeedRepository.f;
                    String str = C286270B3u.LIZLLL;
                    c286270B3u.getClass();
                    BaseFeedMonitor.SubScene subScene = BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_DRAWER_SJB;
                    if (!Intrinsics.areEqual("drawer_sjb", subScene.getSubScene())) {
                        subScene = BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_NONE;
                        Intrinsics.areEqual("drawer_sjb", subScene.getSubScene());
                    }
                    c286270B3u.LJIJ(th, str, BaseFeedMonitor.Scene.SERVICE_SCENE_DRAWER, subScene);
                    C286270B3u.LJIJJ(false, str, subScene, th);
                }
            } else if (apiType2 == ApiCallBack.ApiType.LOAD_MORE) {
                baseFeedRepository.e.onNext(BaseFeedRepository.ApiDataStatus.FAIL);
                if (baseFeedRepository.f != null && NetworkUtils.isNetworkAvailable(C1606010rmm.LIZ)) {
                    C286270B3u c286270B3u2 = baseFeedRepository.f;
                    String str2 = C286270B3u.LJ;
                    c286270B3u2.getClass();
                    BaseFeedMonitor.SubScene subScene2 = BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_DRAWER_SJB;
                    if (!Intrinsics.areEqual("drawer_sjb", subScene2.getSubScene())) {
                        subScene2 = BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_NONE;
                        Intrinsics.areEqual("drawer_sjb", subScene2.getSubScene());
                    }
                    c286270B3u2.LJIJ(th, str2, BaseFeedMonitor.Scene.SERVICE_SCENE_DRAWER, subScene2);
                    C286270B3u.LJIJJ(false, str2, subScene2, th);
                }
            }
        } else {
            ApiCallBack apiCallBack2 = c1eoc.n;
            if (z) {
                apiType = ApiCallBack.ApiType.REFRESH;
            } else {
                apiType = ApiCallBack.ApiType.LOAD_MORE;
            }
            ((BaseFeedRepository) apiCallBack2).LIZ(apiType, th);
        }
        HashMap map2 = new HashMap();
        map2.putAll(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_feed_request_fail", map2, new C274780Aj3(), Room.class);
    }

    public AConsumerS35S0110000_49(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
