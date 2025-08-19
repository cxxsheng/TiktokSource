package X;

import androidx.core.util.Pools;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.1BeY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214191BeY<T> implements Pools.Pool<T> {
    public final InterfaceC2211271BZq<T> LIZ;
    public final InterfaceC2211281BZr<T> LIZIZ;
    public final Pools.Pool<T> LIZJ;

    @Override // androidx.core.util.Pools.Pool
    public final T acquire() {
        T tAcquire = this.LIZJ.acquire();
        if (tAcquire == null) {
            this.LIZ.getClass();
            try {
                tAcquire = (T) new C2214201BeZ(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.dis11.SafeKeyGenerator$1", "c", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        if (tAcquire instanceof InterfaceC2212991Bcc) {
            tAcquire.LIZ().getClass();
        }
        return (T) tAcquire;
    }

    @Override // androidx.core.util.Pools.Pool
    public final boolean release(T t2) {
        if (t2 instanceof InterfaceC2212991Bcc) {
            ((InterfaceC2212991Bcc) t2).LIZ().getClass();
        }
        this.LIZIZ.getClass();
        return this.LIZJ.release(t2);
    }

    public C2214191BeY(Pools.SynchronizedPool synchronizedPool, C2214221Beb c2214221Beb) {
        C2211291BZs c2211291BZs = C2211301BZt.LIZ;
        this.LIZJ = synchronizedPool;
        this.LIZ = c2214221Beb;
        this.LIZIZ = c2211291BZs;
    }
}
