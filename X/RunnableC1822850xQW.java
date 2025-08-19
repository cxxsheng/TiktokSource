package X;

import com.bytedance.android.xr.interaction.utils.FrequencyController;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1822850xQW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FrequencyController a;
    public final /* synthetic */ Function2<FrequencyController.SendState, Object, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC1822850xQW(FrequencyController frequencyController, Function2<? super FrequencyController.SendState, Object, Unit> function2) {
        this.a = frequencyController;
        this.b = function2;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        boolean z;
        BlockingDeque<InterfaceC1823350xRK> blockingDeque = this.a.LIZJ;
        if (blockingDeque != null && !blockingDeque.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Object objTake = ((LinkedBlockingDeque) this.a.LIZJ).take();
            FrequencyController frequencyController = this.a;
            Function2<FrequencyController.SendState, Object, Unit> function2 = this.b;
            InterfaceC1823350xRK interfaceC1823350xRK = (InterfaceC1823350xRK) objTake;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("waiting 1s or receive last response then seqId: ");
            sb.append(interfaceC1823350xRK.getLogId());
            sb.append(" start to invoke");
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_frequency] FrequencyController", StringBuilderCache.release(sb), 1);
            Function2<InterfaceC1823350xRK, Function2<? super FrequencyController.SendState, Object, Unit>, Unit> function22 = frequencyController.LIZIZ;
            Intrinsics.checkNotNull(interfaceC1823350xRK);
            function22.invoke(interfaceC1823350xRK, function2);
            Iterator it = CollectionsKt___CollectionsKt.toMutableList((Collection) frequencyController.LIZJ).iterator();
            while (it.hasNext()) {
                it.next();
                if (function2 != null) {
                    function2.invoke(FrequencyController.SendState.STATE_CANCEL, null);
                }
            }
            ((LinkedBlockingDeque) frequencyController.LIZJ).clear();
            frequencyController.LIZLLL = null;
            return;
        }
        this.a.LIZLLL = null;
    }
}
