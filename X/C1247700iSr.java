package X;

import com.bytedance.helios.consumer.LogUploader;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iSr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247700iSr implements InterfaceC1247570iSe {
    public InterfaceC1248080iTT LIZ;

    @Override // X.InterfaceC1247570iSe
    public final String LIZ() {
        return "ExceptionEvent";
    }

    @Override // X.InterfaceC1247570iSe
    public final void LIZIZ(InterfaceC1247650iSm interfaceC1247650iSm) {
        String name;
        final C1247740iSv c1247740iSv = (C1247740iSv) interfaceC1247650iSm;
        C1247330iSG c1247330iSG = C1247690iSq.LIZIZ;
        if (c1247330iSG != null && c1247330iSG.LIZJ) {
            Throwable th = c1247740iSv.b;
            StringBuilder sb = new StringBuilder();
            sb.append(th.getClass().getName());
            sb.append(": ");
            sb.append(th.getMessage());
            sb.append('\n');
            StackTraceElement[] stackTrace = th.getStackTrace();
            Intrinsics.checkExpressionValueIsNotNull(stackTrace, "throwable.stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append("at ");
                sb.append(stackTraceElement.toString());
                sb.append('\n');
            }
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
            String strValueOf = String.valueOf(string.hashCode());
            Map linkedHashMap = c1247740iSv.d;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            linkedHashMap.put("StackHash", strValueOf);
            InterfaceC1248080iTT interfaceC1248080iTT = this.LIZ;
            if (interfaceC1248080iTT != null) {
                String str = c1247740iSv.c;
                Thread thread = c1247740iSv.a;
                if (thread == null || (name = thread.getName()) == null) {
                    Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                    Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                    name = threadCurrentThread.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "Thread.currentThread().name");
                }
                interfaceC1248080iTT.LIZIZ(string, str, name, linkedHashMap, MapsKt__MapsKt.mapOf(TuplesKt.to("StackHash", strValueOf), TuplesKt.to("Label", c1247740iSv.c), TuplesKt.to("EventType", "HeliosException")));
            }
            C1247330iSG c1247330iSG2 = C1247690iSq.LIZIZ;
            if (c1247330iSG2 != null && c1247330iSG2.LIZLLL) {
                Lazy lazy = LogUploader.LIZ;
                LogUploader.LIZLLL();
            }
            HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
            if (heliosEnvImpl.LJI() && c1247740iSv.e) {
                C548201y9.LIZ().post(new Runnable() { // from class: X.0iTN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        throw c1247740iSv.b;
                    }
                });
            }
        }
    }
}
