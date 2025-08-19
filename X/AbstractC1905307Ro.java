package X;

import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.07Ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1905307Ro {
    public int a;
    public boolean b;
    public String c = "";
    public LiveMode d = LiveMode.VIDEO;
    public int e = -1;
    public final Map<String, String> f = new LinkedHashMap();
    public final Map<String, String> g = new LinkedHashMap();

    public final void LIZ() {
        String str;
        if (this.g.isEmpty()) {
            return;
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_takepage_second_entrance_click", this.g, Room.class, Reflection.getOrCreateKotlinClass(C274780Aj3.class));
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GUIDE_TOOLBAR_CLICK, null, this.d, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LIZJ(this.c);
        if (this instanceof C1904207Rd) {
            str = "second_entrance_switch";
        } else {
            str = "second_entrance";
        }
        c944660aa5LIZJ.LIZLLL(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.e);
        c944660aa5LIZJ.LIZIZ(jSONObject);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public final void LIZIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.g.putAll(map);
    }
}
