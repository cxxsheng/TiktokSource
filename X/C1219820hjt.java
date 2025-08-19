package X;

import Y.AContinuationS310S0200000_26;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.search.sse.api.SseNetworkApi;
import com.ss.android.ugc.aweme.search.sse.common.SseGson;
import com.ss.android.ugc.aweme.search.sse.model.LoadState;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hjt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219820hjt implements InterfaceC1219910hk2 {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public C1894850zIe LIZLLL;
    public PthreadTimer LJ;
    public Task<TypedInput> LJFF;
    public final C1196770h8i<C1219840hjv> LJI;
    public final C1196770h8i<C1219840hjv> LJII;
    public Map<String, Object> LJIIIIZZ;

    @Override // X.InterfaceC1219910hk2
    public final void LJIJJ() {
        C1894850zIe c1894850zIe = this.LIZLLL;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC1219910hk2
    public final boolean isCanceled() {
        Task<TypedInput> task = this.LJFF;
        if (task != null && task.isCancelled()) {
            return true;
        }
        C1894850zIe c1894850zIe = this.LIZLLL;
        if (c1894850zIe != null && c1894850zIe.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1219910hk2
    public final void LJJ() {
        C1894850zIe c1894850zIe = this.LIZLLL;
        if (c1894850zIe != null && !c1894850zIe.LIZIZ()) {
            LJIJJ();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> map = this.LJIIIIZZ;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastParams");
            map = null;
        }
        linkedHashMap.putAll(map);
        LIZ(linkedHashMap, true);
    }

    @Override // X.InterfaceC1219910hk2
    public final void LJIJJLI(C1219840hjv sseNetworkState) {
        Intrinsics.checkNotNullParameter(sseNetworkState, "sseNetworkState");
        C1196770h8i.LJ(this.LJII, sseNetworkState);
    }

    @Override // X.InterfaceC1219910hk2
    public final void LJIL(C1219840hjv sseNetworkState) {
        Intrinsics.checkNotNullParameter(sseNetworkState, "sseNetworkState");
        C1196770h8i.LJ(this.LJI, sseNetworkState);
    }

    public final void LIZ(Map<String, Object> params, boolean z) {
        SseNetworkApi sseNetworkApi;
        C1894860zIf c1894860zIfLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = new C1894850zIe();
        this.LJ = new PthreadTimer("SseChunkStreamNetworkCore");
        if (!z) {
            this.LJIIIIZZ = params;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        if (this.LIZIZ == null) {
            SseNetworkApi.LIZ.getClass();
            SseNetworkApi value = SseNetworkApi.Companion.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            sseNetworkApi = value;
        } else {
            sseNetworkApi = (SseNetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(this.LIZIZ).build().create(SseNetworkApi.class);
        }
        Task<TypedInput> taskSearchSseDataTask = sseNetworkApi.searchSseDataTask(this.LIZ, linkedHashMap);
        C1196770h8i.LJ(this.LJII, new C1219840hjv(LoadState.START, null, null, null, 0L, 0L, 62));
        this.LJFF = taskSearchSseDataTask;
        AContinuationS310S0200000_26 aContinuationS310S0200000_26 = new AContinuationS310S0200000_26(this, taskSearchSseDataTask, 10);
        ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
        C1894850zIe c1894850zIe = this.LIZLLL;
        if (c1894850zIe != null) {
            c1894860zIfLIZ = c1894850zIe.LIZ();
        } else {
            c1894860zIfLIZ = null;
        }
        taskSearchSseDataTask.continueWith(aContinuationS310S0200000_26, executorService, c1894860zIfLIZ);
        PthreadTimer pthreadTimer = this.LJ;
        if (pthreadTimer != null) {
            pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.0hjx
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        if (this.b.LIZLLL != null && (!r0.LIZIZ())) {
                            C1196770h8i.LJ(this.b.LJII, new C1219840hjv(LoadState.ERROR, null, new Throwable("timeout"), "timeout", 0L, 0L, 50));
                        }
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            }, this.LIZJ);
        }
        Intrinsics.checkNotNullExpressionValue(SseGson.LIZIZ.getValue().LIZ.getValue(), "getValue(...)");
    }

    public C1219820hjt(String path, String str, long j) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LJI = new C1196770h8i<>();
        this.LJII = new C1196770h8i<>();
    }
}
