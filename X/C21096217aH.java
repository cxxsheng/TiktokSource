package X;

import com.bytedance.android.live.profit.dress.api.LoadTriggeredBy;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17aH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21096217aH {
    public static final C21096217aH LIZ = new C21096217aH();

    public static String LJ() {
        IRoom iRoomK6;
        String idStr;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1636430sZq interfaceC1636430sZq = (InterfaceC1636430sZq) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1636450sZs.class);
        if (interfaceC1636430sZq == null || (iRoomK6 = interfaceC1636430sZq.k6()) == null || (idStr = iRoomK6.getIdStr()) == null) {
            return "0";
        }
        return idStr;
    }

    public static JSONObject LIZLLL(Long l) {
        return LJIIJJI(TuplesKt.to("duration", l));
    }

    public static JSONObject LJIIJJI(Pair... pairArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Pair pair : pairArr) {
            jSONObject.put((String) pair.getFirst(), pair.getSecond());
        }
        return jSONObject;
    }

    public static void LJFF(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv121.im.dre", "mer", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static JSONObject LIZ(Integer num, String str, boolean z) {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        LJIIL("status", Integer.valueOf(i), jSONObject);
        LJIIL("error_msg", str, jSONObject);
        LJIIL("error_code", num, jSONObject);
        return jSONObject;
    }

    public static void LJIIL(String str, Object obj, JSONObject jSONObject) {
        if (obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv121.im.dre", "safpu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }

    public final void LJII(int i, String dressId, String errorMsg) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Integer numValueOf = Integer.valueOf(i);
        getClass();
        JSONObject jSONObjectLIZ = LIZ(numValueOf, null, false);
        LJFF(jSONObjectLIZ, LJIIJJI(TuplesKt.to("dress_id", dressId), TuplesKt.to("dress_type", 0)));
        LJI("ttlive_dress_resource_get_status_error", jSONObjectLIZ, null, LJIIJJI(TuplesKt.to("error_code", Integer.valueOf(i)), TuplesKt.to("error_msg", errorMsg)));
    }

    public final void LJIIIIZZ(String dressId, LoadTriggeredBy triggeredBy, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(triggeredBy, "triggeredBy");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C21096317aI c21096317aILIZJ = LIZJ(this, false, dressId, triggeredBy, 0L, i, errorMsg, 16);
        LJI("ttlive_dress_resource_load_status_all", c21096317aILIZJ.LIZ, c21096317aILIZJ.LIZIZ, c21096317aILIZJ.LIZJ);
        LJI("ttlive_dress_resource_load_status_error", c21096317aILIZJ.LIZ, c21096317aILIZJ.LIZIZ, c21096317aILIZJ.LIZJ);
    }

    public final void LJIIIZ(int i, String version, String id, String function) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(function, "function");
        getClass();
        JSONObject jSONObjectLIZ = LIZ(null, null, false);
        JSONObject jSONObjectLIZLLL = LIZLLL(null);
        JSONObject jSONObject = new JSONObject();
        LJIIL("version", version, jSONObject);
        LJIIL("dress_id", id, jSONObject);
        LJIIL("dress_type", Integer.valueOf(i), jSONObject);
        LJIIL("function", function, jSONObject);
        LJI("ttlive_get_dress_id_status_all", jSONObjectLIZ, jSONObjectLIZLLL, jSONObject);
        LJI("ttlive_get_dress_id_status_error", jSONObjectLIZ, jSONObjectLIZLLL, jSONObject);
    }

    public final void LJIIJ(int i, String version, String id, String function) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(function, "function");
        getClass();
        JSONObject jSONObjectLIZ = LIZ(null, null, true);
        JSONObject jSONObjectLIZLLL = LIZLLL(null);
        JSONObject jSONObject = new JSONObject();
        LJIIL("version", version, jSONObject);
        LJIIL("dress_id", id, jSONObject);
        LJIIL("dress_type", Integer.valueOf(i), jSONObject);
        LJIIL("function", function, jSONObject);
        LJI("ttlive_get_dress_id_status_all", jSONObjectLIZ, jSONObjectLIZLLL, jSONObject);
    }

    public static void LJI(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Iterator<String> itKeys;
        String string;
        Iterator<String> itKeys2;
        String string2;
        Iterator<String> itKeys3;
        String string3;
        C1640980shB c1640980shB = new C1640980shB();
        c1640980shB.LIZLLL.LIZ(EventModule.DRESS);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
        if (jSONObject != null && (itKeys3 = jSONObject.keys()) != null) {
            while (itKeys3.hasNext()) {
                String next = itKeys3.next();
                Intrinsics.checkNotNull(next);
                Object objOpt = jSONObject.opt(next);
                if (objOpt == null || (string3 = objOpt.toString()) == null) {
                    string3 = "";
                }
                c406200FpX.LIZ(next, string3);
            }
        }
        C406200FpX c406200FpX2 = new C406200FpX(c1640980shB.LIZIZ);
        if (jSONObject2 != null && (itKeys2 = jSONObject2.keys()) != null) {
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Intrinsics.checkNotNull(next2);
                Object objOpt2 = jSONObject2.opt(next2);
                if (objOpt2 == null || (string2 = objOpt2.toString()) == null) {
                    string2 = "";
                }
                c406200FpX2.LIZ(next2, string2);
            }
        }
        C406200FpX c406200FpX3 = new C406200FpX(c1640980shB.LIZJ);
        if (jSONObject3 != null && (itKeys = jSONObject3.keys()) != null) {
            while (itKeys.hasNext()) {
                String next3 = itKeys.next();
                Intrinsics.checkNotNull(next3);
                Object objOpt3 = jSONObject3.opt(next3);
                if (objOpt3 == null || (string = objOpt3.toString()) == null) {
                    string = "";
                }
                c406200FpX3.LIZ(next3, string);
            }
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(str, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
    }

    public static C21096317aI LIZJ(C21096217aH c21096217aH, boolean z, String str, LoadTriggeredBy loadTriggeredBy, long j, int i, String str2, int i2) {
        Integer numValueOf;
        if ((i2 & 16) != 0) {
            j = 0;
        }
        if ((i2 & 32) != 0) {
            i = 0;
        }
        Long lValueOf = null;
        if ((i2 & 64) != 0) {
            str2 = null;
        }
        c21096217aH.getClass();
        JSONObject jSONObjectLJIIJJI = LJIIJJI(TuplesKt.to("dress_id", str), TuplesKt.to("dress_type", 0), TuplesKt.to("load_from", Integer.valueOf(loadTriggeredBy.getValue())));
        if (z) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(i);
        }
        c21096217aH.getClass();
        JSONObject jSONObjectLIZ = LIZ(numValueOf, null, z);
        LJFF(jSONObjectLIZ, jSONObjectLJIIJJI);
        if (z) {
            lValueOf = Long.valueOf(j);
        }
        JSONObject jSONObjectLIZLLL = LIZLLL(lValueOf);
        JSONObject jSONObjectLJIIJJI2 = LJIIJJI(TuplesKt.to("error_code", Integer.valueOf(i)), TuplesKt.to("error_msg", str2));
        LJFF(jSONObjectLJIIJJI2, jSONObjectLJIIJJI);
        return new C21096317aI(jSONObjectLIZ, jSONObjectLIZLLL, jSONObjectLJIIJJI2);
    }
}
