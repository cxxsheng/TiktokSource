package X;

import com.facebook.cache.common.CacheEvent;
import com.facebook.cache.common.CacheEventListener;

/* renamed from: X.0zHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894280zHj implements CacheEventListener {
    public final /* synthetic */ InterfaceC1894290zHk a;

    @Override // com.facebook.cache.common.CacheEventListener
    public final void onCleared() {
        InterfaceC1894290zHk interfaceC1894290zHk = this.a;
        if (interfaceC1894290zHk != null) {
            interfaceC1894290zHk.onCleared();
        }
    }

    public C1894280zHj(InterfaceC1894290zHk interfaceC1894290zHk) {
        this.a = interfaceC1894290zHk;
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public final void onEviction(CacheEvent cacheEvent) {
        InterfaceC1894290zHk interfaceC1894290zHk = this.a;
        if (interfaceC1894290zHk != null) {
            interfaceC1894290zHk.LIZLLL(cacheEvent);
        }
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public final void onHit(CacheEvent cacheEvent) {
        InterfaceC1894290zHk interfaceC1894290zHk = this.a;
        if (interfaceC1894290zHk != null) {
            interfaceC1894290zHk.LIZJ(cacheEvent);
        }
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public final void onMiss(CacheEvent cacheEvent) {
        InterfaceC1894290zHk interfaceC1894290zHk = this.a;
        if (interfaceC1894290zHk != null) {
            interfaceC1894290zHk.LIZ(cacheEvent);
        }
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public final void onReadException(CacheEvent cacheEvent) {
        InterfaceC1894290zHk interfaceC1894290zHk = this.a;
        if (interfaceC1894290zHk != null) {
            interfaceC1894290zHk.LJ(cacheEvent);
        }
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public final void onWriteAttempt(CacheEvent cacheEvent) {
        InterfaceC1894290zHk interfaceC1894290zHk = this.a;
        if (interfaceC1894290zHk != null) {
            interfaceC1894290zHk.LIZIZ(cacheEvent);
        }
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public final void onWriteException(CacheEvent cacheEvent) {
        InterfaceC1894290zHk interfaceC1894290zHk = this.a;
        if (interfaceC1894290zHk != null) {
            interfaceC1894290zHk.LJI(cacheEvent);
        }
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public final void onWriteSuccess(CacheEvent cacheEvent) {
        InterfaceC1894290zHk interfaceC1894290zHk = this.a;
        if (interfaceC1894290zHk != null) {
            interfaceC1894290zHk.LJFF(cacheEvent);
        }
    }
}
