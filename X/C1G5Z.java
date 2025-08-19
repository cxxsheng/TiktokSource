package X;

import com.bytedance.ecg_engine.sdk.trace.RandomIdGenerator;
import com.bytedance.ecg_engine.sdk.trace.SdkSpan;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1G5Z, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G5Z {
    public final C1G6J LIZIZ;
    public final C1G6C LIZJ;
    public final boolean LIZLLL;
    public final C1G5N LJ;
    public final InterfaceC2212781BcH<C1G63> LJFF;
    public final InterfaceC2330831G5m LJI;
    public final InterfaceC2330851G5o LJII;
    public final Object LIZ = new Object();
    public volatile C1239110iF0 LJIIIIZZ = null;

    public C1G5Z(C1G6E c1g6e, C1G6C c1g6c, C1G5N c1g5n, C1G64 c1g64, C2330811G5k c2330811G5k, List list) {
        InterfaceC2330851G5o interfaceC2330851G5o;
        this.LIZIZ = c1g6e;
        this.LIZJ = c1g6c;
        this.LIZLLL = c1g6c instanceof RandomIdGenerator;
        this.LJ = c1g5n;
        this.LJFF = c1g64;
        this.LJI = c2330811G5k;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        if (arrayList.isEmpty()) {
            interfaceC2330851G5o = new InterfaceC2330851G5o() { // from class: X.1G5d
                @Override // X.InterfaceC2330851G5o
                public final boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC2330851G5o
                public final boolean LJIIIZ() {
                    return false;
                }

                @Override // X.InterfaceC2330851G5o
                public final void LJIIJJI(C1G62 c1g62, SdkSpan sdkSpan) {
                }

                @Override // X.InterfaceC2330851G5o
                public final void LJJIJIL(C1G6K c1g6k) {
                }

                public final String toString() {
                    return "NoopSpanProcessor{}";
                }

                @Override // X.InterfaceC2330851G5o
                public final C1239110iF0 shutdown() {
                    return C1239110iF0.LJ;
                }

                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    shutdown().LIZJ(TimeUnit.SECONDS);
                }
            };
        } else if (arrayList.size() == 1) {
            interfaceC2330851G5o = (InterfaceC2330851G5o) arrayList.get(0);
        } else {
            final ArrayList arrayList2 = new ArrayList(arrayList);
            interfaceC2330851G5o = new InterfaceC2330951G5y(arrayList2) { // from class: X.1G5e
                public final List<InterfaceC2330851G5o> a;
                public final List<InterfaceC2330951G5y> b;
                public final List<InterfaceC2330851G5o> c;
                public final List<InterfaceC2330851G5o> d;
                public final AtomicBoolean e = new AtomicBoolean(false);

                @Override // X.InterfaceC2330851G5o
                public final boolean LJIIIIZZ() {
                    return !this.c.isEmpty();
                }

                @Override // X.InterfaceC2330851G5o
                public final boolean LJIIIZ() {
                    return !this.a.isEmpty();
                }

                @Override // X.InterfaceC2330951G5y
                public final boolean LJJIIZ() {
                    return !this.b.isEmpty();
                }

                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    shutdown().LIZJ(TimeUnit.SECONDS);
                }

                @Override // X.InterfaceC2330851G5o
                public final C1239110iF0 shutdown() {
                    if (this.e.getAndSet(true)) {
                        return C1239110iF0.LJ;
                    }
                    ArrayList arrayList3 = new ArrayList(this.d.size());
                    Iterator<InterfaceC2330851G5o> it2 = this.d.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(it2.next().shutdown());
                    }
                    return C1239110iF0.LIZLLL(arrayList3);
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MultiSpanProcessor{spanProcessorsStart=");
                    sb.append(this.a);
                    sb.append(", spanProcessorsEnding=");
                    sb.append(this.b);
                    sb.append(", spanProcessorsEnd=");
                    sb.append(this.c);
                    sb.append(", spanProcessorsAll=");
                    sb.append(this.d);
                    sb.append('}');
                    return StringBuilderCache.release(sb);
                }

                @Override // X.InterfaceC2330951G5y
                public final void LJIIZILJ(C1G6D c1g6d) {
                    Iterator it2 = ((ArrayList) this.b).iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC2330951G5y) it2.next()).LJIIZILJ(c1g6d);
                    }
                }

                @Override // X.InterfaceC2330851G5o
                public final void LJJIJIL(C1G6K c1g6k) {
                    Iterator it2 = ((ArrayList) this.c).iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC2330851G5o) it2.next()).LJJIJIL(c1g6k);
                    }
                }

                {
                    this.d = arrayList2;
                    ArrayList arrayList3 = (ArrayList) arrayList2;
                    this.a = new ArrayList(arrayList3.size());
                    this.c = new ArrayList(arrayList3.size());
                    this.b = new ArrayList(arrayList3.size());
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        InterfaceC2330851G5o interfaceC2330851G5o2 = (InterfaceC2330851G5o) it2.next();
                        if (interfaceC2330851G5o2.LJIIIZ()) {
                            ((ArrayList) this.a).add(interfaceC2330851G5o2);
                        }
                        if (interfaceC2330851G5o2 instanceof InterfaceC2330951G5y) {
                            InterfaceC2330951G5y interfaceC2330951G5y = (InterfaceC2330951G5y) interfaceC2330851G5o2;
                            if (interfaceC2330951G5y.LJJIIZ()) {
                                ((ArrayList) this.b).add(interfaceC2330951G5y);
                            }
                        }
                        if (interfaceC2330851G5o2.LJIIIIZZ()) {
                            ((ArrayList) this.c).add(interfaceC2330851G5o2);
                        }
                    }
                }

                @Override // X.InterfaceC2330851G5o
                public final void LJIIJJI(C1G62 c1g62, SdkSpan sdkSpan) {
                    Iterator it2 = ((ArrayList) this.a).iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC2330851G5o) it2.next()).LJIIJJI(c1g62, sdkSpan);
                    }
                }
            };
        }
        this.LJII = interfaceC2330851G5o;
    }
}
