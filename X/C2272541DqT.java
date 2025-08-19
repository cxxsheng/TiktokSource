package X;

import com.bytedance.lightleakcananry.LightLeakCanary;
import org.json.JSONObject;

/* renamed from: X.1DqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2272541DqT implements InterfaceC2272721Dql {
    public final void LIZ(JSONObject jSONObject) {
        if (C2272551DqU.h == null) {
            synchronized (C2272551DqU.class) {
                C2272551DqU.h = new C2272551DqU();
            }
        }
        C2272551DqU c2272551DqU = C2272551DqU.h;
        jSONObject.put("activity_cur_used", c2272551DqU.b.get() - c2272551DqU.c.get());
        jSONObject.put("activity_cur_started", c2272551DqU.d.get() - c2272551DqU.g.get());
        jSONObject.put("activity_cur_resumed", c2272551DqU.e.get() - c2272551DqU.f.get());
        jSONObject.put("activity_created", c2272551DqU.b.get());
        jSONObject.put("activity_destroyed", c2272551DqU.c.get());
        jSONObject.put("activity_count", C1263780isn.LIZ());
        LightLeakCanary lightLeakCanary = LightLeakCanary.LJ;
        jSONObject.put("activity_leaked", lightLeakCanary.LIZLLL());
        jSONObject.put("fragment_cur_used", c2272551DqU.a.a.get() - c2272551DqU.a.b.get());
        jSONObject.put("fragment_cur_started", c2272551DqU.a.c.get() - c2272551DqU.a.f.get());
        jSONObject.put("fragment_cur_resumed", c2272551DqU.a.d.get() - c2272551DqU.a.e.get());
        jSONObject.put("fragment_created", c2272551DqU.a.a.get());
        jSONObject.put("fragment_destroyed", c2272551DqU.a.b.get());
        jSONObject.put("fragment_count", C1263780isn.LIZIZ());
        jSONObject.put("fragment_leaked", lightLeakCanary.LJ());
        jSONObject.put("fragment_cur_view_created", c2272551DqU.a.g.get() - c2272551DqU.a.h.get());
        jSONObject.put("fragment_cur_attached", c2272551DqU.a.j.get() - c2272551DqU.a.i.get());
    }
}
