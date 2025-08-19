package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.INTERACT_REQUEST_MONITOR_CONFIG;
import com.bytedance.android.livesdk.config.link.LinkRequestMonitorConfig;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C73, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C73 implements Observer<KVData> {
    public final IRoom a;
    public final DataCenter b;
    public long c;
    public final ConcurrentHashMap<String, Integer> d;
    public final String e;
    public final LinkRequestMonitorConfig f;
    public final HashMap<String, List<String>> g;

    public final void LIZ() {
        this.c = System.currentTimeMillis();
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            dataCenter.observe("cmd_show_user_profile", this);
        }
    }

    public final void LIZIZ() {
        boolean zIsAdmin;
        Map<String, Long> linkMap;
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        if (this.d.isEmpty()) {
            return;
        }
        long j = 1000;
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.c) / j;
        if (jCurrentTimeMillis <= 0) {
            this.d.clear();
            return;
        }
        for (String str : this.d.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            Integer num = this.d.get(str);
            if (num != null) {
                int iIntValue = num.intValue();
                if (jCurrentTimeMillis >= 10 && iIntValue / jCurrentTimeMillis >= this.f.getThreshold()) {
                    int iIntValue2 = num.intValue();
                    HashMap map = new HashMap();
                    map.put("room_id", Long.valueOf(this.a.getId()));
                    map.put("anchor_id", this.a.getOwnerUserIdString());
                    IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
                    if (iMiddlewareUserCenterUser != null) {
                        zIsAdmin = iMiddlewareUserCenterUser.isAdmin();
                    } else {
                        zIsAdmin = false;
                    }
                    map.put("is_admin", Boolean.valueOf(zIsAdmin));
                    map.put("request_path", str);
                    map.put("request_count", Integer.valueOf(iIntValue2));
                    IRoom iRoom = this.a;
                    if (iRoom != null && (linkMap = iRoom.getLinkMap()) != null && (!linkMap.isEmpty())) {
                        map.put(Scene.SCENE_SERVICE, linkMap.keySet().toString());
                    }
                    map.put("start_ts", Long.valueOf(this.c));
                    map.put("duration", Long.valueOf((System.currentTimeMillis() - this.c) / j));
                    C936910aNa.LJII(this.e, -1, map);
                }
            }
        }
        this.d.clear();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        List<String> list;
        Integer num;
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getKey() != null && Intrinsics.areEqual(kVData.getKey(), "cmd_show_user_profile") && (list = this.g.get(kVData.getKey())) != null) {
            for (String str : list) {
                if (this.d.containsKey(str) && (num = this.d.get(str)) != null) {
                    this.d.put(str, Integer.valueOf(num.intValue() - 1));
                }
            }
        }
    }

    public C0C73(IRoom room, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.a = room;
        this.b = dataCenter;
        this.c = System.currentTimeMillis();
        this.d = new ConcurrentHashMap<>();
        this.e = "ttlive_request_too_much_all";
        this.f = INTERACT_REQUEST_MONITOR_CONFIG.INSTANCE.getValue();
        HashMap<String, List<String>> map = new HashMap<>();
        map.put("cmd_show_user_profile", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/webcast/user/", "/webcast/gift/exhibition/home/"}));
        this.g = map;
    }
}
