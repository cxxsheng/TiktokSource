package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17x2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21237317x2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(boolean z, long j, String userID, C2479009gn c2479009gn, C2518909nE c2518909nE) throws JSONException {
        long j2;
        int i;
        long j3;
        Intrinsics.checkNotNullParameter(userID, "userID");
        int i2 = !z ? 1 : 0;
        JSONObject jSONObject = new JSONObject();
        long j4 = 0;
        if (c2479009gn != null) {
            j2 = c2479009gn.LIZJ;
        } else {
            j2 = 0;
        }
        BaseMonitor.LJIILIIL(jSONObject, "game_id", j2);
        if (c2479009gn != null) {
            i = c2479009gn.LIZLLL;
        } else {
            i = 0;
        }
        BaseMonitor.LJIILIIL(jSONObject, "play_kind", i);
        BaseMonitor.LJIILIIL(jSONObject, "room_id", j);
        if (c2479009gn != null) {
            j3 = c2479009gn.LIZ;
        } else {
            j3 = 0;
        }
        BaseMonitor.LJIILIIL(jSONObject, "switch_id", j3);
        BaseMonitor.LJIILJJIL(jSONObject, "user_id", userID);
        if (c2518909nE != null) {
            j4 = c2518909nE.LIZ;
        }
        BaseMonitor.LJIILIIL(jSONObject, "invite_id", j4);
        C936910aNa.LJIIIIZZ("ttlive_wgamex_invite_audience_open_game_all", i2, jSONObject);
    }

    public static void LIZJ(long j, String userID, C2479009gn c2479009gn, C2518909nE c2518909nE, String str) throws JSONException {
        long j2;
        int i;
        long j3;
        Intrinsics.checkNotNullParameter(userID, "userID");
        JSONObject jSONObject = new JSONObject();
        long j4 = 0;
        if (c2479009gn != null) {
            j2 = c2479009gn.LIZJ;
        } else {
            j2 = 0;
        }
        BaseMonitor.LJIILIIL(jSONObject, "game_id", j2);
        if (c2479009gn != null) {
            i = c2479009gn.LIZLLL;
        } else {
            i = 0;
        }
        BaseMonitor.LJIILIIL(jSONObject, "play_kind", i);
        BaseMonitor.LJIILIIL(jSONObject, "room_id", j);
        if (c2479009gn != null) {
            j3 = c2479009gn.LIZ;
        } else {
            j3 = 0;
        }
        BaseMonitor.LJIILIIL(jSONObject, "switch_id", j3);
        BaseMonitor.LJIILJJIL(jSONObject, "user_id", userID);
        if (c2518909nE != null) {
            j4 = c2518909nE.LIZ;
        }
        BaseMonitor.LJIILIIL(jSONObject, "invite_id", j4);
        if (str == null) {
            str = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "schema_for_check", str);
        C936910aNa.LJIIIIZZ("ttlive_wgamex_invite_audience_open_game_error", 4, jSONObject);
    }

    public static void LIZ(boolean z, int i, long j, long j2, long j3, long j4, long j5) {
        String str;
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILIIL(jSONObject, "game_id", j4);
        BaseMonitor.LJIILIIL(jSONObject, "play_kind", j5);
        BaseMonitor.LJIILIIL(jSONObject, "room_id", j3);
        BaseMonitor.LJIILIIL(jSONObject, "switch_id", j);
        BaseMonitor.LJIILIIL(jSONObject, "invite_id", j2);
        if (z) {
            str = "ttlive_wgamex_single_invite_track";
        } else {
            str = "ttlive_wgamex_all_invite_track";
        }
        C936910aNa.LJIIIIZZ(str, i, jSONObject);
    }
}
