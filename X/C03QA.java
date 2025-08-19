package X;

import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.03QA, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03QA extends AbstractC8318036r {
    public final String b = "graphic_detail_playtime_comment";
    public final C03P5 c = new C03P5();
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
            String strLIZ = C03QE.LIZ(jSONObject);
            if (strLIZ == null || !C03QE.LIZIZ(strLIZ) || (strOptString = jSONObject.optString("group_id")) == null) {
                return;
            }
            C03P5 c03p5 = this.c;
            c03p5.LIZIZ = strLIZ;
            c03p5.LIZJ = strOptString;
            SequenceWorkThread.LIZ(new Runnable() { // from class: X.03QC
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    Integer num;
                    int i;
                    C886203Rp c886203Rp = C886203Rp.LIZ;
                    C03QA c03qa = this.a;
                    C885903Rm<?> c885903RmLIZLLL = c886203Rp.LIZLLL(c03qa.c, c03qa.d);
                    Integer num2 = null;
                    if (c885903RmLIZLLL != null) {
                        num = c885903RmLIZLLL.LIZIZ;
                    } else {
                        num = null;
                    }
                    if (num instanceof Integer) {
                        num2 = num;
                    }
                    int iAtLeastZeroInt = NullableExtensionsKt.atLeastZeroInt(num2);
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
                    this.a.a.LIZ(Integer.valueOf(iAtLeastZeroInt | i));
                }
            });
        }
    }
}
