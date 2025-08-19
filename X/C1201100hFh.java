package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkDataException;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.0hFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1201100hFh<T> implements ChunkDataObserver<T> {
    public final /* synthetic */ ChunkDataObserver LIZ;
    public final /* synthetic */ ChunkDataStream LIZIZ;

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    public final void onComplete() {
        this.LIZ.onComplete();
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    public final void onFailed(Throwable th) {
        HashMap map = new HashMap();
        SsResponse ssResponse = this.LIZIZ.LIZLLL.LIZ;
        if (ssResponse != null) {
            map.put("status_code", String.valueOf(ssResponse.code()));
            for (Header header : ssResponse.headers()) {
                map.put(header.getName(), header.getValue());
            }
        }
        this.LIZ.onFailed(new ChunkDataException(th, map));
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    public final void onNext(T t2) {
        ChunkDataStream chunkDataStream = this.LIZIZ;
        C1201130hFk c1201130hFk = chunkDataStream.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("injectSessionParams to ");
        sb.append(t2);
        c1201130hFk.i("ChunkDataStream", StringBuilderCache.release(sb));
        for (Map.Entry entry : ((HashMap) chunkDataStream.LIZJ).entrySet()) {
            if (((Class) entry.getKey()).isAssignableFrom(t2.getClass())) {
                ((InterfaceC1201120hFj) entry.getValue()).LIZ(t2);
            }
        }
        this.LIZ.onNext(t2);
    }

    public C1201100hFh(ChunkDataStream chunkDataStream, ChunkDataObserver chunkDataObserver) {
        this.LIZIZ = chunkDataStream;
        this.LIZ = chunkDataObserver;
    }
}
