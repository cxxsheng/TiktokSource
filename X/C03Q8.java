package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.03Q8, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C03Q8<T> extends AbstractC8318036r {
    public final C03P5 b = new C03P5();

    public abstract Object LJIIJJI(long j, JSONObject jSONObject);

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.b;
    }

    @Override // X.AbstractC8318036r
    public final void LJIIJ(long j, JSONObject jSONObject) {
        String strOptString;
        String strLIZ = C03QE.LIZ(jSONObject);
        if (strLIZ == null || !C03QE.LIZIZ(strLIZ) || jSONObject == null || jSONObject.optInt("aweme_type") == 101 || (strOptString = jSONObject.optString("group_id")) == null) {
            return;
        }
        C03P5 c03p5 = this.b;
        c03p5.LIZIZ = strLIZ;
        c03p5.LIZJ = strOptString;
        final Object objLJIIJJI = LJIIJJI(j, jSONObject);
        if (objLJIIJJI == null) {
            return;
        }
        SequenceWorkThread.LIZ(new Runnable(this) { // from class: X.03QG
            public CallbackRunnable _d_p;
            public final /* synthetic */ C03Q8<Object> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.LIZ(objLJIIJJI);
            }
        });
    }
}
