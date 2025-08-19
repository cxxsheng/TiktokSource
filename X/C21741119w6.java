package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.19w6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21741119w6 {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final byte[] LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(");
        sb.append(CompatibleExifInterface.LJJJJI[this.LIZ]);
        sb.append(", data length:");
        sb.append(this.LIZLLL.length);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public static C21741119w6 LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append((char) 0);
        byte[] bytes = StringBuilderCache.release(sb).getBytes(CompatibleExifInterface.LJJJLL);
        return new C21741119w6(2, bytes.length, bytes);
    }

    public final double LJI(ByteOrder byteOrder) throws Throwable {
        Object objLJIIIZ = LJIIIZ(byteOrder);
        if (objLJIIIZ != null) {
            if (objLJIIIZ instanceof String) {
                return Double.parseDouble((String) objLJIIIZ);
            }
            if (objLJIIIZ instanceof long[]) {
                if (((long[]) objLJIIIZ).length == 1) {
                    return r4[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objLJIIIZ instanceof int[]) {
                if (((int[]) objLJIIIZ).length == 1) {
                    return r4[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objLJIIIZ instanceof double[]) {
                double[] dArr = (double[]) objLJIIIZ;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objLJIIIZ instanceof C21741719wC[]) {
                C21741719wC[] c21741719wCArr = (C21741719wC[]) objLJIIIZ;
                if (c21741719wCArr.length == 1) {
                    C21741719wC c21741719wC = c21741719wCArr[0];
                    return c21741719wC.LIZ / c21741719wC.LIZIZ;
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a double value");
        }
        throw new NumberFormatException("NULL can't be converted to a double value");
    }

    public final int LJII(ByteOrder byteOrder) throws Throwable {
        Object objLJIIIZ = LJIIIZ(byteOrder);
        if (objLJIIIZ != null) {
            if (objLJIIIZ instanceof String) {
                return Integer.parseInt((String) objLJIIIZ);
            }
            if (objLJIIIZ instanceof long[]) {
                long[] jArr = (long[]) objLJIIIZ;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objLJIIIZ instanceof int[]) {
                int[] iArr = (int[]) objLJIIIZ;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a integer value");
        }
        throw new NumberFormatException("NULL can't be converted to a integer value");
    }

    public final String LJIIIIZZ(ByteOrder byteOrder) throws Throwable {
        Object objLJIIIZ = LJIIIZ(byteOrder);
        if (objLJIIIZ == null) {
            return null;
        }
        if (objLJIIIZ instanceof String) {
            return (String) objLJIIIZ;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objLJIIIZ instanceof long[]) {
            long[] jArr = (long[]) objLJIIIZ;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.toString();
        }
        if (objLJIIIZ instanceof int[]) {
            int[] iArr = (int[]) objLJIIIZ;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.toString();
        }
        if (objLJIIIZ instanceof double[]) {
            double[] dArr = (double[]) objLJIIIZ;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.toString();
        }
        if (!(objLJIIIZ instanceof C21741719wC[])) {
            return null;
        }
        C21741719wC[] c21741719wCArr = (C21741719wC[]) objLJIIIZ;
        while (i < c21741719wCArr.length) {
            sb.append(c21741719wCArr[i].LIZ);
            sb.append('/');
            sb.append(c21741719wCArr[i].LIZIZ);
            i++;
            if (i != c21741719wCArr.length) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        return sb.toString();
    }

    public final Object LJIIIZ(ByteOrder byteOrder) throws Throwable {
        C21741219w7 c21741219w7;
        byte b;
        byte b2;
        byte[] bArr;
        C21741219w7 c21741219w72 = null;
        try {
            c21741219w7 = new C21741219w7(this.LIZLLL);
            try {
                c21741219w7.c = byteOrder;
                boolean z = true;
                int length = 0;
                switch (this.LIZ) {
                    case 1:
                    case 6:
                        byte[] bArr2 = this.LIZLLL;
                        if (bArr2.length == 1 && (b = bArr2[0]) >= 0 && b <= 1) {
                            String str = new String(new char[]{(char) (b + 48)});
                            try {
                                c21741219w7.close();
                            } catch (IOException unused) {
                            }
                            return str;
                        }
                        String str2 = new String(bArr2, CompatibleExifInterface.LJJJLL);
                        try {
                            c21741219w7.close();
                        } catch (IOException unused2) {
                        }
                        return str2;
                    case 2:
                    case 7:
                        if (this.LIZIZ >= CompatibleExifInterface.LJJJJJ.length) {
                            int i = 0;
                            while (true) {
                                bArr = CompatibleExifInterface.LJJJJJ;
                                if (i < bArr.length) {
                                    if (this.LIZLLL[i] == bArr[i]) {
                                        i++;
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            if (z) {
                                length = bArr.length;
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        while (length < this.LIZIZ && (b2 = this.LIZLLL[length]) != 0) {
                            if (b2 >= 32) {
                                sb.append((char) b2);
                            } else {
                                sb.append('?');
                            }
                            length++;
                        }
                        String string = sb.toString();
                        try {
                            c21741219w7.close();
                        } catch (IOException unused3) {
                        }
                        return string;
                    case 3:
                        int[] iArr = new int[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            iArr[length] = c21741219w7.readUnsignedShort();
                            length++;
                        }
                        try {
                            c21741219w7.close();
                        } catch (IOException unused4) {
                        }
                        return iArr;
                    case 4:
                        long[] jArr = new long[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            jArr[length] = c21741219w7.readInt() & 4294967295L;
                            length++;
                        }
                        try {
                            c21741219w7.close();
                        } catch (IOException unused5) {
                        }
                        return jArr;
                    case 5:
                        C21741719wC[] c21741719wCArr = new C21741719wC[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            c21741719wCArr[length] = new C21741719wC(c21741219w7.readInt() & 4294967295L, c21741219w7.readInt() & 4294967295L);
                            length++;
                        }
                        try {
                            c21741219w7.close();
                        } catch (IOException unused6) {
                        }
                        return c21741719wCArr;
                    case 8:
                        int[] iArr2 = new int[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            iArr2[length] = c21741219w7.readShort();
                            length++;
                        }
                        try {
                            c21741219w7.close();
                        } catch (IOException unused7) {
                        }
                        return iArr2;
                    case 9:
                        int[] iArr3 = new int[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            iArr3[length] = c21741219w7.readInt();
                            length++;
                        }
                        try {
                            c21741219w7.close();
                        } catch (IOException unused8) {
                        }
                        return iArr3;
                    case 10:
                        C21741719wC[] c21741719wCArr2 = new C21741719wC[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            c21741719wCArr2[length] = new C21741719wC(c21741219w7.readInt(), c21741219w7.readInt());
                            length++;
                        }
                        try {
                            c21741219w7.close();
                        } catch (IOException unused9) {
                        }
                        return c21741719wCArr2;
                    case 11:
                        double[] dArr = new double[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            dArr[length] = c21741219w7.readFloat();
                            length++;
                        }
                        try {
                            c21741219w7.close();
                        } catch (IOException unused10) {
                        }
                        return dArr;
                    case 12:
                        double[] dArr2 = new double[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            dArr2[length] = c21741219w7.readDouble();
                            length++;
                        }
                        try {
                            c21741219w7.close();
                        } catch (IOException unused11) {
                        }
                        return dArr2;
                    default:
                        try {
                            c21741219w7.close();
                        } catch (IOException unused12) {
                        }
                        return null;
                }
            } catch (IOException unused13) {
                if (c21741219w7 != null) {
                    try {
                        c21741219w7.close();
                    } catch (IOException unused14) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                c21741219w72 = c21741219w7;
                if (c21741219w72 != null) {
                    try {
                        c21741219w72.close();
                    } catch (IOException unused15) {
                    }
                }
                throw th;
            }
        } catch (IOException unused16) {
            c21741219w7 = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static C21741119w6 LIZIZ(long j, ByteOrder byteOrder) {
        return LIZJ(new long[]{j}, byteOrder);
    }

    public static C21741119w6 LJ(int i, ByteOrder byteOrder) {
        return LJFF(new int[]{i}, byteOrder);
    }

    public static C21741119w6 LIZJ(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[CompatibleExifInterface.LJJJJIZL[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new C21741119w6(4, jArr.length, byteBufferWrap.array());
    }

    public static C21741119w6 LIZLLL(C21741719wC[] c21741719wCArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[CompatibleExifInterface.LJJJJIZL[5] * c21741719wCArr.length]);
        byteBufferWrap.order(byteOrder);
        for (C21741719wC c21741719wC : c21741719wCArr) {
            byteBufferWrap.putInt((int) c21741719wC.LIZ);
            byteBufferWrap.putInt((int) c21741719wC.LIZIZ);
        }
        return new C21741119w6(5, c21741719wCArr.length, byteBufferWrap.array());
    }

    public static C21741119w6 LJFF(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[CompatibleExifInterface.LJJJJIZL[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new C21741119w6(3, iArr.length, byteBufferWrap.array());
    }

    public C21741119w6(int i, int i2, byte[] bArr) {
        this(i, -1L, bArr, i2);
    }

    public C21741119w6(int i, long j, byte[] bArr, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = bArr;
    }
}
