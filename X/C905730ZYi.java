package X;

import Y.AObjectS160S0100000_22;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905730ZYi extends C0ZY7 {
    public final LivePlayerClient a;
    public final C0ZZL b;
    public boolean c;
    public long d;
    public final ConcurrentHashMap<String, StringBuilder> e;
    public final AObjectS160S0100000_22 f;
    public final AObjectS160S0100000_22 g;
    public final AObjectS160S0100000_22 h;

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void LJII() throws JSONException {
        this.f.LIZ$2(Boolean.TRUE);
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onRelease() {
        this.h.LIZ$1(Boolean.TRUE);
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onStop() {
        this.g.LIZ$3(Boolean.TRUE);
    }

    public C905730ZYi(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = client;
        this.b = (C0ZZL) LivePlayerService.INSTANCE.getConfig(C0ZZL.class);
        this.e = new ConcurrentHashMap<>();
        this.f = new AObjectS160S0100000_22(this, 143);
        this.g = new AObjectS160S0100000_22(this, 144);
        this.h = new AObjectS160S0100000_22(this, 142);
    }

    public final void LJIILIIL(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        for (Map.Entry<String, StringBuilder> entry : this.e.entrySet()) {
            data.put(entry.getKey(), entry.getValue().toString());
        }
    }

    public final void LJIILJJIL(String eventType, Map map, JSONObject jSONObject) {
        String identifier;
        JSONObject jSONObject2;
        C905790ZYo c905790ZYo;
        HashMap<String, String> mapLJIIJ;
        Set<String> setKeySet;
        C905790ZYo c905790ZYo2;
        Map<String, String> mapLIZ;
        Set<String> setKeySet2;
        C905790ZYo c905790ZYo3;
        Iterator<String> itKeys;
        C905790ZYo c905790ZYo4;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LivePlayerClient livePlayerClient = this.a;
        if (!Intrinsics.areEqual(String.valueOf(livePlayerClient.hashCode()), livePlayerClient.getIdentifier())) {
            identifier = livePlayerClient.getIdentifier();
        } else {
            identifier = "";
        }
        C905720ZYh livePlayerLogger$live_player_impl_release = this.a.getLivePlayerLogger$live_player_impl_release();
        if (livePlayerLogger$live_player_impl_release != null && (c905790ZYo4 = livePlayerLogger$live_player_impl_release.LJFF) != null) {
            jSONObject2 = c905790ZYo4.LJIIIIZZ();
        } else {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.opt(next));
            }
        }
        Map mapMutableMapOf = null;
        if (Intrinsics.areEqual(eventType, "ttlive_live_player_play_end") || Intrinsics.areEqual(eventType, "ttlive_live_player_exception")) {
            C905720ZYh livePlayerLogger$live_player_impl_release2 = this.a.getLivePlayerLogger$live_player_impl_release();
            if (livePlayerLogger$live_player_impl_release2 != null && (c905790ZYo2 = livePlayerLogger$live_player_impl_release2.LJFF) != null && (mapLIZ = c905790ZYo2.LIZ()) != null && (setKeySet2 = mapLIZ.keySet()) != null) {
                for (String str : setKeySet2) {
                    jSONObject2.put(str, mapLIZ.get(str));
                }
            }
            C905720ZYh livePlayerLogger$live_player_impl_release3 = this.a.getLivePlayerLogger$live_player_impl_release();
            if (livePlayerLogger$live_player_impl_release3 != null && (c905790ZYo = livePlayerLogger$live_player_impl_release3.LJFF) != null && (mapLJIIJ = c905790ZYo.LJIIJ(this.d)) != null && (setKeySet = mapLJIIJ.keySet()) != null) {
                for (String str2 : setKeySet) {
                    jSONObject2.put(str2, mapLJIIJ.get(str2));
                }
            }
            LJIILIIL(jSONObject2);
        }
        C905720ZYh livePlayerLogger$live_player_impl_release4 = this.a.getLivePlayerLogger$live_player_impl_release();
        if (livePlayerLogger$live_player_impl_release4 != null && (c905790ZYo3 = livePlayerLogger$live_player_impl_release4.LJFF) != null) {
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("create_scene", c905790ZYo3.LIZ.context().LIZIZ.LIZ()), TuplesKt.to("use_scene", c905790ZYo3.LIZ.context().LIZJ.LIZ()), TuplesKt.to("client_code", Integer.valueOf(c905790ZYo3.LIZ.hashCode())));
        }
        if (map != null && mapMutableMapOf != null) {
            mapMutableMapOf.putAll(map);
        }
        C907920Zcp c907920Zcp = new C907920Zcp(eventType, identifier, mapMutableMapOf, jSONObject2);
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            iLivePlayerHostServiceHostService.traceLog(c907920Zcp);
        }
    }
}
