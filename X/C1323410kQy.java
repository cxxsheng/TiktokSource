package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: X.0kQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323410kQy implements InterfaceC1653220t0v {
    public WeakReference<C13ZT> a = new WeakReference<>(null);
    public final Set<LifecycleOwner> b = Collections.newSetFromMap(new WeakHashMap());

    @Override // X.InterfaceC1653220t0v
    public final void pause() {
        C13ZT c13zt;
        WeakReference<C13ZT> weakReference = this.a;
        if (weakReference != null && (c13zt = weakReference.get()) != null) {
            c13zt.pause();
        }
    }

    @Override // X.InterfaceC1653220t0v
    public final void release() {
        C13ZT c13zt;
        WeakReference<C13ZT> weakReference = this.a;
        if (weakReference != null && (c13zt = weakReference.get()) != null) {
            c13zt.release();
        }
    }

    @Override // X.InterfaceC1653220t0v
    public final void resume() {
        C13ZT c13zt;
        WeakReference<C13ZT> weakReference = this.a;
        if (weakReference != null && (c13zt = weakReference.get()) != null) {
            c13zt.resume();
        }
    }

    @Override // X.InterfaceC1653220t0v
    public final void stopSamplePlayProgress() {
        C13ZT c13zt;
        WeakReference<C13ZT> weakReference = this.a;
        if (weakReference != null && (c13zt = weakReference.get()) != null) {
            c13zt.stopSamplePlayProgress();
        }
    }

    public final boolean LIZ() {
        C13ZT c13zt;
        WeakReference<C13ZT> weakReference = this.a;
        if (weakReference != null && (c13zt = weakReference.get()) != null) {
            return c13zt.LIZIZ();
        }
        return false;
    }

    @Override // X.InterfaceC1653220t0v
    public final IPlayer.VideoMediaMeta LJFF() {
        C13ZT c13zt;
        WeakReference<C13ZT> weakReference = this.a;
        if (weakReference != null && (c13zt = weakReference.get()) != null) {
            return c13zt.LJFF();
        }
        return null;
    }

    @Override // X.InterfaceC1653220t0v
    public final long getCurrentPosition() {
        C13ZT c13zt;
        WeakReference<C13ZT> weakReference = this.a;
        if (weakReference != null && (c13zt = weakReference.get()) != null) {
            return c13zt.getCurrentPosition();
        }
        return 0L;
    }

    public final void LIZIZ(C13ZT c13zt) {
        C13ZT c13zt2 = this.a.get();
        if (c13zt2 != null) {
            for (LifecycleOwner lifecycleOwner : this.b) {
                if (lifecycleOwner != null) {
                    lifecycleOwner.getLifecycle().removeObserver(c13zt2);
                }
            }
        }
        this.a = new WeakReference<>(c13zt);
    }
}
