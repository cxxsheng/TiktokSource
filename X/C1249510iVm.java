package X;

import com.bytedance.timon.log.codec.archive.ApiCallCodecV1;
import com.bytedance.timon.log.model.TimonLog;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249510iVm {
    public static final /* synthetic */ int LIZ = 0;

    public static TimonLog LIZ(byte[] bArr, C1249250iVM c1249250iVM, byte b) {
        boolean z;
        String strLIZIZ;
        String strLIZIZ2;
        boolean z2;
        String strLIZIZ3;
        String strLIZIZ4;
        String strLIZIZ5;
        String strLIZIZ6;
        boolean z3;
        boolean z4 = true;
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    byte bLast = (byte) (ArraysKt___ArraysKt.last(bArr) & 15);
                    if (bLast != 1) {
                        if (bLast != 2) {
                            if (bLast != 4) {
                                if (bLast == 5) {
                                    ByteBuffer buffer = ByteBuffer.wrap(bArr);
                                    Intrinsics.checkExpressionValueIsNotNull(buffer, "buffer");
                                    long j = buffer.getLong();
                                    long j2 = buffer.getLong();
                                    long j3 = (j2 >>> 4) & 8796093022207L;
                                    long j4 = (j << 32) >>> 32;
                                    int i = (int) (j >>> 32);
                                    int iLIZ = c1249250iVM.LIZ(((int) ((j2 >>> 47) & 1023)) - 1);
                                    if (((j2 >>> 57) & 1) > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    return new TimonLog(TimonLog.LogType.ShieldFilter, j3, iLIZ, z3, null, (int) j4, i, 0, 1448);
                                }
                                return null;
                            }
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 8, 8);
                            Intrinsics.checkExpressionValueIsNotNull(byteBufferWrap, "ByteBuffer.wrap(src, 8, 8)");
                            return new TimonLog(TimonLog.LogType.Group, 0L, 0, false, null, (int) (byteBufferWrap.getLong() >>> 4), 0, 0, 1982);
                        }
                        ByteBuffer buffer2 = ByteBuffer.wrap(bArr);
                        Intrinsics.checkExpressionValueIsNotNull(buffer2, "buffer");
                        long j5 = buffer2.getLong();
                        long j6 = buffer2.getLong();
                        return new TimonLog(TimonLog.LogType.AppLaunch, (j6 >>> 4) & 8796093022207L, 0, false, null, (int) ((j5 << 17) | (j6 >>> 47)), 0, 0, 1980);
                    }
                    C1249520iVn c1249520iVn = C1249610iVw.LIZ;
                    TimonLog timonLog = new TimonLog(null, 0L, 0, false, null, 0, 0, 0, 2047);
                    ByteBuffer buffer3 = ByteBuffer.wrap(bArr);
                    Intrinsics.checkExpressionValueIsNotNull(buffer3, "buffer");
                    long j7 = buffer3.getLong();
                    long j8 = buffer3.getLong();
                    timonLog.LIZJ = TimonLog.LogType.ApiCall;
                    timonLog.LIZLLL = (j8 >>> 4) & 8796093022207L;
                    if (((j8 >>> 47) & 1) <= 0) {
                        z4 = false;
                    }
                    timonLog.LJI = z4;
                    long j9 = 1023;
                    if (((j8 >>> 48) & j9) > 0) {
                        timonLog.LJ = c1249250iVM.LIZ(((int) r1) - 1);
                    }
                    if ((((j8 >>> 58) | (j7 << 6)) & 2047) > 0 && (strLIZIZ6 = c1249250iVM.LIZIZ(((int) r3) - 1, "bpea_token")) != null) {
                        timonLog.LJFF = strLIZIZ6;
                    }
                    if (((j7 >>> 5) & j9) > 0) {
                        timonLog.LJII = C1249610iVw.LIZ.decode(c1249250iVM.LIZIZ(((int) r1) - 1, "api_params"));
                    }
                    long j10 = NitaOptAB.OPEN_ALL;
                    if (((j7 >>> 15) & j10) > 0 && (strLIZIZ5 = c1249250iVM.LIZIZ(((int) r3) - 1, "top_page")) != null) {
                        timonLog.LJIIJ = strLIZIZ5;
                    }
                    long j11 = (j7 >>> 22) & j10;
                    if ((j11 & 1) >= 0) {
                        timonLog.LJIIJJI = (int) j11;
                    }
                    long j12 = (j7 >>> 29) & 4294967295L;
                    if (j12 <= 0) {
                        return timonLog;
                    }
                    timonLog.LJIIL = (int) j12;
                    return timonLog;
                }
                return null;
            }
            byte bLast2 = (byte) (ArraysKt___ArraysKt.last(bArr) & 15);
            if (bLast2 != 1) {
                if (bLast2 != 2) {
                    if (bLast2 != 4) {
                        if (bLast2 == 5) {
                            return C1249530iVo.LIZ(bArr, c1249250iVM);
                        }
                        return null;
                    }
                    return C1249560iVr.LIZ(bArr);
                }
                return C1249550iVq.LIZ(bArr);
            }
            int i2 = C1249590iVu.LIZ;
            TimonLog timonLog2 = new TimonLog(null, 0L, 0, false, null, 0, 0, 0, 2047);
            ByteBuffer buffer4 = ByteBuffer.wrap(bArr);
            Intrinsics.checkExpressionValueIsNotNull(buffer4, "buffer");
            int i3 = buffer4.getInt();
            long j13 = buffer4.getLong();
            timonLog2.LIZJ = TimonLog.LogType.ApiCall;
            timonLog2.LIZLLL = (j13 >>> 4) & 8796093022207L;
            if (((j13 >>> 47) & 1) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            timonLog2.LJI = z2;
            if (((j13 >>> 48) & 1023) > 0) {
                timonLog2.LJ = c1249250iVM.LIZ(((int) r5) - 1);
            }
            if ((((j13 >>> 58) | (i3 << 6)) & 2047) > 0 && (strLIZIZ4 = c1249250iVM.LIZIZ(((int) r3) - 1, "bpea_token")) != null) {
                timonLog2.LJFF = strLIZIZ4;
            }
            int i4 = (i3 >>> 5) & 1023;
            if (i4 > 0) {
                timonLog2.LJII = C1249520iVn.LIZIZ.decode(c1249250iVM.LIZIZ(i4 - 1, "api_params"));
            }
            int i5 = (i3 >>> 15) & NitaOptAB.OPEN_ALL;
            if (i5 > 0 && (strLIZIZ3 = c1249250iVM.LIZIZ(i5 - 1, "top_page")) != null) {
                timonLog2.LJIIJ = strLIZIZ3;
            }
            int i6 = (i3 >>> 22) & NitaOptAB.OPEN_ALL;
            if ((i6 & 1) <= 0) {
                return timonLog2;
            }
            timonLog2.LJIIJJI = i6 >>> 1;
            return timonLog2;
        }
        byte bLast3 = (byte) (ArraysKt___ArraysKt.last(bArr) & 15);
        if (bLast3 != 1) {
            if (bLast3 != 2) {
                if (bLast3 != 4) {
                    if (bLast3 == 5) {
                        return C1249530iVo.LIZ(bArr, c1249250iVM);
                    }
                    return null;
                }
                return C1249560iVr.LIZ(bArr);
            }
            return C1249550iVq.LIZ(bArr);
        }
        Lazy lazy = ApiCallCodecV1.LIZ;
        TimonLog timonLog3 = new TimonLog(null, 0L, 0, false, null, 0, 0, 0, 2047);
        ByteBuffer buffer5 = ByteBuffer.wrap(bArr);
        Intrinsics.checkExpressionValueIsNotNull(buffer5, "buffer");
        int i7 = buffer5.getInt();
        long j14 = buffer5.getLong();
        timonLog3.LIZJ = TimonLog.LogType.ApiCall;
        timonLog3.LIZLLL = (j14 >>> 4) & 8796093022207L;
        if (((j14 >>> 47) & 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        timonLog3.LJI = z;
        if (((j14 >>> 48) & 1023) > 0) {
            timonLog3.LJ = c1249250iVM.LIZ(((int) r5) - 1);
        }
        if ((((j14 >>> 58) | (i7 << 6)) & 2047) > 0 && (strLIZIZ2 = c1249250iVM.LIZIZ(((int) r3) - 1, "bpea_token")) != null) {
            timonLog3.LJFF = strLIZIZ2;
        }
        int i8 = (i7 >>> 5) & 1023;
        if (i8 > 0) {
            timonLog3.LJII = ((C0IVE) ApiCallCodecV1.LIZ.getValue()).decode(c1249250iVM.LIZIZ(i8 - 1, "api_params"));
        }
        int i9 = (i7 >>> 15) & NitaOptAB.OPEN_ALL;
        if (i9 > 0 && (strLIZIZ = c1249250iVM.LIZIZ(i9 - 1, "top_page")) != null) {
            timonLog3.LJIIJ = strLIZIZ;
        }
        int i10 = (i7 >>> 22) & NitaOptAB.OPEN_ALL;
        if ((i10 & 1) <= 0) {
            return timonLog3;
        }
        timonLog3.LJIIJJI = i10 >>> 1;
        return timonLog3;
    }
}
