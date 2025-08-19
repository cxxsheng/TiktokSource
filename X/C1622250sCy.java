package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622250sCy implements InterfaceC1621890sCO {
    public static final C1622250sCy LIZIZ = new C1622250sCy();
    public static final String LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final double LJFF;
    public static final Map<String, C1622280sD1> LJI;
    public static C1622280sD1 LJII;

    static {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        LIZJ = currentUserIdStr;
        C1622270sD0 c1622270sD0 = C1622200sCt.LIZ;
        LIZLLL = c1622270sD0.LJ();
        LJ = c1622270sD0.LJFF();
        LJFF = c1622270sD0.LJI();
        LJI = new LinkedHashMap();
    }

    @Override // X.InterfaceC1621890sCO
    public final void LIZIZ() {
        Map map;
        Map<String, C1622280sD1> map2 = LJI;
        if ((!map2.isEmpty()) && (map = MapsKt__MapsKt.toMap(map2)) != null) {
            ((LinkedHashMap) map2).clear();
            for (Map.Entry entry : map.entrySet()) {
                C1622250sCy c1622250sCy = LIZIZ;
                C1622280sD1 c1622280sD1 = (C1622280sD1) entry.getValue();
                c1622250sCy.getClass();
                LIZLLL(c1622280sD1);
            }
        }
    }

    @Override // X.InterfaceC1621890sCO
    public final void LIZ(C1903807Qz params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C1622200sCt.LIZ.LIZJ()) {
            return;
        }
        Throwable th = params.LIZIZ;
        if (th != null) {
            ALogger.e("LiveTbMonitor", params.LIZ, th);
        } else {
            ALogger.i("LiveTbMonitor", params.LIZ);
        }
    }

    public static String LJ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return "unknown_room";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1883907Ji.LJ(dataCenter).getIdStr());
        sb.append('_');
        sb.append(dataCenter.hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1621890sCO
    public final void LIZJ(C1622240sCx node) {
        C1622280sD1 c1622280sD1;
        Intrinsics.checkNotNullParameter(node, "node");
        if (C1622200sCt.LIZ.LIZLLL() && (c1622280sD1 = LJII) != null) {
            ((ArrayList) c1622280sD1.LIZLLL).add(node);
            if (node.LIZIZ) {
                c1622280sD1.LJ = true;
            }
        }
    }

    public static void LIZLLL(final C1622280sD1 c1622280sD1) {
        if (c1622280sD1 == null) {
            return;
        }
        LJI.remove(c1622280sD1.LIZ);
        if (LIZLLL) {
            if (LJ && !c1622280sD1.LJ) {
                double d = LJFF;
                if (d < 1.0d) {
                    double dNextDouble = Random.Default.nextDouble();
                    if (dNextDouble <= d) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("random: ");
                        sb.append(dNextDouble);
                        sb.append("\ttraceSample: ");
                        sb.append(d);
                        ALogger.d("LiveTbMonitor", StringBuilderCache.release(sb));
                        return;
                    }
                }
            }
            Single.create(new SingleOnSubscribe() { // from class: X.0sCz
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Unit> it) throws JSONException {
                    String str;
                    String string;
                    Intrinsics.checkNotNullParameter(it, "it");
                    C929660aBt c929660aBtLIZ = C929670aBu.LIZ("live_tb_trace", "live_tb_biz");
                    c929660aBtLIZ.LJ = "webcast_client_community";
                    c929660aBtLIZ.LJIIIZ = 0;
                    c929660aBtLIZ.LJIIJ = "";
                    C1622280sD1 c1622280sD12 = c1622280sD1;
                    c929660aBtLIZ.LJI = c1622280sD12.LIZIZ;
                    c929660aBtLIZ.LJIIIIZZ = C1622250sCy.LIZJ;
                    c929660aBtLIZ.LJII = c1622280sD12.LIZJ;
                    if (c1622280sD12.LJ) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    c929660aBtLIZ.LIZIZ(str, "important");
                    C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
                    C1622280sD1 c1622280sD13 = c1622280sD1;
                    c1622280sD13.getClass();
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it2 = ((ArrayList) c1622280sD13.LIZLLL).iterator();
                    while (it2.hasNext()) {
                        C1622240sCx c1622240sCx = (C1622240sCx) it2.next();
                        c1622240sCx.getClass();
                        JSONObject jSONObject2 = new JSONObject();
                        String str2 = c1622240sCx.LIZJ;
                        if (str2 != null) {
                            jSONObject2.put("info", str2);
                        }
                        for (Map.Entry entry : ((LinkedHashMap) c1622240sCx.LIZLLL).entrySet()) {
                            String str3 = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (value != null) {
                                string = value.toString();
                            } else {
                                string = null;
                            }
                            jSONObject2.put(str3, string);
                        }
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        jSONArray.put(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                    jSONObject.put("trace_nodes", jSONArray);
                    C914880Zo3.LIZIZ(c2237351CaoLIZ, jSONObject);
                    it.onSuccess(Unit.INSTANCE);
                }
            }).subscribeOn(Schedulers.io()).subscribe();
        }
    }
}
