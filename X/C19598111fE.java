package X;

import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import org.json.JSONObject;

/* renamed from: X.11fE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19598111fE {
    public final String LIZ;
    public final LiveTracingMonitor.EventModule LIZIZ;
    public JSONObject LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;
    public boolean LJFF;

    public final C19598211fF LIZ() {
        C19598211fF c19598211fF = new C19598211fF();
        c19598211fF.LIZLLL = this.LIZJ;
        c19598211fF.LIZIZ = this.LIZIZ;
        c19598211fF.LIZ = this.LIZ;
        c19598211fF.LIZJ = this.LJ;
        c19598211fF.LJ = this.LIZLLL;
        c19598211fF.LJFF = this.LJFF;
        return c19598211fF;
    }

    public C19598111fE(LiveTracingMonitor.EventModule eventModule) {
        this.LIZ = "ttlive_cert_minor_intercept";
        this.LIZIZ = eventModule;
    }

    public C19598111fE(String str) {
        this.LIZ = str;
        this.LIZIZ = LiveTracingMonitor.EventModule.common;
    }
}
