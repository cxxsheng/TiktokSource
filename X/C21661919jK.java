package X;

import android.text.TextUtils;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.19jK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21661919jK implements InterfaceC21673419lB {
    public final C21654119i4 LIZ;
    public final C21664819jn LIZIZ;
    public volatile C21663319jY LIZJ;

    @Override // X.InterfaceC21673419lB
    public final boolean LIZ() {
        return !(!((ArrayList) this.LIZ.LJ).isEmpty());
    }

    public C21661919jK(final C21664819jn c21664819jn, final C21654119i4 c21654119i4) {
        this.LIZIZ = c21664819jn;
        this.LIZ = c21654119i4;
        if (!C21667519kE.LIZIZ()) {
            C21667519kE.LIZJ("sampling_config", new C0H2H() { // from class: X.19j2
                @Override // X.C0H2H
                public final Object fetch() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("appId", c21664819jn.c.LJIIIIZZ);
                        jSONObject.put("config", c21654119i4.LIZJ);
                        return jSONObject;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.app1.fi.SamplingFilter$1", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                        return jSONObject;
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC21673419lB
    public final boolean LIZIZ(MonitorKey monitorKey, String str, String str2) {
        C21663319jY c21663319jY;
        Map<String, List<Set<String>>> map;
        Map<String, List<Map<String, Object>>> map2;
        if (!MonitorKey.event_v3.equals(monitorKey) && !MonitorKey.log_data.equals(monitorKey)) {
            return false;
        }
        C21654119i4 c21654119i4 = this.LIZ;
        if (this.LIZJ != null) {
            c21663319jY = this.LIZJ;
        } else {
            this.LIZJ = new C21663319jY(this);
            c21663319jY = this.LIZJ;
        }
        Iterator it = ((ArrayList) c21654119i4.LJ).iterator();
        while (it.hasNext()) {
            AbstractC21667619kF abstractC21667619kF = (AbstractC21667619kF) it.next();
            abstractC21667619kF.getClass();
            if (!TextUtils.isEmpty(str)) {
                Set<String> set = abstractC21667619kF.LIZIZ;
                if (set == null || !set.contains(str)) {
                    if (!TextUtils.isEmpty(str2) && (((map = abstractC21667619kF.LIZJ) != null && map.containsKey(str)) || ((map2 = abstractC21667619kF.LIZLLL) != null && map2.containsKey(str)))) {
                        try {
                            if (abstractC21667619kF.LIZIZ(str, new JSONObject(str2))) {
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.app1.sampling.AbsSamplingStrategy", "isEventMatchString", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
                return abstractC21667619kF.LIZJ(c21663319jY);
            }
        }
        return false;
    }
}
