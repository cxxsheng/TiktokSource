package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GSU, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GSU extends ECEventV3 {
    public final void LJIIJJI() {
        LIZIZ(1, "is_ad_event");
        LIZLLL("category", "umeng");
        LIZLLL("tag", "live_ad");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1GSU(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final void LJIIJ(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        LIZLLL("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
