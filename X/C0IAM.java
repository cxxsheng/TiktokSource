package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* renamed from: X.0IAM, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0IAM implements Callable<C0IAL> {
    public final JSONObject c;
    public final C0IAE d;
    public String b = "";
    public final C0IAL a = new C0IAL();

    public abstract String LIZJ();

    public abstract String LIZLLL();

    @Override // java.util.concurrent.Callable
    public final C0IAL call() {
        return LIZ();
    }

    public final C0IAL LIZ() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strLIZLLL = LIZLLL();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C0IAL c0ial = this.a;
            c0ial.LIZJ = strLIZLLL;
            c0ial.LIZ = LIZJ();
            C0IAL c0ial2 = this.a;
            c0ial2.LIZIZ = jCurrentTimeMillis2 - jCurrentTimeMillis;
            c0ial2.LIZLLL = this.b;
            c0ial2.LIZ();
            if (this.c.has("index")) {
                this.a.LJFF = this.c.optInt("index");
            }
            return this.a;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.extra_finger.BaseExtraLoader", "dolo", "java/lang/Exception", ProfileManager.VERSION);
            return this.a;
        }
    }

    public C0IAM(JSONObject jSONObject) {
        this.c = jSONObject;
        C466500IAz c466500IAz = (C466500IAz) C467250IDw.LIZ(C466500IAz.class);
        if (c466500IAz != null) {
            this.d = c466500IAz.LIZIZ;
        }
    }
}
