package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import java.lang.ref.SoftReference;
import java.util.LinkedList;

/* renamed from: X.0zA4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889530zA4 {
    public final C1889520zA3 LIZ;
    public final C1889560zA7 LIZIZ;

    public void release(byte[] bArr) {
        release(bArr);
    }

    public CloseableReference<byte[]> get(int i) {
        return CloseableReference.of(get(i), this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0zA3] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0zA7] */
    public C1889530zA4(final InterfaceC1889020z9F interfaceC1889020z9F, final C1889730zAO c1889730zAO) {
        boolean z;
        if (c1889730zAO.maxNumThreads > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        final C1889660zAH c1889660zAH = C1889660zAH.getInstance();
        this.LIZIZ = new C1889690zAK(interfaceC1889020z9F, c1889730zAO, c1889660zAH) { // from class: X.0zA7
            @Override // com.facebook.imagepipeline.memory.BasePool
            public final C1890720zBz<byte[]> LJIILJJIL(final int i) {
                final int i2 = this.c.maxNumThreads;
                final int i3 = 0;
                return new C1890720zBz<V>(i, i2, i3) { // from class: X.0zC0
                    public final LinkedList<C1890780zC5<V>> LIZLLL = new LinkedList<>();

                    @Override // X.C1890720zBz
                    public V pop() {
                        V v;
                        C1890780zC5<V> c1890780zC5 = (C1890780zC5) ((LinkedList) this.LIZ).poll();
                        SoftReference<V> softReference = c1890780zC5.LIZ;
                        if (softReference == null) {
                            v = null;
                        } else {
                            v = (V) softReference.get();
                        }
                        SoftReference<V> softReference2 = c1890780zC5.LIZ;
                        if (softReference2 != null) {
                            softReference2.clear();
                            c1890780zC5.LIZ = null;
                        }
                        SoftReference<V> softReference3 = c1890780zC5.LIZIZ;
                        if (softReference3 != null) {
                            softReference3.clear();
                            c1890780zC5.LIZIZ = null;
                        }
                        SoftReference<V> softReference4 = c1890780zC5.LIZJ;
                        if (softReference4 != null) {
                            softReference4.clear();
                            c1890780zC5.LIZJ = null;
                        }
                        this.LIZLLL.add(c1890780zC5);
                        return v;
                    }

                    @Override // X.C1890720zBz
                    public final void LIZ(V v) {
                        C1890780zC5<V> c1890780zC5Poll = this.LIZLLL.poll();
                        if (c1890780zC5Poll == null) {
                            c1890780zC5Poll = new C1890780zC5<>();
                        }
                        c1890780zC5Poll.LIZ = new SoftReference<>(v);
                        c1890780zC5Poll.LIZIZ = new SoftReference<>(v);
                        c1890780zC5Poll.LIZJ = new SoftReference<>(v);
                        ((LinkedList) this.LIZ).add(c1890780zC5Poll);
                    }
                };
            }
        };
        this.LIZ = new ResourceReleaser<byte[]>() { // from class: X.0zA3
            @Override // com.facebook.common.references.ResourceReleaser
            public void release(byte[] bArr) {
                this.a.release(bArr);
            }
        };
    }
}
