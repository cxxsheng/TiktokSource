package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.draft.security.database.XbizExprVersion;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.1IBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2383291IBg {

    @SerializedName("session_id")
    public String LIZ;

    @SerializedName("creation_id")
    public String LIZIZ;

    @SerializedName("event_time")
    public Long LIZJ;

    @SerializedName("expr_version")
    public int LIZLLL;

    @SerializedName("action_type")
    public Integer LJ;

    @SerializedName("log_info")
    public String LJFF;

    @SerializedName("event_level")
    public int LJI;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public String LJII;

    @SerializedName("os")
    public String LJIIIIZZ;

    public final void LJII() {
        this.LJI = 2;
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C2383291IBg() {
        long jCurrentTimeMillis;
        synchronized (C1IC6.LIZ) {
            jCurrentTimeMillis = System.currentTimeMillis();
            while (jCurrentTimeMillis == C1IC6.LIZIZ) {
                try {
                    Thread.sleep(1L);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.sec.eve1.tim26", "cuti", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            C1IC6.LIZIZ = jCurrentTimeMillis;
        }
        this.LIZJ = Long.valueOf(jCurrentTimeMillis);
        this.LIZLLL = XbizExprVersion.LIZ();
        this.LJI = 3;
        this.LJII = String.valueOf(C765500Tth.LIZLLL());
        this.LJIIIIZZ = "Android";
    }

    public final void LJFF(Integer num) {
        this.LJ = num;
    }

    public final void LJI(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIIIZZ(Long l) {
        this.LIZJ = l;
    }

    public final void LJIIIZ(String str) {
        this.LJFF = str;
    }

    public final void LJIIJ(String str) {
        this.LIZ = str;
    }
}
