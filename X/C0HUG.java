package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0HUG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HUG {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final ArrayList<String> LJ = new ArrayList<>();

    public final void LIZ(int i, int i2) {
        if (i > 0 && i2 > 0) {
            HashMap map = new HashMap();
            map.put("w", Integer.valueOf(i));
            map.put("h", Integer.valueOf(i2));
            map.put("t", Long.valueOf(System.currentTimeMillis()));
            try {
                C0HKT.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), this.LJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.vie47", "mayathis", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LIZ = 0;
            this.LIZIZ = 0;
        }
    }
}
