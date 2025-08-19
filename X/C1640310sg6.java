package X;

import com.bytedance.android.live.profit.dress.api.OpenAssetPlayErrorType;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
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

/* renamed from: X.0sg6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640310sg6 implements InterfaceC1576470r18 {
    public static final C1640310sg6 LIZ = new C1640310sg6();

    public static JSONObject LJIILIIL(Long l) {
        return LJIJ(TuplesKt.to("duration", l));
    }

    public static JSONObject LJIJ(Pair... pairArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Pair pair : pairArr) {
            jSONObject.put((String) pair.getFirst(), pair.getSecond());
        }
        return jSONObject;
    }

    public static JSONObject LJIIJJI(Long l, String str) {
        JSONObject jSONObject = new JSONObject();
        if (l != null) {
            LJIJI("room_id", Long.valueOf(l.longValue()), jSONObject);
        }
        if (str != null) {
            LJIJI("anchor_id", str, jSONObject);
        }
        return jSONObject;
    }

    public static void LJIILJJIL(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.privilege.PrivilegeSlardarMonitor", "mer", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC1576470r18
    public final void LJIIIZ(long j, String dressId) throws JSONException {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        JSONObject jSONObjectLJIJ = LJIJ(TuplesKt.to("dress_id", dressId), TuplesKt.to("asset_id", Long.valueOf(j)));
        JSONObject jSONObjectLJIIJ = LJIIJ(null, null, true);
        LJIILJJIL(jSONObjectLJIIJ, jSONObjectLJIJ);
        LJIILL("ttlive_open_asset_play_status", jSONObjectLJIIJ, null, jSONObjectLJIJ);
    }

    public static JSONObject LJIIJ(Integer num, String str, boolean z) {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        LJIJI("status", Integer.valueOf(i), jSONObject);
        LJIJI("error_msg", str, jSONObject);
        LJIJI("error_code", num, jSONObject);
        return jSONObject;
    }

    public static void LJIJI(String str, Object obj, JSONObject jSONObject) {
        if (obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.privilege.PrivilegeSlardarMonitor", "safpu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }

    @Override // X.InterfaceC1576470r18
    public final void LIZ(String userId, JSONObject category, JSONObject metrics) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObject = new JSONObject();
        LJIJI("msg_id", userId, jSONObject);
        LJIILL("ttlive_enter_anim_show_time", category, metrics, jSONObject);
    }

    @Override // X.InterfaceC1576470r18
    public final void LJII(String userId, JSONObject category, JSONObject metrics) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObject = new JSONObject();
        LJIJI("msg_id", userId, jSONObject);
        LJIILL("ttlive_enter_anim_resource_load_status", category, metrics, jSONObject);
    }

    @Override // X.InterfaceC1576470r18
    public final void LJI(int i, long j, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObjectLJIIJ = LJIIJ(null, null, true);
        JSONObject jSONObjectLJIILIIL = LJIILIIL(Long.valueOf(j));
        getClass();
        JSONObject jSONObjectLJIIJJI = LJIIJJI(null, null);
        LJIJI("emoji_size", Integer.valueOf(i), jSONObjectLJIIJJI);
        LJIILL("ttlive_subscribe_emoji_add_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
    }

    @Override // X.InterfaceC1576470r18
    public final void LIZIZ(int i, int i2, String userId, String errorMsg) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObjectLJIIJ = LJIIJ(Integer.valueOf(i2), errorMsg, false);
        JSONObject jSONObjectLJIILIIL = LJIILIIL(null);
        getClass();
        JSONObject jSONObjectLJIIJJI = LJIIJJI(null, null);
        LJIJI("emoji_size", Integer.valueOf(i), jSONObjectLJIIJJI);
        LJIILL("ttlive_subscribe_emoji_add_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
    }

    @Override // X.InterfaceC1576470r18
    public final void LIZJ(int i, long j, long j2, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObjectLJIIJ = LJIIJ(null, null, true);
        JSONObject jSONObjectLJIILIIL = LJIILIIL(Long.valueOf(j2));
        Long lValueOf = Long.valueOf(j);
        getClass();
        JSONObject jSONObjectLJIIJJI = LJIIJJI(lValueOf, null);
        LJIJI("style", Integer.valueOf(i), jSONObjectLJIIJJI);
        LJIILL("ttlive_privilege_danmaku_send_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
    }

    @Override // X.InterfaceC1576470r18
    public final void LJ(long j, long j2, long j3, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObjectLJIIJ = LJIIJ(null, null, true);
        JSONObject jSONObjectLJIILIIL = LJIILIIL(Long.valueOf(j3));
        Long lValueOf = Long.valueOf(j);
        getClass();
        JSONObject jSONObjectLJIIJJI = LJIIJJI(lValueOf, null);
        LJIJI("emoji_id", Long.valueOf(j2), jSONObjectLJIIJJI);
        LJIILL("ttlive_subscribe_send_emoji_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
    }

    @Override // X.InterfaceC1576470r18
    public final void LJFF(String dressId, long j, OpenAssetPlayErrorType errorType, String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObjectLJIJ = LJIJ(TuplesKt.to("dress_id", dressId), TuplesKt.to("asset_id", Long.valueOf(j)));
        JSONObject jSONObjectLJIIJ = LJIIJ(Integer.valueOf(errorType.getValue()), reason, false);
        LJIILJJIL(jSONObjectLJIIJ, jSONObjectLJIJ);
        LJIILL("ttlive_open_asset_play_status_error", jSONObjectLJIIJ, null, jSONObjectLJIJ);
        LJIILL("ttlive_open_asset_play_status", jSONObjectLJIIJ, null, jSONObjectLJIJ);
    }

    public static void LJIILL(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String string;
        Iterator<String> itKeys;
        String string2;
        String string3;
        C1640980shB c1640980shB = new C1640980shB();
        c1640980shB.LIZLLL.LIZ(EventModule.DRESS);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
        Iterator<String> itKeys2 = jSONObject.keys();
        if (itKeys2 != null) {
            while (itKeys2.hasNext()) {
                String next = itKeys2.next();
                Intrinsics.checkNotNull(next);
                Object objOpt = jSONObject.opt(next);
                if (objOpt == null || (string3 = objOpt.toString()) == null) {
                    string3 = "";
                }
                c406200FpX.LIZ(next, string3);
            }
        }
        C406200FpX c406200FpX2 = new C406200FpX(c1640980shB.LIZIZ);
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next2 = itKeys.next();
                Intrinsics.checkNotNull(next2);
                Object objOpt2 = jSONObject2.opt(next2);
                if (objOpt2 == null || (string2 = objOpt2.toString()) == null) {
                    string2 = "";
                }
                c406200FpX2.LIZ(next2, string2);
            }
        }
        C406200FpX c406200FpX3 = new C406200FpX(c1640980shB.LIZJ);
        Iterator<String> itKeys3 = jSONObject3.keys();
        if (itKeys3 != null) {
            while (itKeys3.hasNext()) {
                String next3 = itKeys3.next();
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

    @Override // X.InterfaceC1576470r18
    public final void LIZLLL(int i, int i2, long j, String userId, String errorMsg) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObjectLJIIJ = LJIIJ(Integer.valueOf(i2), errorMsg, false);
        JSONObject jSONObjectLJIILIIL = LJIILIIL(null);
        Long lValueOf = Long.valueOf(j);
        getClass();
        JSONObject jSONObjectLJIIJJI = LJIIJJI(lValueOf, null);
        LJIJI("style", Integer.valueOf(i), jSONObjectLJIIJJI);
        LJIILL("ttlive_privilege_danmaku_send_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
    }

    @Override // X.InterfaceC1576470r18
    public final void LJIIIIZZ(int i, String userId, long j, String errorMsg, long j2) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObjectLJIIJ = LJIIJ(Integer.valueOf(i), errorMsg, false);
        JSONObject jSONObjectLJIILIIL = LJIILIIL(null);
        Long lValueOf = Long.valueOf(j);
        getClass();
        JSONObject jSONObjectLJIIJJI = LJIIJJI(lValueOf, null);
        LJIJI("emoji_id", Long.valueOf(j2), jSONObjectLJIIJJI);
        LJIILL("ttlive_subscribe_send_emoji_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
    }

    public final void LJIIZILJ(long j, long j2, String userId, String anchorId, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        JSONObject jSONObjectLJIIJ = LJIIJ(null, null, true);
        JSONObject jSONObjectLJIILIIL = LJIILIIL(Long.valueOf(j2));
        JSONObject jSONObjectLJIIJJI = LJIIJJI(Long.valueOf(j), anchorId);
        LJIJI("is_vs", Integer.valueOf(z ? 1 : 0), jSONObjectLJIIJJI);
        LJIILL("ttlive_fansclub_me_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
    }

    public static void LJIILLIIL(int i, long j, boolean z, String userId, String anchorId, String errorMsg) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        int i2 = 0;
        JSONObject jSONObjectLJIIJ = LJIIJ(Integer.valueOf(i), errorMsg, false);
        JSONObject jSONObjectLJIILIIL = LJIILIIL(null);
        JSONObject jSONObjectLJIIJJI = LJIIJJI(Long.valueOf(j), anchorId);
        if (z) {
            i2 = 1;
        }
        LJIJI("is_vs", Integer.valueOf(i2), jSONObjectLJIIJJI);
        LJIILL("ttlive_fansclub_me_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
        LJIILL("ttlive_fansclub_me_status_error", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
    }
}
