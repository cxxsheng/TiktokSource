package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0pTT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517160pTT {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;

    public final boolean LIZ() {
        if (this.LIZ > 0 && this.LIZIZ > 0 && this.LIZJ > 0 && this.LIZLLL > 0 && this.LJ > 0 && this.LJFF > 0 && this.LJI > 0) {
            return true;
        }
        return false;
    }

    public final JSONObject LIZLLL() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("on_call_from_js", this.LIZIZ - this.LIZ);
            jSONObject.put("on_decode_end", this.LIZJ - this.LIZ);
            jSONObject.put("on_method_call", this.LIZLLL - this.LIZ);
            jSONObject.put("on_callback_start", this.LJ - this.LIZ);
            jSONObject.put("on_encode_end", this.LJFF - this.LIZ);
            Result.m1866constructorimpl(jSONObject.put("on_callback_end", this.LJI - this.LIZ));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.ki.br.bri12", "tjson", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    public static void LIZIZ(C1517160pTT c1517160pTT) {
        c1517160pTT.getClass();
        c1517160pTT.LJ = System.currentTimeMillis();
    }

    public static void LIZJ(C1517160pTT c1517160pTT) {
        c1517160pTT.getClass();
        c1517160pTT.LJFF = System.currentTimeMillis();
    }
}
