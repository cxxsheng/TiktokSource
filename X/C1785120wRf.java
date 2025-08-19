package X;

import android.util.AndroidRuntimeException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0wRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1785120wRf implements InterfaceC1785170wRk {
    public int LIZ;
    public InterfaceC1785160wRj LIZJ;
    public final C1785130wRg LIZIZ = new C1785130wRg();
    public final ReentrantLock LIZLLL = new ReentrantLock();

    @Override // X.InterfaceC1785180wRl
    public final int addRef() {
        return this.LIZIZ.addRef();
    }

    @Override // X.InterfaceC1785170wRk
    public final void unlock() {
        this.LIZLLL.unlock();
    }

    @Override // X.InterfaceC1785170wRk
    public final int lock() {
        if (!this.LIZLLL.isHeldByCurrentThread()) {
            this.LIZLLL.lock();
            return this.LIZ;
        }
        throw new AndroidRuntimeException("Dead lock!!");
    }

    @Override // X.InterfaceC1785180wRl
    public final int decRef() {
        int iDecRef = this.LIZIZ.decRef();
        if (iDecRef == 1) {
            this.LIZJ.LIZ(this);
            return 0;
        }
        if (iDecRef >= 1) {
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reference idx ");
        sb.append(iDecRef - 1);
        sb.append(" app abort!!");
        throw new RuntimeException(new Exception(StringBuilderCache.release(sb)));
    }

    public C1785120wRf(int i, InterfaceC1785160wRj interfaceC1785160wRj) {
        this.LIZ = i;
        this.LIZJ = interfaceC1785160wRj == null ? new C1785140wRh(this) : interfaceC1785160wRj;
    }
}
