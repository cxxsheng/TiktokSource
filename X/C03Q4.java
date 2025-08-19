package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.03Q4, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03Q4 extends AbstractC8318036r {
    public final String b = "graphic_detail_playtime_comment";
    public final C879303Oy c = new C879303Oy();
    public final String d = "user_act2";

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.c;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.d;
    }

    @Override // X.AbstractC8318036r
    public final String LJIIIZ() {
        return this.b;
    }

    @Override // X.AbstractC8318036r
    public final void LJIIJ(long j, JSONObject jSONObject) {
        String strOptString;
        if (jSONObject != null) {
            final long jOptLong = jSONObject.optLong("duration");
            String strOptString2 = jSONObject.optString("enter_from");
            if (strOptString2 == null || !TextUtils.equals(strOptString2, "search_middle_page") || (strOptString = jSONObject.optString("group_id")) == null) {
                return;
            }
            C879303Oy c879303Oy = this.c;
            c879303Oy.LIZIZ = strOptString2;
            c879303Oy.LIZJ = strOptString;
            SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Q5
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    Integer num;
                    int i;
                    C886203Rp c886203Rp = C886203Rp.LIZ;
                    C03Q4 c03q4 = this.a;
                    C885903Rm<?> c885903RmLIZLLL = c886203Rp.LIZLLL(c03q4.c, c03q4.d);
                    Integer num2 = null;
                    if (c885903RmLIZLLL != null) {
                        num = c885903RmLIZLLL.LIZIZ;
                    } else {
                        num = null;
                    }
                    if (num instanceof Integer) {
                        num2 = num;
                    }
                    int iLJI = C0G0D.LJI(num2);
                    long j2 = jOptLong;
                    if (j2 > 0) {
                        i = 8192;
                    } else {
                        i = 0;
                    }
                    if (j2 > PageSessionHandleDelay.DEFAULT) {
                        i |= 16384;
                    }
                    if (j2 > 7000) {
                        i |= 32768;
                    }
                    this.a.a.LIZ(Integer.valueOf(iLJI | i));
                }
            });
        }
    }
}
