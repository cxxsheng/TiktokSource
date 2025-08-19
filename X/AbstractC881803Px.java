package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.03Px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC881803Px<T> extends AbstractC8318036r {
    public final C879303Oy b = new C879303Oy();

    public abstract Object LJIIJJI(long j, JSONObject jSONObject);

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.b;
    }

    @Override // X.AbstractC8318036r
    public final void LJIIJ(long j, JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        if (jSONObject == null || (strOptString = jSONObject.optString("fanta_scene")) == null || (strOptString2 = jSONObject.optString("fe_flag")) == null) {
            return;
        }
        if ((!TextUtils.equals(strOptString, "search_middle_page") && !TextUtils.equals(strOptString2, "lynx")) || jSONObject.optInt("aweme_type") == 101 || (strOptString3 = jSONObject.optString("group_id")) == null) {
            return;
        }
        C879303Oy c879303Oy = this.b;
        c879303Oy.LIZIZ = strOptString;
        c879303Oy.LIZJ = strOptString3;
        final Object objLJIIJJI = LJIIJJI(j, jSONObject);
        if (objLJIIJJI == null) {
            return;
        }
        SequenceWorkThread.LIZ(new Runnable(this) { // from class: X.03Py
            public CallbackRunnable _d_p;
            public final /* synthetic */ AbstractC881803Px<Object> a;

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
