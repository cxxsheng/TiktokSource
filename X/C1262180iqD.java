package X;

import com.bytedance.monitor.collector.MonitorJni;
import com.bytedance.monitor.collector.PerfMonitorManager;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;

/* renamed from: X.0iqD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262180iqD {
    public static int LIZLLL = -1;
    public static int LJ = -1;
    public static int LJFF = -1;
    public C1262160iqB LIZ;
    public C1262160iqB LIZIZ;
    public volatile boolean LIZJ;

    public static long LJI() {
        if (!PerfMonitorManager.isSoLoaded()) {
            return -1L;
        }
        return MonitorJni.getMajorFaults();
    }

    public static long LJII() {
        if (!PerfMonitorManager.isSoLoaded()) {
            return -1L;
        }
        return MonitorJni.getMinorFaults();
    }

    public static long LIZIZ() {
        if (!LJIIIZ()) {
            C963010b3g.LIZ();
            return -1L;
        }
        long blockGCCount = MonitorJni.getBlockGCCount();
        if (blockGCCount > 0) {
            return blockGCCount;
        }
        C963010b3g.LIZ();
        return -1L;
    }

    public static long LIZJ() {
        if (!LJIIIZ()) {
            C963010b3g.LIZ();
            return -1L;
        }
        long blockGCTime = MonitorJni.getBlockGCTime();
        if (blockGCTime > 0) {
            return blockGCTime;
        }
        C963010b3g.LIZ();
        return -1L;
    }

    public static long LIZLLL() {
        if (!LJIIIZ()) {
            C963010b3g.LIZ();
            return -1L;
        }
        long bytesAllocatedEver = MonitorJni.getBytesAllocatedEver();
        if (bytesAllocatedEver > 0) {
            return bytesAllocatedEver;
        }
        C963010b3g.LIZ();
        return -1L;
    }

    public static long LJ() {
        if (!LJIIIZ()) {
            C963010b3g.LIZ();
            return -1L;
        }
        long gCCount = MonitorJni.getGCCount();
        if (gCCount > 0) {
            return gCCount;
        }
        C963010b3g.LIZ();
        return -1L;
    }

    public static long LJFF() {
        if (!LJIIIZ()) {
            C963010b3g.LIZ();
            return -1L;
        }
        long gCTime = MonitorJni.getGCTime();
        if (gCTime > 0) {
            return gCTime;
        }
        C963010b3g.LIZ();
        return -1L;
    }

    public static boolean LJIIIIZZ() {
        if (LJIIIZ() && -1 == LJ && PerfMonitorManager.isSoLoaded()) {
            LJ = MonitorJni.initJavaAllocMonitor() ? 1 : 0;
        }
        if (LJ == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ() {
        if (-1 == LIZLLL && PerfMonitorManager.isSoLoaded()) {
            LIZLLL = MonitorJni.initJavaMem() ? 1 : 0;
        }
        if (LIZLLL == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ() {
        C1262160iqB c1262160iqB = this.LIZIZ;
        if ((c1262160iqB != null || (c1262160iqB = this.LIZ) != null) && c1262160iqB.LIZ) {
            if (-1 == LJFF && LJIIIIZZ()) {
                LJFF = MonitorJni.setEnableAllocatedMonitor(true, c1262160iqB.LIZIZ, c1262160iqB.LIZJ, c1262160iqB.LIZLLL, c1262160iqB.LJ, MonitorJni.class.getClassLoader()) ? 1 : 0;
            }
            if (LJFF == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJIIL(ByteBuffer byteBuffer) {
        if (byteBuffer == null || !PerfMonitorManager.isSoLoaded()) {
            return;
        }
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer.position(0);
        if (byteBuffer.getInt() != 123457) {
            return;
        }
        MonitorJni.releaseByteBuffer(byteBuffer.getLong());
    }

    public static int LIZ(ByteBuffer byteBuffer, byte[] bArr) {
        int i = byteBuffer.getInt();
        if (i > bArr.length) {
            byteBuffer.position((byteBuffer.position() + i) - bArr.length);
            byteBuffer.get(bArr, 0, bArr.length);
            return bArr.length;
        }
        byteBuffer.get(bArr, 0, i);
        return i;
    }

    public static void LJIIJJI(ByteBuffer byteBuffer, InterfaceC1262170iqC interfaceC1262170iqC) {
        if (byteBuffer != null && interfaceC1262170iqC != null) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.position(0);
            if (byteBuffer.getInt() != 123457) {
                return;
            }
            byte[] bArr = new byte[4096];
            C1262190iqE c1262190iqE = new C1262190iqE();
            byteBuffer.getLong();
            String str = new String(bArr, 0, LIZ(byteBuffer, bArr), StandardCharsets.US_ASCII);
            int i = byteBuffer.getInt();
            int i2 = byteBuffer.getInt();
            int i3 = byteBuffer.getInt();
            int i4 = byteBuffer.getInt();
            long j = byteBuffer.getLong();
            long j2 = byteBuffer.getLong();
            long j3 = byteBuffer.getLong();
            long j4 = byteBuffer.getLong();
            int i5 = byteBuffer.getInt();
            interfaceC1262170iqC.LIZ(str, j3, j4, i5, new C1262160iqB(true, i, i2, i3, i4), j, j2);
            for (int i6 = 0; i6 < i5; i6++) {
                String str2 = new String(bArr, 0, LIZ(byteBuffer, bArr), StandardCharsets.US_ASCII);
                int i7 = byteBuffer.getInt();
                int i8 = byteBuffer.getInt();
                int i9 = byteBuffer.getInt();
                long j5 = byteBuffer.getLong();
                int i10 = byteBuffer.getInt();
                long j6 = byteBuffer.getLong();
                c1262190iqE.LIZ = byteBuffer;
                c1262190iqE.LIZIZ = byteBuffer.position();
                interfaceC1262170iqC.LIZIZ(str2, i8, i9, j5, i10, j6, c1262190iqE, i7);
            }
        }
    }
}
