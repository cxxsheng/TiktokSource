package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;

/* renamed from: X.1GIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334181GIj {
    public C2334211GIm LIZ;
    public long LIZIZ;
    public int LIZLLL;
    public long LIZJ = Long.MAX_VALUE;
    public int LJ = 2;
    public int LJFF = -1;
    public long LJI = -1;

    public C2334181GIj() {
    }

    public final long LIZIZ() throws ProtocolException {
        if (this.LJ == 2) {
            long j = this.LIZJ;
            long j2 = j - this.LIZIZ;
            this.LJ = 6;
            this.LIZIZ = j;
            this.LIZJ = this.LJI;
            this.LJI = -1L;
            return j2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected LENGTH_DELIMITED but was ");
        sb.append(this.LJ);
        throw new ProtocolException(StringBuilderCache.release(sb));
    }

    public final void LIZJ() throws IOException {
        if (this.LJ == 2) {
            int i = this.LIZLLL + 1;
            this.LIZLLL = i;
            if (i <= 65) {
                this.LJI = -1L;
                this.LJ = 6;
                return;
            }
            throw new IOException("Wire recursion limit exceeded");
        }
        throw new IllegalStateException("Unexpected call to beginMessage()");
    }

    public final String LJII() throws ProtocolException {
        byte[] bArr;
        long jLIZIZ = LIZIZ();
        C2334211GIm c2334211GIm = this.LIZ;
        c2334211GIm.getClass();
        if (jLIZIZ <= 1024) {
            c2334211GIm.LIZ.get(c2334211GIm.LIZJ, 0, (int) jLIZIZ);
            bArr = c2334211GIm.LIZJ;
        } else {
            bArr = new byte[(int) jLIZIZ];
            c2334211GIm.LIZ.get(bArr);
        }
        return new String(bArr, 0, (int) jLIZIZ, C2334211GIm.LIZLLL);
    }

    public final int LJIIIIZZ() throws IOException {
        int i = this.LJ;
        if (i != 0 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected VARINT or LENGTH_DELIMITED but was ");
            sb.append(this.LJ);
            throw new ProtocolException(StringBuilderCache.release(sb));
        }
        int iLIZLLL = LIZLLL();
        LIZ(0);
        return iLIZLLL;
    }

    public final int LIZLLL() throws ProtocolException {
        int i;
        this.LIZIZ++;
        byte bLIZ = this.LIZ.LIZ();
        if (bLIZ >= 0) {
            return bLIZ;
        }
        int i2 = bLIZ & Byte.MAX_VALUE;
        this.LIZIZ++;
        byte bLIZ2 = this.LIZ.LIZ();
        if (bLIZ2 >= 0) {
            i = bLIZ2 << 7;
        } else {
            i2 |= (bLIZ2 & Byte.MAX_VALUE) << 7;
            this.LIZIZ++;
            byte bLIZ3 = this.LIZ.LIZ();
            if (bLIZ3 >= 0) {
                i = bLIZ3 << 14;
            } else {
                i2 |= (bLIZ3 & Byte.MAX_VALUE) << 14;
                this.LIZIZ++;
                byte bLIZ4 = this.LIZ.LIZ();
                if (bLIZ4 >= 0) {
                    i = bLIZ4 << 21;
                } else {
                    this.LIZIZ++;
                    byte bLIZ5 = this.LIZ.LIZ();
                    int i3 = i2 | ((bLIZ4 & Byte.MAX_VALUE) << 21) | (bLIZ5 << 28);
                    if (bLIZ5 >= 0) {
                        return i3;
                    }
                    int i4 = 0;
                    do {
                        this.LIZIZ++;
                        if (this.LIZ.LIZ() >= 0) {
                            return i3;
                        }
                        i4++;
                    } while (i4 < 5);
                    throw new ProtocolException("Malformed VARINT");
                }
            }
        }
        return i2 | i;
    }

    public final int LJFF() throws IOException {
        int i = this.LJ;
        if (i != 5 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected FIXED32 or LENGTH_DELIMITED but was ");
            sb.append(this.LJ);
            throw new ProtocolException(StringBuilderCache.release(sb));
        }
        this.LIZIZ += 4;
        C2334211GIm c2334211GIm = this.LIZ;
        c2334211GIm.LIZ.get(c2334211GIm.LIZJ, 0, 4);
        byte[] bArr = c2334211GIm.LIZJ;
        int i2 = (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16);
        LIZ(5);
        return i2;
    }

    public final long LJI() throws IOException {
        int i = this.LJ;
        if (i != 1 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected FIXED64 or LENGTH_DELIMITED but was ");
            sb.append(this.LJ);
            throw new ProtocolException(StringBuilderCache.release(sb));
        }
        this.LIZIZ += 8;
        C2334211GIm c2334211GIm = this.LIZ;
        c2334211GIm.LIZ.get(c2334211GIm.LIZJ, 0, 8);
        byte[] bArr = c2334211GIm.LIZJ;
        long j = (bArr[7] & 255) | ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8);
        LIZ(1);
        return j;
    }

    public final long LJIIIZ() throws IOException {
        int i = this.LJ;
        if (i != 0 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected VARINT or LENGTH_DELIMITED but was ");
            sb.append(this.LJ);
            throw new ProtocolException(StringBuilderCache.release(sb));
        }
        long j = 0;
        int i2 = 0;
        do {
            this.LIZIZ++;
            j |= (r2 & Byte.MAX_VALUE) << i2;
            if ((this.LIZ.LIZ() & 128) == 0) {
                LIZ(0);
                return j;
            }
            i2 += 7;
        } while (i2 < 64);
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    public final int LJ() throws IOException {
        int i = this.LJ;
        if (i == 7) {
            this.LJ = 2;
            return this.LJFF;
        }
        if (i != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.LIZIZ < this.LIZJ) {
            C2334211GIm c2334211GIm = this.LIZ;
            if (c2334211GIm.LIZIZ - c2334211GIm.LIZ.position() > 0) {
                int iLIZLLL = LIZLLL();
                if (iLIZLLL != 0) {
                    int i2 = iLIZLLL >> 3;
                    this.LJFF = i2;
                    int i3 = iLIZLLL & 7;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        if (i3 == 5) {
                                            this.LJ = 5;
                                            return i2;
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Unexpected field encoding: ");
                                        sb.append(i3);
                                        throw new ProtocolException(StringBuilderCache.release(sb));
                                    }
                                    throw new ProtocolException("Unexpected end group");
                                }
                                LJIIJ(i2);
                            } else {
                                this.LJ = 2;
                                int iLIZLLL2 = LIZLLL();
                                if (iLIZLLL2 >= 0) {
                                    if (this.LJI == -1) {
                                        long j = this.LIZJ;
                                        this.LJI = j;
                                        long j2 = this.LIZIZ + iLIZLLL2;
                                        this.LIZJ = j2;
                                        if (j2 <= j) {
                                            return this.LJFF;
                                        }
                                        throw new EOFException();
                                    }
                                    throw new IllegalStateException();
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Negative length: ");
                                sb2.append(iLIZLLL2);
                                throw new ProtocolException(StringBuilderCache.release(sb2));
                            }
                        } else {
                            this.LJ = 1;
                            return i2;
                        }
                    } else {
                        this.LJ = 0;
                        return i2;
                    }
                } else {
                    throw new ProtocolException("Unexpected tag 0");
                }
            } else {
                return -1;
            }
        }
        return -1;
    }

    public C2334181GIj(C2334211GIm c2334211GIm) {
        this.LIZ = c2334211GIm;
    }

    public final void LIZ(int i) throws IOException {
        if (this.LJ == i) {
            this.LJ = 6;
            return;
        }
        long j = this.LIZIZ;
        long j2 = this.LIZJ;
        if (j <= j2) {
            if (j == j2) {
                this.LIZJ = this.LJI;
                this.LJI = -1L;
                this.LJ = 6;
                return;
            }
            this.LJ = 7;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected to end at ");
        sb.append(this.LIZJ);
        sb.append(" but was ");
        sb.append(this.LIZIZ);
        throw new IOException(StringBuilderCache.release(sb));
    }

    public final void LJIIJ(int i) throws IOException {
        while (this.LIZIZ < this.LIZJ) {
            C2334211GIm c2334211GIm = this.LIZ;
            if (c2334211GIm.LIZIZ - c2334211GIm.LIZ.position() <= 0) {
                break;
            }
            int iLIZLLL = LIZLLL();
            if (iLIZLLL != 0) {
                int i2 = iLIZLLL >> 3;
                int i3 = iLIZLLL & 7;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    if (i3 == 5) {
                                        this.LJ = 5;
                                        LJFF();
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Unexpected field encoding: ");
                                        sb.append(i3);
                                        throw new ProtocolException(StringBuilderCache.release(sb));
                                    }
                                } else if (i2 == i) {
                                    return;
                                } else {
                                    throw new ProtocolException("Unexpected end group");
                                }
                            } else {
                                LJIIJ(i2);
                            }
                        } else {
                            long jLIZLLL = LIZLLL();
                            this.LIZIZ += jLIZLLL;
                            this.LIZ.LIZ.position((int) (r3.position() + jLIZLLL));
                        }
                    } else {
                        this.LJ = 1;
                        LJI();
                    }
                } else {
                    this.LJ = 0;
                    LJIIIZ();
                }
            } else {
                throw new ProtocolException("Unexpected tag 0");
            }
        }
        throw new EOFException();
    }
}
