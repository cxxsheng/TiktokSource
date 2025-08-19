package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0i9P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1235640i9P implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1235610i9M a;
    public final /* synthetic */ C1235430i94 b;

    public RunnableC1235640i9P(C1235610i9M c1235610i9M, C1235430i94 c1235430i94) {
        this.a = c1235610i9M;
        this.b = c1235430i94;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1235700i9V c1235700i9V = this.a.LIZLLL;
        C1235430i94 c1235430i94 = this.b;
        c1235700i9V.getClass();
        if (c1235430i94 instanceof C1235360i8x) {
            try {
                InterfaceC1241000iI3 interfaceC1241000iI3 = c1235700i9V.LIZ;
                String str = "page_trace_node_" + c1235700i9V.LIZIZ.getAndIncrement();
                Gson gson = C1242220iK1.LIZ;
                interfaceC1241000iI3.putString(str, C1242220iK1.LIZJ(C1235400i91.LIZIZ((C1235360i8x) c1235430i94)));
                Result.m1866constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.nod.InletDataStore", "recordNodeToStorage", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        if (c1235430i94 instanceof C1235380i8z) {
            try {
                String str2 = "hybrid_trace_node_" + c1235700i9V.LIZIZ.getAndIncrement();
                InterfaceC1241000iI3 interfaceC1241000iI32 = c1235700i9V.LIZ;
                Gson gson2 = C1242220iK1.LIZ;
                interfaceC1241000iI32.putString(str2, C1242220iK1.LIZJ(C1235400i91.LIZ((C1235380i8z) c1235430i94)));
                c1235700i9V.LIZJ.put(Integer.valueOf(System.identityHashCode(c1235430i94)), str2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.nod.InletDataStore", "recordNodeToStorage", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }
}
