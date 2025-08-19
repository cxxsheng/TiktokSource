package X;

import android.content.Context;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0buo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995950buo {
    public final C1001060c33 LIZ;
    public final Map<String, String> LIZIZ;

    public final void LIZIZ() {
        this.LIZ.LIZ("life_groupon_feeds_event_chain_tech", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("stage", String.valueOf(5))));
    }

    public final void LIZJ() {
        this.LIZ.LIZ("life_groupon_feeds_event_chain_tech", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("stage", String.valueOf(2))));
    }

    public C995950buo() {
        C1001050c32 c1001050c32 = new C1001050c32(null);
        c1001050c32.LIZ(new InterfaceC1002360c59() { // from class: X.0buu
            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                for (Map.Entry entry : ((LinkedHashMap) this.LIZ.LIZIZ).entrySet()) {
                    trackModel.LIZIZ.put((String) entry.getKey(), entry.getValue());
                }
            }
        });
        this.LIZ = c1001050c32.LIZIZ();
        this.LIZIZ = new LinkedHashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID());
        sb.append(SystemClock.elapsedRealtime());
        LIZ("session_id", StringBuilderCache.release(sb));
    }

    public final void LJ(Map<String, ? extends Object> map) {
        this.LIZ.LIZ("life_groupon_feeds_event_chain_tech", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("stage", String.valueOf(4)), TuplesKt.to("event_params", GsonUtil.toJson(map))));
    }

    public final void LIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNull(str);
            this.LIZIZ.put(key, str);
        }
    }

    public final void LIZLLL(String eventName, JSONObject msg) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Intrinsics.areEqual(msg.optString("action_type"), "onCardShowEvent") && (jSONObjectOptJSONObject = msg.optJSONObject("action_params")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data")) != null && jSONObjectOptJSONObject2.optInt("eventTimes") == 0) {
            this.LIZ.LIZ("life_groupon_feeds_event_chain_tech", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("stage", String.valueOf(6)), TuplesKt.to("event_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(msg)), TuplesKt.to("event_name", eventName)));
        }
    }
}
