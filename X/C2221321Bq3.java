package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.1Bq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221321Bq3 implements Iterable<byte[]>, KMappedMarker {
    public static final LinkedList<byte[]> e = new LinkedList<>();
    public final C1561060qcH a;
    public final AtomicBoolean b;
    public final LinkedList<byte[]> c;
    public final int d;

    public C2221321Bq3() {
        throw null;
    }

    @Override // java.lang.Iterable
    public final Iterator<byte[]> iterator() {
        if (!this.b.get()) {
            Iterator<byte[]> it = this.c.iterator();
            Intrinsics.checkExpressionValueIsNotNull(it, "container.iterator()");
            return it;
        }
        throw new RuntimeException("released");
    }

    public final void finalize() {
        if (this.b.compareAndSet(false, true)) {
            Iterator<byte[]> it = this.c.iterator();
            while (it.hasNext()) {
                C2221331Bq4.LIZIZ(it.next());
            }
        }
    }

    public final void release() {
        if (this.b.compareAndSet(false, true)) {
            Iterator<byte[]> it = this.c.iterator();
            while (it.hasNext()) {
                C2221331Bq4.LIZIZ(it.next());
            }
        }
    }

    public C2221321Bq3(int i) {
        int i2;
        byte[] bArrPoll;
        int iIntValue;
        this.d = i;
        this.a = new C1561060qcH();
        this.b = new AtomicBoolean(false);
        LinkedList<byte[]> linkedList = new LinkedList<>();
        int i3 = i / 4096;
        if (i % 4096 == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        int i4 = i3 + i2;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 == i4 - 1) {
                Integer numValueOf = Integer.valueOf(this.d % 4096);
                if (numValueOf.intValue() != 0) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 4096;
                }
                linkedList.add(C2221331Bq4.LIZ(iIntValue));
            } else {
                LinkedList<byte[]> linkedList2 = e;
                synchronized (linkedList2) {
                    bArrPoll = linkedList2.poll();
                    bArrPoll = bArrPoll == null ? new byte[4096] : bArrPoll;
                }
                linkedList.add(bArrPoll);
            }
        }
        this.c = linkedList;
    }

    public final byte LJI(int i) {
        if (!this.b.get()) {
            if (i < this.d) {
                int i2 = i / 4096;
                return this.c.get(i2)[i - (i2 * 4096)];
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("index ");
            sb.append(i);
            sb.append(" is larger than array size ");
            sb.append(this.d);
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }
        throw new RuntimeException("released");
    }

    public final void LJIIIIZZ(byte b, int i) {
        if (!this.b.get()) {
            if (i < this.d) {
                int i2 = i / 4096;
                this.c.get(i2)[i - (i2 * 4096)] = b;
                return;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("index ");
                sb.append(i);
                sb.append(" is larger than array size ");
                sb.append(this.d);
                throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
            }
        }
        throw new RuntimeException("released");
    }

    public static void LJ(C2221321Bq3 c2221321Bq3, C2221321Bq3 c2221321Bq32, int i) {
        if (!c2221321Bq3.b.get()) {
            if (i <= c2221321Bq3.d) {
                int size = c2221321Bq3.c.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size && i2 < i; i3++) {
                    int i4 = i2 % 4096;
                    int iMin = Math.min(c2221321Bq3.c.get(i3).length - i4, i - i2);
                    byte[] bArr = c2221321Bq3.c.get(i3);
                    Intrinsics.checkExpressionValueIsNotNull(bArr, "container[i]");
                    c2221321Bq32.LIZ(i4, i2, iMin, bArr);
                    i2 += iMin;
                }
                if (i2 != i) {
                    C1561060qcH c1561060qcH = c2221321Bq3.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("except copy ");
                    sb.append(i);
                    sb.append(" bytes but only copied ");
                    sb.append(i2);
                    C1561060qcH.LIZLLL(c1561060qcH, "SegmentalByteArray", StringBuilderCache.release(sb), 0, false, 28);
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("endIndex ");
            sb2.append(i);
            sb2.append(" larger than array size ");
            sb2.append(c2221321Bq3.d);
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb2));
        }
        throw new RuntimeException("released");
    }

    public final void LIZ(int i, int i2, int i3, byte[] bArr) {
        if (!this.b.get()) {
            if (i + i3 <= bArr.length) {
                if (i2 + i3 <= this.d) {
                    int size = this.c.size();
                    int i4 = 0;
                    for (int i5 = i2 / 4096; i5 < size && i4 < i3; i5++) {
                        int i6 = (i2 + i4) % 4096;
                        int iMin = Math.min(this.c.get(i5).length - i6, i3 - i4);
                        System.arraycopy(bArr, i + i4, this.c.get(i5), i6, iMin);
                        i4 += iMin;
                    }
                    if (i4 != i3) {
                        C1561060qcH c1561060qcH = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("except copy ");
                        sb.append(i3);
                        sb.append(" bytes but only copied ");
                        sb.append(i4);
                        C1561060qcH.LIZLLL(c1561060qcH, "SegmentalByteArray", StringBuilderCache.release(sb), 0, false, 28);
                        return;
                    }
                    return;
                }
                throw new IndexOutOfBoundsException("copy length larger than available size of dest!");
            }
            throw new IndexOutOfBoundsException("copy length larger than available size of src!");
        }
        throw new RuntimeException("released");
    }

    public final void LIZLLL(int i, int i2, int i3, byte[] bArr) {
        if (!this.b.get()) {
            if (i3 <= this.d) {
                int i4 = i3 - i2;
                int size = this.c.size();
                int i5 = 0;
                for (int i6 = i2 / 4096; i6 < size && i5 < i4; i6++) {
                    int i7 = (i2 + i5) % 4096;
                    int iMin = Math.min(this.c.get(i6).length - i7, i4 - i5);
                    System.arraycopy(this.c.get(i6), i7, bArr, i + i5, iMin);
                    i5 += iMin;
                }
                if (i5 != i4) {
                    C1561060qcH c1561060qcH = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("except copy ");
                    sb.append(i4);
                    sb.append(" bytes but only copied ");
                    sb.append(i5);
                    C1561060qcH.LIZLLL(c1561060qcH, "SegmentalByteArray", StringBuilderCache.release(sb), 0, false, 28);
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("endIndex ");
            sb2.append(i3);
            sb2.append(" larger than array size ");
            sb2.append(this.d);
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb2));
        }
        throw new RuntimeException("released");
    }
}
