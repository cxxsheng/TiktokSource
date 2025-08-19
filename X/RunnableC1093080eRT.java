package X;

import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0eRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1093080eRT implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String b;
    public final /* synthetic */ Throwable c;
    public final /* synthetic */ boolean a = true;
    public final /* synthetic */ String d = "long_panel";

    public RunnableC1093080eRT(String str, Throwable th) {
        this.b = str;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ApmAgent.monitorEvent("VideoAI_Entry", C1093120eRX.LIZ(this.b, this.c, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("entrance_location", this.d)), this.a), null, C1093120eRX.LIZIZ(this.c));
    }
}
