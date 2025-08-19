package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0LWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548560LWp<T> implements InterfaceC343270DRa<T>, InterfaceC548550LWo<T> {
    public static final Object LIZJ = new Object();
    public volatile InterfaceC343270DRa<T> LIZ;
    public volatile Object LIZIZ = LIZJ;

    @Override // X.InterfaceC343270DRa
    public final T get() {
        T t2;
        boolean z;
        T t3 = (T) this.LIZIZ;
        Object obj = LIZJ;
        if (t3 == obj) {
            synchronized (this) {
                t2 = (T) this.LIZIZ;
                if (t2 == obj) {
                    t2 = this.LIZ.get();
                    Object obj2 = this.LIZIZ;
                    if (obj2 != obj) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && obj2 != t2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Scoped provider was invoked recursively returning different results: ");
                        sb.append(obj2);
                        sb.append(" & ");
                        sb.append(t2);
                        sb.append(". This is likely due to a circular dependency.");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                    this.LIZIZ = t2;
                    this.LIZ = null;
                }
            }
            return t2;
        }
        return t3;
    }

    public C548560LWp(InterfaceC343270DRa<T> interfaceC343270DRa) {
        this.LIZ = interfaceC343270DRa;
    }

    public static InterfaceC343270DRa LIZ(InterfaceC343630DSk interfaceC343630DSk) {
        interfaceC343630DSk.getClass();
        if (interfaceC343630DSk instanceof C548560LWp) {
            return interfaceC343630DSk;
        }
        return new C548560LWp(interfaceC343630DSk);
    }
}
