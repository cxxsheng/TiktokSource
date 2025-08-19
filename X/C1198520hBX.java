package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hBX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198520hBX<T> implements ChunkDataObserver<T> {
    public final InterfaceC1198620hBh<T> LIZ;
    public final C1183050gma LIZIZ;
    public long LIZJ;

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    public final void onComplete() {
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIZ(this.LIZIZ).LJIJI(this.LIZJ);
        this.LIZ.onComplete();
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    public final void onFailed(Throwable th) {
        this.LIZ.onFailed(th);
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    public final void onNext(T t2) {
        this.LIZJ = System.currentTimeMillis();
        this.LIZ.onNext(t2);
    }

    public C1198520hBX(InterfaceC1198620hBh<T> repo, C1183050gma c1183050gma) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.LIZ = repo;
        this.LIZIZ = c1183050gma;
    }
}
