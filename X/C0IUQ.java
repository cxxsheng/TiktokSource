package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0IUQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IUQ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C12TX a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Function1<Boolean, Unit> d;

    /* JADX WARN: Multi-variable type inference failed */
    public C0IUQ(C12TX c12tx, JSONObject jSONObject, int i, Function1<? super Boolean, Unit> function1) {
        this.a = c12tx;
        this.b = jSONObject;
        this.c = i;
        this.d = function1;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        boolean zLJIIIIZZ;
        C12TX c12tx = this.a;
        JSONObject jSONObject = this.b;
        int i = this.c;
        c12tx.getClass();
        if (jSONObject == null) {
            zLJIIIIZZ = true;
        } else {
            zLJIIIIZZ = c12tx.LJIIIIZZ(i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        Function1<Boolean, Unit> function1 = this.d;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zLJIIIIZZ));
        }
    }
}
