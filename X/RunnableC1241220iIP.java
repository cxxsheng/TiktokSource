package X;

import com.bytedance.squirtle.security.deeplink.impl.config.DeeplinkConfigSettingKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0iIP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1241220iIP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a = "v2";
    public final /* synthetic */ boolean b;
    public final /* synthetic */ C1241160iIJ c;

    public RunnableC1241220iIP(boolean z, C1241160iIJ c1241160iIJ) {
        this.b = z;
        this.c = c1241160iIJ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C1241230iIQ c1241230iIQLIZ = DeeplinkConfigSettingKt.LIZ();
        if (c1241230iIQLIZ.LIZ() && C1241260iIT.LIZ(c1241230iIQLIZ.LIZJ())) {
            String str2 = this.a;
            if (this.b) {
                str = "lazy_load";
            } else {
                str = "pre_load";
            }
            C1241160iIJ c1241160iIJ = this.c;
            C1239060iEv c1239060iEv = new C1239060iEv(-1L, str2, str, Long.valueOf((c1241160iIJ.LIZIZ - c1241160iIJ.LIZ) / 1000), Long.valueOf(this.c.LIZJ), Long.valueOf(this.c.LIZLLL), Long.valueOf(this.c.LJ), c1241160iIJ.LJFF, 0);
            boolean z = C1236240iAN.LIZ;
            C1236240iAN.LIZIZ(new JSONObject(C1242220iK1.LIZJ(c1239060iEv)), null, "roma_load_perf");
        }
    }
}
