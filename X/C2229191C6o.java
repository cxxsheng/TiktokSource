package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.tt.miniapphost.AppBrandLogger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1C6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229191C6o {
    public static final List<Integer> LJIIJJI = Arrays.asList(0, 1, 2, 8, 9, 10);
    public static final List<Integer> LJIIL = Arrays.asList(0, 1, 2);
    public final InterfaceC2229221C6r LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public byte[] LJIIIIZZ = new byte[0];
    public byte[] LJIIIZ = new byte[0];
    public final ByteArrayOutputStream LJIIJ = new ByteArrayOutputStream();

    public final void LIZ() throws IOException {
        int i;
        String strLIZIZ;
        byte[] bArr = this.LJIIIZ;
        byte[] bArr2 = this.LJIIIIZZ;
        if (bArr2.length != 0) {
            for (int i2 = 0; i2 < bArr.length; i2++) {
                bArr[i2] = (byte) (bArr[i2] ^ bArr2[i2 % 4]);
            }
        }
        int i3 = this.LJ;
        if (i3 == 0) {
            if (this.LJII != 0) {
                this.LJIIJ.write(bArr);
                if (this.LIZJ) {
                    byte[] byteArray = this.LJIIJ.toByteArray();
                    if (this.LJII == 1) {
                        this.LIZ.onMessage(LIZIZ(byteArray));
                    } else {
                        this.LIZ.onMessage(byteArray);
                    }
                    this.LJII = 0;
                    this.LJIIJ.reset();
                    return;
                }
                return;
            }
            throw new IOException("Mode was not set.");
        }
        if (i3 == 1) {
            if (this.LIZJ) {
                this.LIZ.onMessage(LIZIZ(bArr));
                return;
            } else {
                this.LJII = 1;
                this.LJIIJ.write(bArr);
                return;
            }
        }
        if (i3 == 2) {
            if (this.LIZJ) {
                this.LIZ.onMessage(bArr);
                return;
            } else {
                this.LJII = 2;
                this.LJIIJ.write(bArr);
                return;
            }
        }
        if (i3 == 8) {
            if (bArr.length >= 2) {
                i = (bArr[0] * 256) + bArr[1];
            } else {
                i = 0;
            }
            if (bArr.length > 2) {
                strLIZIZ = LIZIZ(Arrays.copyOfRange(bArr, 2, bArr.length));
            } else {
                strLIZIZ = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Got close op! ");
            sb.append(i);
            sb.append(" ");
            sb.append(strLIZIZ);
            AppBrandLogger.d("WebsocketFrameParser", StringBuilderCache.release(sb));
            this.LIZ.LIZ(i, strLIZIZ);
            return;
        }
        if (i3 == 9) {
            if (bArr.length <= 125) {
                AppBrandLogger.d("WebsocketFrameParser", "Sending pong!!");
                this.LIZ.LIZIZ(LIZJ(10, bArr));
                return;
            }
            throw new IOException("Ping payload too large");
        }
        if (i3 != 10) {
            return;
        }
        String strLIZIZ2 = LIZIZ(bArr);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Got pong! ");
        sb2.append(strLIZIZ2);
        AppBrandLogger.d("WebsocketFrameParser", StringBuilderCache.release(sb2));
    }

    public C2229191C6o(C2229211C6q c2229211C6q) {
        this.LIZ = c2229211C6q;
    }

    public static String LIZIZ(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.ser4.web28", "enc", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public final void LIZLLL(byte[] bArr) throws IOException {
        int i;
        int length = bArr.length;
        if (bArr.length >= length) {
            long j = 0;
            for (int i2 = 0; i2 < length; i2++) {
                j += (bArr[i2] & 255) << (((length - 1) - i2) * 8);
            }
            if (j >= 0 && j <= 2147483647L) {
                this.LJI = (int) j;
                if (this.LIZLLL) {
                    i = 3;
                } else {
                    i = 4;
                }
                this.LIZIZ = i;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bad integer: ");
            sb.append(j);
            throw new IOException(StringBuilderCache.release(sb));
        }
        throw new IllegalArgumentException("length must be less than or equal to b.length");
    }

    public final void LJ(byte b) throws IOException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if ((b & 64) == 64) {
            z = true;
        } else {
            z = false;
        }
        if ((b & 32) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((b & 16) == 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z && !z2 && !z3) {
            if ((b & 128) == 128) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.LIZJ = z4;
            int i = b & 15;
            this.LJ = i;
            this.LJIIIIZZ = new byte[0];
            this.LJIIIZ = new byte[0];
            if (LJIIJJI.contains(Integer.valueOf(i))) {
                if (!LJIIL.contains(Integer.valueOf(this.LJ)) && !this.LIZJ) {
                    throw new IOException("Expected non-final packet");
                }
                this.LIZIZ = 1;
                return;
            }
            throw new IOException("Bad opcode");
        }
        throw new IOException("RSV not zero");
    }

    public static byte[] LIZJ(int i, Object obj) throws UnsupportedEncodingException {
        byte[] bytes;
        int i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Creating frame for: ");
        sb.append(obj);
        sb.append(" op: ");
        sb.append(i);
        sb.append(" err: ");
        sb.append(-1);
        AppBrandLogger.d("WebsocketFrameParser", StringBuilderCache.release(sb));
        if (obj instanceof String) {
            try {
                bytes = ((String) obj).getBytes("UTF-8");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.ser4.web28", "dec", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        } else {
            bytes = (byte[]) obj;
        }
        int length = bytes.length;
        if (length <= 125) {
            i2 = 2;
        } else if (length <= 65535) {
            i2 = 4;
        } else {
            i2 = 10;
        }
        byte[] bArr = new byte[length + i2];
        bArr[0] = (byte) (((byte) i) | Byte.MIN_VALUE);
        if (length <= 125) {
            bArr[1] = (byte) length;
        } else if (length <= 65535) {
            bArr[1] = (byte) 126;
            bArr[2] = (byte) Math.floor(length / 256);
            bArr[3] = (byte) (length & 255);
        } else {
            bArr[1] = (byte) NitaOptAB.OPEN_ALL;
            double d = length;
            bArr[2] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 56.0d))) & 255);
            bArr[3] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 48.0d))) & 255);
            bArr[4] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 40.0d))) & 255);
            bArr[5] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 32.0d))) & 255);
            bArr[6] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 24.0d))) & 255);
            bArr[7] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 16.0d))) & 255);
            bArr[8] = (byte) (((int) Math.floor(d / Math.pow(2.0d, 8.0d))) & 255);
            bArr[9] = (byte) (length & 255);
        }
        System.arraycopy(bytes, 0, bArr, i2, bytes.length);
        return bArr;
    }
}
