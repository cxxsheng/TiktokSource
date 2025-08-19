package X;

import android.os.Message;
import android.os.SystemClock;
import android.util.LongSparseArray;
import com.bytedance.jarvis.common.JarvisClock;
import com.bytedance.jarvis.trace.stack.SamplingMonitor;
import com.bytedance.jarvis.trace.stack.StackTrace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;

/* renamed from: X.0inb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260560inb implements InterfaceC1252310iaI {
    public static final C1260560inb LJIIIZ = new C1260560inb();
    public static final Random LJIIJ = new Random();
    public boolean LIZ;
    public int LIZIZ;
    public int LIZJ;
    public double LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public InterfaceC1260670inm LJII;
    public InterfaceC1260640inj LJIIIIZZ;

    @Override // X.InterfaceC1252310iaI
    public final void onMessagePostStart(String str, Message message) {
    }

    @Override // X.InterfaceC1252310iaI
    public final void onMessageStart() {
        if (this.LIZ) {
            this.LJ = System.currentTimeMillis();
            this.LJFF = SystemClock.uptimeMillis();
            this.LJI = JarvisClock.getCurrentThreadCpuTimeMillis();
            this.LJII = SamplingMonitor.INSTANCE.mark();
        }
    }

    @Override // X.InterfaceC1252310iaI
    public final void onMessageEnd(Message message) {
        final InterfaceC1260640inj interfaceC1260640inj = this.LJIIIIZZ;
        if (this.LIZ && interfaceC1260640inj != null) {
            final long j = this.LJFF;
            final long j2 = this.LJ;
            final long j3 = this.LJI;
            if (SystemClock.uptimeMillis() - this.LJFF >= this.LIZIZ && LJIIJ.nextDouble() < this.LIZLLL) {
                final InterfaceC1260670inm interfaceC1260670inm = this.LJII;
                final InterfaceC1260670inm interfaceC1260670inmMark = SamplingMonitor.INSTANCE.mark();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final long currentThreadCpuTimeMillis = JarvisClock.getCurrentThreadCpuTimeMillis();
                C440490H8y.LIZ().post(new Runnable() { // from class: X.0ind
                    @Override // java.lang.Runnable
                    public final void run() {
                        final C1260560inb c1260560inb = this.a;
                        InterfaceC1260670inm interfaceC1260670inm2 = interfaceC1260670inm;
                        InterfaceC1260670inm interfaceC1260670inm3 = interfaceC1260670inmMark;
                        final long j4 = j2;
                        final long j5 = j;
                        final long j6 = j3;
                        final long j7 = jCurrentTimeMillis;
                        final long j8 = currentThreadCpuTimeMillis;
                        final InterfaceC1260640inj interfaceC1260640inj2 = interfaceC1260640inj;
                        c1260560inb.getClass();
                        SamplingMonitor.INSTANCE.collectForMainThread(interfaceC1260670inm2, interfaceC1260670inm3, new InterfaceC1239600iFn() { // from class: X.0ine
                            @Override // X.InterfaceC1239600iFn
                            public final void LIZ(AbstractC1239610iFo abstractC1239610iFo) {
                                final C1260560inb c1260560inb2 = c1260560inb;
                                final long j9 = j4;
                                final long j10 = j5;
                                final long j11 = j6;
                                final long j12 = j7;
                                final long j13 = j8;
                                final InterfaceC1260640inj interfaceC1260640inj3 = interfaceC1260640inj2;
                                final C1260630ini c1260630ini = (C1260630ini) abstractC1239610iFo;
                                c1260560inb2.getClass();
                                if (c1260630ini != null) {
                                    C440470H8w.LIZ.execute(new Runnable() { // from class: X.0ioC
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z;
                                            int size;
                                            C1260560inb c1260560inb3 = c1260560inb2;
                                            C1260630ini c1260630ini2 = c1260630ini;
                                            long j14 = j9;
                                            long j15 = j10;
                                            long j16 = j11;
                                            long j17 = j12;
                                            long j18 = j13;
                                            InterfaceC1260640inj interfaceC1260640inj4 = interfaceC1260640inj3;
                                            c1260560inb3.getClass();
                                            byte[] bArr = (byte[]) c1260630ini2.LIZ;
                                            int i = c1260560inb3.LIZJ;
                                            if (bArr != null) {
                                                HashSet hashSet = new HashSet();
                                                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                                byteBufferOrder.position(8);
                                                while (byteBufferOrder.hasRemaining()) {
                                                    int i2 = byteBufferOrder.getShort() & 65535;
                                                    byteBufferOrder.position(byteBufferOrder.position() + 2 + 4 + 64 + 12);
                                                    byteBufferOrder.getShort();
                                                    byteBufferOrder.getShort();
                                                    short s = byteBufferOrder.getShort();
                                                    byteBufferOrder.getShort();
                                                    if (i2 >= 32768) {
                                                        byteBufferOrder.position(byteBufferOrder.position() + (s * 8));
                                                    } else {
                                                        for (int i3 = 0; i3 < s; i3++) {
                                                            hashSet.add(Long.valueOf(byteBufferOrder.getLong()));
                                                        }
                                                    }
                                                }
                                                int size2 = hashSet.size();
                                                long[] jArr = new long[size2];
                                                Iterator it = hashSet.iterator();
                                                int i4 = 0;
                                                while (it.hasNext()) {
                                                    jArr[i4] = ((Long) it.next()).longValue();
                                                    i4++;
                                                }
                                                String[] strArrSymbolize = StackTrace.symbolize(jArr, new long[0]);
                                                if (strArrSymbolize != null && strArrSymbolize.length != 0 && strArrSymbolize.length == size2) {
                                                    LongSparseArray longSparseArray = new LongSparseArray();
                                                    for (int i5 = 0; i5 < size2; i5++) {
                                                        longSparseArray.put(jArr[i5], strArrSymbolize[i5]);
                                                    }
                                                    ArrayList arrayList = new ArrayList();
                                                    HashMap map = new HashMap();
                                                    ArrayList arrayList2 = new ArrayList();
                                                    byteBufferOrder.position(8);
                                                    long j19 = j15;
                                                    while (byteBufferOrder.hasRemaining()) {
                                                        int i6 = byteBufferOrder.getShort() & 65535;
                                                        byteBufferOrder.position(byteBufferOrder.position() + 2 + 4);
                                                        long j20 = byteBufferOrder.getLong();
                                                        long j21 = byteBufferOrder.getLong();
                                                        long j22 = byteBufferOrder.getLong();
                                                        long j23 = byteBufferOrder.getLong();
                                                        if (j21 != 0) {
                                                            j20 = j21;
                                                        }
                                                        long j24 = j20 / 1000000;
                                                        int i7 = (int) (j24 - j15);
                                                        if (j23 != 0) {
                                                            j22 = j23;
                                                        }
                                                        int i8 = (int) ((j22 / 1000000) - j16);
                                                        byteBufferOrder.position(byteBufferOrder.position() + 32 + 12);
                                                        if (j24 - j19 < i) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        byteBufferOrder.getShort();
                                                        byteBufferOrder.getShort();
                                                        short s2 = byteBufferOrder.getShort();
                                                        byteBufferOrder.getShort();
                                                        if (!z && i6 < 32768) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            for (int i9 = 0; i9 < s2; i9++) {
                                                                long j25 = byteBufferOrder.getLong();
                                                                String str = (String) longSparseArray.get(j25);
                                                                if (str != null && str.charAt(0) != '<') {
                                                                    if (map.containsKey(Long.valueOf(j25))) {
                                                                        size = ((Integer) map.get(Long.valueOf(j25))).intValue();
                                                                    } else {
                                                                        size = arrayList2.size();
                                                                        arrayList2.add(str);
                                                                        map.put(Long.valueOf(j25), Integer.valueOf(size));
                                                                    }
                                                                    arrayList3.add(Long.valueOf(size));
                                                                }
                                                            }
                                                            if (!arrayList3.isEmpty()) {
                                                                arrayList.add(new C1260920ioB(arrayList3, i7, i8));
                                                            }
                                                            j19 = j24;
                                                        } else {
                                                            byteBufferOrder.position(byteBufferOrder.position() + (s2 * 8));
                                                        }
                                                    }
                                                    interfaceC1260640inj4.LIZ(new C1260910ioA(arrayList, arrayList2, j14, j16, j17, j18), c1260560inb3.LIZJ);
                                                }
                                            }
                                        }
                                    });
                                }
                            }
                        });
                    }
                });
            }
        }
    }
}
