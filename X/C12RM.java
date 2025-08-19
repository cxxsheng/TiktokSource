package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12RM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C12RH a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;

    public C12RM(C12RH c12rh, float f, float f2, float f3, float f4) {
        this.a = c12rh;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        C12RH c12rh = this.a;
        Function3<? super Float, ? super Float, ? super JSONObject, Unit> function3 = c12rh.LJIIIZ;
        if (function3 != null) {
            float f = this.c;
            float f2 = this.d;
            float f3 = this.e;
            float f4 = this.b;
            if (c12rh.LIZLLL == null) {
                c12rh.LIZLLL = new JSONObject();
            }
            JSONObject jSONObject = c12rh.LIZLLL;
            if (jSONObject != null) {
                jSONObject.put("max", Float.valueOf(f));
            }
            JSONObject jSONObject2 = c12rh.LIZLLL;
            if (jSONObject2 != null) {
                jSONObject2.put("min", Float.valueOf(f2));
            }
            JSONObject jSONObject3 = c12rh.LIZLLL;
            if (jSONObject3 != null) {
                jSONObject3.put("avg", Float.valueOf(f3));
            }
            function3.invoke(Float.valueOf(f4), Float.valueOf(f3), null);
        }
        C12RH c12rh2 = this.a;
        if (c12rh2.LJ) {
            c12rh2.LIZJ = this.b;
            C19797812Rh c19797812Rh = c12rh2.LJI;
            if (c19797812Rh == null) {
                c12rh2.LJI = new C19797812Rh(this.c, this.d, this.e);
                return;
            }
            float f5 = this.c;
            float f6 = this.d;
            float f7 = this.e;
            c19797812Rh.LIZ = f5;
            c19797812Rh.LIZIZ = f6;
            c19797812Rh.LIZJ = f7;
        }
    }
}
