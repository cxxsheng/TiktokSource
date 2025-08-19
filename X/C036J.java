package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.036J, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C036J extends AbstractC8318036r {
    public static final C036J b = new C036J();
    public static final String c = "search";
    public static final C8147030c d = C8146030b.LIZ;
    public static final String e = "search_enter_method";

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return d;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return e;
    }

    @Override // X.AbstractC8318036r
    public final String LJIIIZ() {
        return c;
    }

    @Override // X.AbstractC8318036r
    public final void LJIIJ(long j, JSONObject jSONObject) {
        final String strOptString;
        if (jSONObject != null && (strOptString = jSONObject.optString("enter_method")) != null) {
            SequenceWorkThread.LIZ(new Runnable() { // from class: X.036D
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C036J.b.a.LIZ(strOptString);
                }
            });
        }
    }
}
