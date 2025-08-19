package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07YQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07YQ implements InterfaceC1623900sFd {
    public static final C07YQ LIZ = new C07YQ();
    public static final boolean LIZIZ;
    public static C07YR LIZJ;
    public static final C07YH LIZLLL;

    /* JADX WARN: Type inference failed for: r0v7, types: [X.07YV] */
    static {
        boolean zBooleanValue;
        Boolean boolLIZ;
        Boolean bool = C07YC.LIZ;
        C07YE value = C07YD.LIZ.getValue();
        if (value != null && (boolLIZ = value.LIZ()) != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        LIZIZ = zBooleanValue;
        LIZLLL = new C07YH(new C07YW() { // from class: X.07YV
            @Override // X.C07YW
            public final C07YR LIZ() {
                return C07YQ.LIZJ;
            }
        });
    }

    @Override // X.InterfaceC1623900sFd
    public final void LIZLLL() throws JSONException {
        C07YR c07yrLIZ;
        String string;
        C07YH c07yh = LIZLLL;
        if (c07yh.LIZIZ && (c07yrLIZ = c07yh.LIZ.LIZ()) != null) {
            if (c07yrLIZ.LJFF < 500 && c07yh.LIZJ < 1.0d) {
                double dNextDouble = Random.Default.nextDouble();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("random: ");
                sb.append(dNextDouble);
                sb.append("\ttraceSample: ");
                sb.append(c07yh.LIZJ);
                ALogger.d("TraceSampleStrategy", StringBuilderCache.release(sb));
                if (dNextDouble > c07yh.LIZJ) {
                    return;
                }
            }
            C07YR c07yr = LIZJ;
            if (c07yr == null) {
                return;
            }
            LIZJ = null;
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ("card_trace", "live_msg_window");
            c929660aBtLIZ.LJ = "webcast_client_community";
            c929660aBtLIZ.LJIIIZ = 0;
            c929660aBtLIZ.LJIIJ = "";
            c929660aBtLIZ.LJI = c07yr.LIZIZ;
            c929660aBtLIZ.LJIIIIZZ = c07yr.LIZLLL;
            c929660aBtLIZ.LJII = c07yr.LIZJ;
            C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) c07yr.LJ).iterator();
            while (it.hasNext()) {
                C07YS c07ys = (C07YS) it.next();
                c07ys.getClass();
                JSONObject jSONObject2 = new JSONObject();
                String str = c07ys.LIZIZ;
                if (str != null) {
                    Object obj = ((LinkedHashMap) C1625480sIB.LIZ).get(str);
                    if (obj == null) {
                        obj = "unknown";
                    }
                    jSONObject2.put("node_alias", obj);
                }
                String str2 = c07ys.LIZJ;
                if (str2 != null) {
                    jSONObject2.put("card_id", str2);
                }
                String str3 = c07ys.LJ;
                if (str3 != null) {
                    jSONObject2.put("info", str3);
                }
                String str4 = c07ys.LJFF;
                if (str4 != null) {
                    jSONObject2.put("error_msg", str4);
                }
                for (Map.Entry entry : ((LinkedHashMap) c07ys.LJI).entrySet()) {
                    String str5 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    jSONObject2.put(str5, string);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                jSONArray.put(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            jSONObject.put("trace_nodes", jSONArray);
            C914880Zo3.LIZIZ(c2237351CaoLIZ, jSONObject);
        }
    }

    @Override // X.InterfaceC1623900sFd
    public final void LIZ(C07YT params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!LIZIZ) {
            return;
        }
        Throwable th = params.LIZIZ;
        if (th != null) {
            ALogger.e("MsgWindowCardMonitor", params.LIZ, th);
        } else {
            ALogger.i("MsgWindowCardMonitor", params.LIZ);
        }
    }

    @Override // X.InterfaceC1623900sFd
    public final void LIZIZ(C07YS node) {
        Intrinsics.checkNotNullParameter(node, "node");
        C07YR c07yr = LIZJ;
        if (c07yr == null) {
            c07yr = new C07YR();
            LIZJ = c07yr;
        }
        ((ArrayList) c07yr.LJ).add(node);
        long j = node.LIZLLL;
        if (j > c07yr.LJFF) {
            c07yr.LJFF = j;
        }
    }

    @Override // X.InterfaceC1623900sFd
    public final void LIZJ(InterfaceC1591810rPs interfaceC1591810rPs) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        C07YR c07yr = LIZJ;
        if (c07yr == null) {
            c07yr = new C07YR();
            LIZJ = c07yr;
        }
        if (interfaceC1591810rPs != null && (room = interfaceC1591810rPs.getRoom()) != null && (value = room.getValue()) != null) {
            String idStr = value.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
            c07yr.LIZIZ = idStr;
            String ownerUserIdString = value.getOwnerUserIdString();
            if (ownerUserIdString == null) {
                ownerUserIdString = "0L";
            }
            c07yr.LIZJ = ownerUserIdString;
        }
    }

    @Override // X.InterfaceC1623900sFd
    public final void LJ(C07YU params) {
        String str;
        String idString;
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.putAll(params.LIZIZ);
        InterfaceC1591810rPs roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L);
        if (Intrinsics.areEqual(roomDataContext.isAnchor(), Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_anchor", str);
        User user = roomDataContext.getUser();
        if (user == null || (idString = user.getIdString()) == null) {
            idString = "";
        }
        map.put("user_id", idString);
        MiddlewareLiveLogger.inst().sendLog(params.LIZ, map, C274780Aj3.class, IRoom.class);
    }
}
