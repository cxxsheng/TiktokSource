package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.logging.Logger;

/* renamed from: X.19sQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21718319sQ {
    public static final Logger LJFF = Logger.getLogger(C21718319sQ.class.getName());
    public final byte[] LIZ;
    public final InterfaceC21719519sc LIZIZ;
    public final C21718819sV LIZJ;
    public final C21718919sW LIZLLL;
    public C21719419sb LJ;

    public final void LIZLLL() {
        LIZ(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE);
        this.LIZJ.readUnsignedByte();
        this.LIZJ.skipBytes(3);
        this.LIZJ.skipBytes(this.LIZJ.readInt() * 4);
    }

    public final C21719419sb LIZIZ() {
        C21719419sb c21719419sb;
        C21718819sV c21718819sV = this.LIZJ;
        C21718919sW c21718919sW = this.LIZLLL;
        int count = c21718919sW.getCount();
        try {
            c21719419sb = new C21719419sb(c21718819sV.readShort(), c21718819sV.readShort(), c21718819sV.readInt(), count);
        } catch (EOFException unused) {
            c21719419sb = new C21719419sb((short) -1, 0, 0, c21718919sW.getCount());
        }
        this.LJ = c21719419sb;
        return c21719419sb;
    }

    public final void LJFF() throws IOException {
        short s = this.LIZJ.readShort();
        if (s == 8) {
            byte b = this.LIZJ.readByte();
            if (b == 0) {
                byte b2 = this.LIZJ.readByte();
                int iLIZ = C21718419sR.LIZ(this.LIZJ);
                int i = this.LIZJ.readInt();
                if (b2 == 1) {
                    C21718419sR.LIZJ(this.LIZ, i, iLIZ, this.LIZIZ);
                    return;
                } else {
                    if (b2 != 2) {
                        return;
                    }
                    C21718419sR.LIZJ(this.LIZ, i, iLIZ, this.LIZIZ);
                    return;
                }
            }
            throw new IOException(String.format("Expected: 0x%08x, got: 0x%08x", (byte) 0, Byte.valueOf(b)));
        }
        throw new IOException(String.format("Expected: 0x%08x, got: 0x%08x", (short) 8, Short.valueOf(s)));
    }

    public final void LJ() throws IOException {
        LIZLLL();
        short s = LIZIZ().LIZ;
        while (s == 514) {
            LIZLLL();
            s = LIZIZ().LIZ;
        }
        while (s == 513) {
            LIZ(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
            this.LIZJ.readUnsignedByte();
            this.LIZJ.readByte();
            this.LIZJ.skipBytes(2);
            int i = this.LIZJ.readInt();
            int i2 = this.LIZJ.readInt();
            int i3 = this.LIZJ.readInt();
            int i4 = 28;
            if (i3 >= 28) {
                this.LIZJ.readShort();
                this.LIZJ.readShort();
                this.LIZJ.readByte();
                this.LIZJ.readByte();
                this.LIZJ.readByte();
                this.LIZJ.readByte();
                this.LIZJ.readByte();
                this.LIZJ.readByte();
                this.LIZJ.readUnsignedShort();
                this.LIZJ.readByte();
                this.LIZJ.readByte();
                this.LIZJ.readByte();
                this.LIZJ.skipBytes(1);
                this.LIZJ.readShort();
                this.LIZJ.readShort();
                this.LIZJ.readShort();
                this.LIZJ.skipBytes(2);
                if (i3 >= 32) {
                    this.LIZJ.readByte();
                    this.LIZJ.readByte();
                    this.LIZJ.readShort();
                    i4 = 32;
                    if (i3 >= 36) {
                        this.LIZJ.readShort();
                        this.LIZJ.readShort();
                        i4 = 36;
                    }
                }
                if (i3 >= 48) {
                    LIZJ(4).toCharArray();
                    LIZJ(8).toCharArray();
                    i4 = 48;
                    if (i3 >= 52) {
                        this.LIZJ.readByte();
                        this.LIZJ.readByte();
                        this.LIZJ.skipBytes(2);
                        i4 = 52;
                    }
                }
                if (i3 >= 56) {
                    this.LIZJ.skipBytes(4);
                    i4 = 56;
                }
                int i5 = i3 - 56;
                if (i5 > 0) {
                    byte[] bArr = new byte[i5];
                    i4 += i5;
                    this.LIZJ.readFully(bArr);
                    BigInteger bigInteger = new BigInteger(1, bArr);
                    if (bigInteger.equals(BigInteger.ZERO)) {
                        LJFF.fine(String.format("Config flags size > %d, but exceeding bytes are all zero, so it should be ok.", 56));
                    } else {
                        LJFF.warning(String.format("Config flags size > %d. Size = %d. Exceeding bytes: 0x%X.", 56, Integer.valueOf(i3), bigInteger));
                    }
                }
                int i6 = i3 - i4;
                if (i6 > 0) {
                    this.LIZJ.skipBytes(i6);
                }
                int i7 = (this.LJ.LIZJ + i2) - (i * 4);
                if (i7 != this.LIZLLL.getCount()) {
                    Logger logger = LJFF;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid data detected. Skipping: ");
                    sb.append(i7 - this.LIZLLL.getCount());
                    sb.append(" byte(s)");
                    logger.warning(StringBuilderCache.release(sb));
                    this.LIZJ.skipBytes(i7 - this.LIZLLL.getCount());
                }
                C21718819sV c21718819sV = this.LIZJ;
                c21718819sV.getClass();
                int[] iArr = new int[i];
                for (int i8 = 0; i8 < i; i8++) {
                    iArr[i8] = c21718819sV.readInt();
                }
                HashSet hashSet = new HashSet();
                for (int i9 = 0; i9 < i; i9++) {
                    int i10 = iArr[i9];
                    if (i10 != -1 && !hashSet.contains(Integer.valueOf(i10))) {
                        if (this.LIZJ.readShort() >= 0) {
                            short s2 = this.LIZJ.readShort();
                            this.LIZJ.readInt();
                            if ((s2 & 1) == 0) {
                                LJFF();
                            } else {
                                C21718419sR.LIZJ(this.LIZ, this.LIZJ.readInt(), C21718419sR.LIZ(this.LIZJ), this.LIZIZ);
                                int i11 = this.LIZJ.readInt();
                                for (int i12 = 0; i12 < i11; i12++) {
                                    C21718419sR.LIZJ(this.LIZ, this.LIZJ.readInt(), C21718419sR.LIZ(this.LIZJ), this.LIZIZ);
                                    LJFF();
                                }
                            }
                            hashSet.add(Integer.valueOf(i10));
                        } else {
                            throw new RuntimeException("Entry size is under 0 bytes.");
                        }
                    }
                }
                if (this.LIZLLL.getCount() < this.LJ.LIZLLL) {
                    Logger logger2 = LJFF;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Unknown data detected. Skipping: ");
                    sb2.append(this.LJ.LIZLLL - this.LIZLLL.getCount());
                    sb2.append(" byte(s)");
                    logger2.warning(StringBuilderCache.release(sb2));
                    this.LIZLLL.skip(this.LJ.LIZLLL - r2.getCount());
                }
                s = LIZIZ().LIZ;
            } else {
                throw new RuntimeException("Config size < 28");
            }
        }
    }

    public final void LIZ(int i) {
        if (this.LJ.LIZ == i) {
        } else {
            throw new RuntimeException(String.format("Invalid chunk type: expected=0x%08x, got=0x%08x", Integer.valueOf(i), Short.valueOf(this.LJ.LIZ)));
        }
    }

    public final String LIZJ(int i) {
        int i2;
        short s;
        StringBuilder sb = new StringBuilder(16);
        while (true) {
            i2 = i - 1;
            if (i == 0 || this.LIZJ.readByte() == 0) {
                break;
            }
            sb.append((char) s);
            i = i2;
        }
        this.LIZJ.skipBytes(i2);
        return sb.toString();
    }

    public C21718319sQ(byte[] bArr, C21719219sZ c21719219sZ) {
        C21718919sW c21718919sW = new C21718919sW(new ByteArrayInputStream(bArr));
        this.LIZLLL = c21718919sW;
        this.LIZJ = new C21718819sV(new C21718719sU(c21718919sW));
        this.LIZ = bArr;
        this.LIZIZ = c21719219sZ;
    }
}
