package X;

import androidx.exifinterface.media.ExifInterface;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.19vP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21736819vP {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final byte[] LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(");
        sb.append(ExifInterface.IFD_FORMAT_NAMES[this.LIZ]);
        sb.append(", data length:");
        sb.append(this.LIZLLL.length);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public static C21736819vP LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append((char) 0);
        byte[] bytes = StringBuilderCache.release(sb).getBytes(ExifInterface.ASCII);
        return new C21736819vP(2, bytes.length, bytes);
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
            if (objLJIIIZ instanceof C21736919vQ[]) {
                C21736919vQ[] c21736919vQArr = (C21736919vQ[]) objLJIIIZ;
                if (c21736919vQArr.length == 1) {
                    C21736919vQ c21736919vQ = c21736919vQArr[0];
                    return c21736919vQ.LIZ / c21736919vQ.LIZIZ;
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
        if (!(objLJIIIZ instanceof C21736919vQ[])) {
            return null;
        }
        C21736919vQ[] c21736919vQArr = (C21736919vQ[]) objLJIIIZ;
        while (i < c21736919vQArr.length) {
            sb.append(c21736919vQArr[i].LIZ);
            sb.append('/');
            sb.append(c21736919vQArr[i].LIZIZ);
            i++;
            if (i != c21736919vQArr.length) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        return sb.toString();
    }

    public final Object LJIIIZ(ByteOrder byteOrder) throws Throwable {
        C21736619vN c21736619vN;
        byte b;
        byte b2;
        byte[] bArr;
        C21736619vN c21736619vN2 = null;
        try {
            c21736619vN = new C21736619vN(this.LIZLLL);
            try {
                c21736619vN.b = byteOrder;
                boolean z = true;
                int length = 0;
                switch (this.LIZ) {
                    case 1:
                    case 6:
                        byte[] bArr2 = this.LIZLLL;
                        if (bArr2.length == 1 && (b = bArr2[0]) >= 0 && b <= 1) {
                            String str = new String(new char[]{(char) (b + 48)});
                            try {
                                c21736619vN.close();
                            } catch (IOException unused) {
                            }
                            return str;
                        }
                        String str2 = new String(bArr2, ExifInterface.ASCII);
                        try {
                            c21736619vN.close();
                        } catch (IOException unused2) {
                        }
                        return str2;
                    case 2:
                    case 7:
                        if (this.LIZIZ >= ExifInterface.EXIF_ASCII_PREFIX.length) {
                            int i = 0;
                            while (true) {
                                bArr = ExifInterface.EXIF_ASCII_PREFIX;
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
                            c21736619vN.close();
                        } catch (IOException unused3) {
                        }
                        return string;
                    case 3:
                        int[] iArr = new int[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            iArr[length] = c21736619vN.readUnsignedShort();
                            length++;
                        }
                        try {
                            c21736619vN.close();
                        } catch (IOException unused4) {
                        }
                        return iArr;
                    case 4:
                        long[] jArr = new long[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            jArr[length] = c21736619vN.readInt() & 4294967295L;
                            length++;
                        }
                        try {
                            c21736619vN.close();
                        } catch (IOException unused5) {
                        }
                        return jArr;
                    case 5:
                        C21736919vQ[] c21736919vQArr = new C21736919vQ[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            c21736919vQArr[length] = new C21736919vQ(c21736619vN.readInt() & 4294967295L, c21736619vN.readInt() & 4294967295L);
                            length++;
                        }
                        try {
                            c21736619vN.close();
                        } catch (IOException unused6) {
                        }
                        return c21736919vQArr;
                    case 8:
                        int[] iArr2 = new int[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            iArr2[length] = c21736619vN.readShort();
                            length++;
                        }
                        try {
                            c21736619vN.close();
                        } catch (IOException unused7) {
                        }
                        return iArr2;
                    case 9:
                        int[] iArr3 = new int[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            iArr3[length] = c21736619vN.readInt();
                            length++;
                        }
                        try {
                            c21736619vN.close();
                        } catch (IOException unused8) {
                        }
                        return iArr3;
                    case 10:
                        C21736919vQ[] c21736919vQArr2 = new C21736919vQ[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            c21736919vQArr2[length] = new C21736919vQ(c21736619vN.readInt(), c21736619vN.readInt());
                            length++;
                        }
                        try {
                            c21736619vN.close();
                        } catch (IOException unused9) {
                        }
                        return c21736919vQArr2;
                    case 11:
                        double[] dArr = new double[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            dArr[length] = c21736619vN.readFloat();
                            length++;
                        }
                        try {
                            c21736619vN.close();
                        } catch (IOException unused10) {
                        }
                        return dArr;
                    case 12:
                        double[] dArr2 = new double[this.LIZIZ];
                        while (length < this.LIZIZ) {
                            dArr2[length] = c21736619vN.readDouble();
                            length++;
                        }
                        try {
                            c21736619vN.close();
                        } catch (IOException unused11) {
                        }
                        return dArr2;
                    default:
                        try {
                            c21736619vN.close();
                        } catch (IOException unused12) {
                        }
                        return null;
                }
            } catch (IOException unused13) {
                if (c21736619vN != null) {
                    try {
                        c21736619vN.close();
                    } catch (IOException unused14) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                c21736619vN2 = c21736619vN;
                if (c21736619vN2 != null) {
                    try {
                        c21736619vN2.close();
                    } catch (IOException unused15) {
                    }
                }
                throw th;
            }
        } catch (IOException unused16) {
            c21736619vN = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static C21736819vP LIZIZ(long j, ByteOrder byteOrder) {
        return LIZJ(new long[]{j}, byteOrder);
    }

    public static C21736819vP LJ(int i, ByteOrder byteOrder) {
        return LJFF(new int[]{i}, byteOrder);
    }

    public static C21736819vP LIZJ(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new C21736819vP(4, jArr.length, byteBufferWrap.array());
    }

    public static C21736819vP LIZLLL(C21736919vQ[] c21736919vQArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[5] * c21736919vQArr.length]);
        byteBufferWrap.order(byteOrder);
        for (C21736919vQ c21736919vQ : c21736919vQArr) {
            byteBufferWrap.putInt((int) c21736919vQ.LIZ);
            byteBufferWrap.putInt((int) c21736919vQ.LIZIZ);
        }
        return new C21736819vP(5, c21736919vQArr.length, byteBufferWrap.array());
    }

    public static C21736819vP LJFF(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new C21736819vP(3, iArr.length, byteBufferWrap.array());
    }

    public C21736819vP(int i, int i2, byte[] bArr) {
        this(i, -1L, bArr, i2);
    }

    public C21736819vP(int i, long j, byte[] bArr, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = bArr;
    }
}
