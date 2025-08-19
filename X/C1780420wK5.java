package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0wK5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780420wK5 {
    public static final boolean LIZ;
    public static final Charset LIZIZ;

    static {
        boolean z;
        if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        LIZIZ = Charset.forName("UTF8");
    }

    public static Object LIZ(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        byteBuffer.order(ByteOrder.nativeOrder());
        Object objLJ = LJ(byteBuffer);
        if (!byteBuffer.hasRemaining()) {
            return objLJ;
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0wK6, java.io.ByteArrayOutputStream] */
    public static ByteBuffer LIZIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        ?? r4 = new ByteArrayOutputStream() { // from class: X.0wK6
            public final byte[] LIZ() {
                return ((ByteArrayOutputStream) this).buf;
            }
        };
        LJIIIZ(r4, obj);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(r4.size());
        byteBufferAllocateDirect.put(r4.LIZ(), 0, r4.size());
        return byteBufferAllocateDirect;
    }

    public static final int LIZLLL(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            int i = byteBuffer.get() & 255;
            if (i < 254) {
                return i;
            }
            if (i == 254) {
                return byteBuffer.getChar();
            }
            return byteBuffer.getInt();
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public static Object LJ(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            int i = 0;
            switch (byteBuffer.get()) {
                case 0:
                    return null;
                case 1:
                    return Boolean.TRUE;
                case 2:
                    return Boolean.FALSE;
                case 3:
                    return Integer.valueOf(byteBuffer.getInt());
                case 4:
                    return Long.valueOf(byteBuffer.getLong());
                case 5:
                    byte[] bArr = new byte[LIZLLL(byteBuffer)];
                    byteBuffer.get(bArr);
                    return new BigInteger(new String(bArr, LIZIZ), 16);
                case 6:
                    LIZJ(byteBuffer, 8);
                    return Double.valueOf(byteBuffer.getDouble());
                case 7:
                    byte[] bArr2 = new byte[LIZLLL(byteBuffer)];
                    byteBuffer.get(bArr2);
                    return new String(bArr2, LIZIZ);
                case 8:
                    byte[] bArr3 = new byte[LIZLLL(byteBuffer)];
                    byteBuffer.get(bArr3);
                    return bArr3;
                case 9:
                    int iLIZLLL = LIZLLL(byteBuffer);
                    int[] iArr = new int[iLIZLLL];
                    LIZJ(byteBuffer, 4);
                    byteBuffer.asIntBuffer().get(iArr);
                    byteBuffer.position(byteBuffer.position() + (iLIZLLL * 4));
                    return iArr;
                case 10:
                    int iLIZLLL2 = LIZLLL(byteBuffer);
                    long[] jArr = new long[iLIZLLL2];
                    LIZJ(byteBuffer, 8);
                    byteBuffer.asLongBuffer().get(jArr);
                    byteBuffer.position(byteBuffer.position() + (iLIZLLL2 * 8));
                    return jArr;
                case 11:
                    int iLIZLLL3 = LIZLLL(byteBuffer);
                    double[] dArr = new double[iLIZLLL3];
                    LIZJ(byteBuffer, 8);
                    byteBuffer.asDoubleBuffer().get(dArr);
                    byteBuffer.position(byteBuffer.position() + (iLIZLLL3 * 8));
                    return dArr;
                case 12:
                    int iLIZLLL4 = LIZLLL(byteBuffer);
                    ArrayList arrayList = new ArrayList(iLIZLLL4);
                    while (i < iLIZLLL4) {
                        arrayList.add(LJ(byteBuffer));
                        i++;
                    }
                    return arrayList;
                case 13:
                    int iLIZLLL5 = LIZLLL(byteBuffer);
                    HashMap map = new HashMap();
                    while (i < iLIZLLL5) {
                        map.put(LJ(byteBuffer), LJ(byteBuffer));
                        i++;
                    }
                    return map;
                default:
                    throw new IllegalArgumentException("Message corrupted");
            }
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public static final void LIZJ(ByteBuffer byteBuffer, int i) {
        int iPosition = byteBuffer.position() % i;
        if (iPosition != 0) {
            byteBuffer.position((byteBuffer.position() + i) - iPosition);
        }
    }

    public static final void LJFF(C1780430wK6 c1780430wK6, int i) {
        int size = c1780430wK6.size() % i;
        if (size != 0) {
            for (int i2 = 0; i2 < i - size; i2++) {
                c1780430wK6.write(0);
            }
        }
    }

    public static final void LJI(C1780430wK6 c1780430wK6, int i) {
        if (LIZ) {
            c1780430wK6.write(i);
            c1780430wK6.write(i >>> 8);
            c1780430wK6.write(i >>> 16);
            c1780430wK6.write(i >>> 24);
            return;
        }
        c1780430wK6.write(i >>> 24);
        c1780430wK6.write(i >>> 16);
        c1780430wK6.write(i >>> 8);
        c1780430wK6.write(i);
    }

    public static final void LJIIIIZZ(C1780430wK6 c1780430wK6, int i) {
        if (i < 254) {
            c1780430wK6.write(i);
            return;
        }
        if (i <= 65535) {
            c1780430wK6.write(254);
            if (LIZ) {
                c1780430wK6.write(i);
                c1780430wK6.write(i >>> 8);
                return;
            } else {
                c1780430wK6.write(i >>> 8);
                c1780430wK6.write(i);
                return;
            }
        }
        c1780430wK6.write(255);
        LJI(c1780430wK6, i);
    }

    public static final void LJII(C1780430wK6 c1780430wK6, long j) {
        if (LIZ) {
            c1780430wK6.write((byte) j);
            c1780430wK6.write((byte) (j >>> 8));
            c1780430wK6.write((byte) (j >>> 16));
            c1780430wK6.write((byte) (j >>> 24));
            c1780430wK6.write((byte) (j >>> 32));
            c1780430wK6.write((byte) (j >>> 40));
            c1780430wK6.write((byte) (j >>> 48));
            c1780430wK6.write((byte) (j >>> 56));
            return;
        }
        c1780430wK6.write((byte) (j >>> 56));
        c1780430wK6.write((byte) (j >>> 48));
        c1780430wK6.write((byte) (j >>> 40));
        c1780430wK6.write((byte) (j >>> 32));
        c1780430wK6.write((byte) (j >>> 24));
        c1780430wK6.write((byte) (j >>> 16));
        c1780430wK6.write((byte) (j >>> 8));
        c1780430wK6.write((byte) j);
    }

    public static void LJIIIZ(C1780430wK6 c1780430wK6, Object obj) {
        int i;
        int i2 = 0;
        if (obj != null && !obj.equals(null)) {
            if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    i = 1;
                } else {
                    i = 2;
                }
                c1780430wK6.write(i);
                return;
            }
            if (obj instanceof Number) {
                if (!(obj instanceof Integer) && !(obj instanceof Short) && !(obj instanceof Byte)) {
                    if (obj instanceof Long) {
                        c1780430wK6.write(4);
                        LJII(c1780430wK6, ((Long) obj).longValue());
                        return;
                    }
                    if (!(obj instanceof Float) && !(obj instanceof Double)) {
                        if (obj instanceof BigInteger) {
                            c1780430wK6.write(5);
                            byte[] bytes = ((BigInteger) obj).toString(16).getBytes(LIZIZ);
                            LJIIIIZZ(c1780430wK6, bytes.length);
                            c1780430wK6.write(bytes, 0, bytes.length);
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unsupported Number type: ");
                        sb.append(obj.getClass());
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    c1780430wK6.write(6);
                    LJFF(c1780430wK6, 8);
                    LJII(c1780430wK6, Double.doubleToLongBits(((Number) obj).doubleValue()));
                    return;
                }
                c1780430wK6.write(3);
                LJI(c1780430wK6, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof String) {
                c1780430wK6.write(7);
                byte[] bytes2 = ((String) obj).getBytes(LIZIZ);
                LJIIIIZZ(c1780430wK6, bytes2.length);
                c1780430wK6.write(bytes2, 0, bytes2.length);
                return;
            }
            if (obj instanceof byte[]) {
                c1780430wK6.write(8);
                byte[] bArr = (byte[]) obj;
                LJIIIIZZ(c1780430wK6, bArr.length);
                c1780430wK6.write(bArr, 0, bArr.length);
                return;
            }
            if (obj instanceof int[]) {
                c1780430wK6.write(9);
                int[] iArr = (int[]) obj;
                LJIIIIZZ(c1780430wK6, iArr.length);
                LJFF(c1780430wK6, 4);
                int length = iArr.length;
                while (i2 < length) {
                    LJI(c1780430wK6, iArr[i2]);
                    i2++;
                }
                return;
            }
            if (obj instanceof long[]) {
                c1780430wK6.write(10);
                long[] jArr = (long[]) obj;
                LJIIIIZZ(c1780430wK6, jArr.length);
                LJFF(c1780430wK6, 8);
                int length2 = jArr.length;
                while (i2 < length2) {
                    LJII(c1780430wK6, jArr[i2]);
                    i2++;
                }
                return;
            }
            if (obj instanceof double[]) {
                c1780430wK6.write(11);
                double[] dArr = (double[]) obj;
                LJIIIIZZ(c1780430wK6, dArr.length);
                LJFF(c1780430wK6, 8);
                int length3 = dArr.length;
                while (i2 < length3) {
                    LJII(c1780430wK6, Double.doubleToLongBits(dArr[i2]));
                    i2++;
                }
                return;
            }
            if (obj instanceof List) {
                c1780430wK6.write(12);
                List list = (List) obj;
                LJIIIIZZ(c1780430wK6, list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    LJIIIZ(c1780430wK6, it.next());
                }
                return;
            }
            if (obj instanceof Map) {
                c1780430wK6.write(13);
                Map map = (Map) obj;
                LJIIIIZZ(c1780430wK6, map.size());
                for (Map.Entry entry : map.entrySet()) {
                    LJIIIZ(c1780430wK6, entry.getKey());
                    LJIIIZ(c1780430wK6, entry.getValue());
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unsupported value: ");
            sb2.append(obj);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        c1780430wK6.write(0);
    }
}
