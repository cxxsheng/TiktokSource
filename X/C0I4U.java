package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* renamed from: X.0I4U, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0I4U implements Callable<C0I4T> {
    public final Context a;
    public final C0I4Q b;
    public JSONObject e;
    public String d = "";
    public final C0I4T c = new C0I4T();

    public abstract String LIZJ();

    public abstract String LIZLLL();

    public String LIZ() {
        return this.d;
    }

    @Override // java.util.concurrent.Callable
    public final C0I4T call() {
        try {
            C0I4Q c0i4q = this.b;
            this.e = (JSONObject) ((HashMap) c0i4q.LIZIZ).get(LIZJ());
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strLIZLLL = LIZLLL();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C0I4T c0i4t = this.c;
            c0i4t.LIZJ = strLIZLLL;
            c0i4t.LIZ = LIZJ();
            C0I4T c0i4t2 = this.c;
            c0i4t2.LIZIZ = jCurrentTimeMillis2 - jCurrentTimeMillis;
            c0i4t2.LIZLLL = LIZ();
            this.c.LIZ();
            return this.c;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.BaseExtraLoader", "dolo", "java/lang/Exception", ProfileManager.VERSION);
            return this.c;
        }
    }

    public C0I4U(Context context, C0I4Q c0i4q) {
        this.a = context;
        this.b = c0i4q;
    }
}
