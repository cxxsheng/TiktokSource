package X;

import android.content.Intent;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0HX8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HX8 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Intent a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ C446690HWu c;
    public final /* synthetic */ C0HX2 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ JSONObject h;
    public final /* synthetic */ C446540HWf i;

    @Override // java.lang.Runnable
    public final void run() {
        final String className;
        boolean zLIZLLL;
        C446540HWf c446540HWf = this.i;
        Intent intent = this.a;
        Map map = this.b;
        c446540HWf.getClass();
        C446540HWf.LJIIIIZZ(intent, map);
        if (this.a.getComponent() != null) {
            className = this.a.getComponent().getClassName();
        } else {
            className = "";
        }
        C446540HWf c446540HWf2 = this.i;
        String str = this.c.LIZ;
        List<String> list = this.d.LJI;
        c446540HWf2.getClass();
        if (!C446540HWf.LIZJ(str, list)) {
            ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(this.c, this.e, "start_activity", className, "not wakeup because partner is alive", this.f, this.g, this.h));
            return;
        }
        if (ToolUtils.LJJIFFI(this.i.a)) {
            zLIZLLL = !ActivityLifecycleObserver.getIns().isBackGround();
        } else {
            zLIZLLL = C441120HBj.LIZIZ().LIZLLL();
        }
        if (zLIZLLL) {
            ((C0HX9) C443700HLh.LIZ.LIZIZ()).LIZ(this.a.toUri(0), new InterfaceC447020HYb() { // from class: X.0HXX
                @Override // X.InterfaceC447020HYb
                public final void LIZ(String str2, boolean z) throws NumberFormatException {
                    if (z) {
                        this.LIZIZ.i.getClass();
                        C0HTH.LIZ("WakeUpService", "wakeupComponent start activity success");
                        C446750HXa.LIZJ().LIZ(this.LIZIZ.c.LIZ, true);
                        C0HLL c0hllLJII = C443700HLh.LIZ.LJII();
                        C0HX8 c0hx8 = this.LIZIZ;
                        ((C0HWL) c0hllLJII).LJIILLIIL(C0HWN.LIZJ(c0hx8.c, c0hx8.e, "start_activity", className, c0hx8.f, c0hx8.g, c0hx8.h));
                        return;
                    }
                    C0HLL c0hllLJII2 = C443700HLh.LIZ.LJII();
                    C0HX8 c0hx82 = this.LIZIZ;
                    ((C0HWL) c0hllLJII2).LJIILLIIL(C0HWN.LIZ(c0hx82.c, c0hx82.e, "start_activity", className, str2, c0hx82.f, c0hx82.g, c0hx82.h));
                    this.LIZIZ.i.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("wakeupComponent start activity error:");
                    sb.append(str2);
                    C0HTH.LIZIZ("WakeUpService", StringBuilderCache.release(sb));
                }
            });
        } else {
            this.i.getClass();
            C0HTH.LIZ("WakeUpService", "wakeupComponent start activity app is is background");
            ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(this.c, this.e, "start_activity", className, "app is in background", this.f, this.g, this.h));
        }
    }

    public C0HX8(int i, Intent intent, C0HX2 c0hx2, C446690HWu c446690HWu, C446540HWf c446540HWf, String str, Map map, JSONObject jSONObject, boolean z) {
        this.i = c446540HWf;
        this.a = intent;
        this.b = map;
        this.c = c446690HWu;
        this.d = c0hx2;
        this.e = i;
        this.f = str;
        this.g = z;
        this.h = jSONObject;
    }
}
