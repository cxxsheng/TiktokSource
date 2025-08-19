package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Fti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325511Fti {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ = "success";
    public String LJFF = "";

    public final void LJ() {
        C2325971FuS.LJFF(LIZIZ(), "request_start");
        this.LIZ = System.currentTimeMillis();
    }

    public final String LIZIZ() {
        if (this.LJFF.length() == 0) {
            this.LJFF = C2325971FuS.LIZ("ec_perf_duration_shopping_guide_ai_bot_api_request");
        }
        return this.LJFF;
    }

    public final void LIZJ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<String> itKeys = params.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = params.opt(next);
            if (objOpt != null) {
                Intrinsics.checkNotNull(next);
                LIZ(objOpt, next);
            }
        }
    }

    public final void LIZ(Object obj, String str) {
        C2325971FuS.LIZJ(obj, LIZIZ(), str);
    }

    public final void LIZLLL(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2325971FuS.LJFF(LIZIZ(), "request_end");
        LIZ(Integer.valueOf(i), "code");
        LIZ(msg, "message");
        LIZ(Long.valueOf(this.LIZIZ), "max_waiting_duration");
        LIZ(Integer.valueOf(this.LIZJ), "chunk_count");
        LIZ(Integer.valueOf(this.LIZLLL), "chunk_status_code");
        LIZ(this.LJ, "chunk_status_message");
        C2325971FuS.LJFF(LIZIZ(), "initial");
        C2325971FuS.LJFF(LIZIZ(), "render_start");
        C2325971FuS.LJFF(LIZIZ(), "render_end");
        C2325971FuS.LIZLLL(LIZIZ());
        this.LJFF = "";
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = "success";
    }
}
