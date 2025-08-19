package com.bytedance.android.chunkstreamprediction.network;

import X.C1172440gVT;
import X.C1201100hFh;
import X.C1201130hFk;
import X.InterfaceC1201110hFi;
import X.InterfaceC1201120hFj;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes20.dex */
public class ChunkDataStream<T> {
    public InterfaceC1201110hFi<T> LIZIZ;
    public final C1201130hFk LIZ = new C1201130hFk();
    public final Map<Class<?>, InterfaceC1201120hFj> LIZJ = new HashMap();
    public C1172440gVT LIZLLL = new C1172440gVT();

    public ChunkDataStream(InterfaceC1201110hFi<T> interfaceC1201110hFi) {
        this.LIZIZ = interfaceC1201110hFi;
    }

    public void subscribe(ChunkDataObserver<T> chunkDataObserver) {
        if (this.LIZIZ != null) {
            this.LIZ.i("ChunkDataStream", "subscribe");
            this.LIZIZ.LIZ(this, new C1201100hFh(this, chunkDataObserver));
        }
        this.LIZIZ = null;
    }

    public final void LIZ(Class<?> cls, InterfaceC1201120hFj interfaceC1201120hFj) {
        C1201130hFk c1201130hFk = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerParamInjector for ");
        sb.append(cls);
        c1201130hFk.i("ChunkDataStream", StringBuilderCache.release(sb));
        ((HashMap) this.LIZJ).put(cls, interfaceC1201120hFj);
    }
}
