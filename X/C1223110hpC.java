package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.HFreqLooperOpt4AB;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223110hpC implements InterfaceC1288720jX1 {
    public boolean LIZ;
    public final Map<String, Integer> LIZIZ = new HashMap();
    public String LIZJ = "";
    public final C1223120hpD LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0hpD, X.0jBC] */
    public C1223110hpC() {
        ?? r1 = new AbstractC1275190jBC() { // from class: X.0hpD
            public String a;

            @Override // X.AbstractC1275190jBC
            public final void dispatchBegin(String str) {
                super.dispatchBegin(str);
                if (!this.b.LIZ) {
                    return;
                }
                this.a = str;
            }

            @Override // X.AbstractC1275190jBC
            public final void dispatchEnd(long j, long j2, long j3, long j4, boolean z) {
                super.dispatchEnd(j, j2, j3, j4, z);
                C1223110hpC c1223110hpC = this.b;
                if (!c1223110hpC.LIZ) {
                    return;
                }
                c1223110hpC.LIZIZ.put(this.a, Integer.valueOf((int) (j3 - j)));
            }
        };
        this.LIZLLL = r1;
        if (!HFreqLooperOpt4AB.LIZIZ()) {
            MainThreadMonitor.LJJII.LIZLLL(r1);
        }
    }

    @Override // X.InterfaceC1288720jX1
    public final String LIZ(String str) {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1288720jX1
    public final void start(String str) {
        this.LIZ = true;
        this.LIZJ = "";
        ((HashMap) this.LIZIZ).clear();
        if (HFreqLooperOpt4AB.LIZIZ()) {
            MainThreadMonitor.LJJII.LIZLLL(this.LIZLLL);
        }
    }

    @Override // X.InterfaceC1288720jX1
    public final void stop(String str) throws JSONException, NoSuchFieldException, SecurityException {
        if (HFreqLooperOpt4AB.LIZIZ()) {
            MainThreadMonitor.LJJII.LJIIJJI(this.LIZLLL);
        }
        int i = 0;
        this.LIZ = false;
        int size = ((HashMap) this.LIZIZ).size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (Map.Entry entry : ((HashMap) this.LIZIZ).entrySet()) {
            if (((Integer) entry.getValue()).intValue() > 48) {
                i++;
            } else if (((Integer) entry.getValue()).intValue() > 16) {
                i2++;
            } else if (((Integer) entry.getValue()).intValue() > 8) {
                i3++;
            } else if (((Integer) entry.getValue()).intValue() > 3) {
                i4++;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("total", size);
            jSONObject.put("count48", i);
            jSONObject.put("count16", i2);
            jSONObject.put("count8", i3);
            jSONObject.put("count3", i4);
            jSONObject.put("count0", (((size - i4) - i3) - i2) - i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("msg", jSONObject);
            this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fp.at.mes49", "sta12", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
