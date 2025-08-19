package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.internal.framed.ErrorCode;
import com.squareup.okhttp.internal.framed.HeadersMode;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* renamed from: X.1A8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178701A8j implements C1A8V {
    public static final Logger LIZ = Logger.getLogger(C2385201IIp.class.getName());
    public static final ByteString LIZIZ = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    @Override // X.C1A8V
    public final C1A8W LIZ(final BufferedSource bufferedSource, final boolean z) {
        return new C1A8W(bufferedSource, z) { // from class: X.1A8f
            public final BufferedSource a;
            public final C2178691A8i b;
            public final boolean c;
            public final C2178681A8h d;

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                this.a.close();
            }

            @Override // X.C1A8W
            public final void LJJIIZI() throws IOException {
                if (this.c) {
                    return;
                }
                BufferedSource bufferedSource2 = this.a;
                ByteString byteString = C2178701A8j.LIZIZ;
                ByteString byteString2 = bufferedSource2.readByteString(byteString.size());
                Logger logger = C2178701A8j.LIZ;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(String.format("<< CONNECTION %s", byteString2.hex()));
                }
                if (byteString.equals(byteString2)) {
                    return;
                }
                C2178701A8j.LIZJ("Expected a connection header but was %s", byteString2.utf8());
                throw null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1A8W
            public final boolean LJJIJL(C1A8Z c1a8z) throws IOException {
                boolean z2;
                boolean z3;
                short s;
                int i;
                short s2 = 0;
                boolean z4 = false;
                short s3 = 0;
                try {
                    this.a.require(9L);
                    BufferedSource bufferedSource2 = this.a;
                    int i2 = (bufferedSource2.readByte() & 255) | ((bufferedSource2.readByte() & 255) << 16) | ((bufferedSource2.readByte() & 255) << 8);
                    if (i2 >= 0 && i2 <= 16384) {
                        byte b = (byte) (this.a.readByte() & 255);
                        byte b2 = (byte) (this.a.readByte() & 255);
                        int i3 = this.a.readInt() & UserPublishActiveness.INVALID_VALUE;
                        Logger logger = C2178701A8j.LIZ;
                        if (logger.isLoggable(Level.FINE)) {
                            logger.fine(C2385201IIp.LIZ(true, i3, i2, b, b2));
                        }
                        switch (b) {
                            case 0:
                                if ((b2 & 1) != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if ((b2 & 32) != 0) {
                                    C2178701A8j.LIZJ("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                                    throw null;
                                }
                                if ((b2 & 8) != 0) {
                                    s2 = (short) (this.a.readByte() & 255);
                                }
                                ((C1A8H) c1a8z).LIZIZ(z2, i3, this.a, C2178701A8j.LIZLLL(i2, b2, s2));
                                this.a.skip(s2);
                                return true;
                            case 1:
                                if (i3 != 0) {
                                    if ((b2 & 1) != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if ((b2 & 8) != 0) {
                                        s3 = (short) (this.a.readByte() & 255);
                                    }
                                    if ((b2 & 32) != 0) {
                                        this.a.readInt();
                                        this.a.readByte();
                                        c1a8z.getClass();
                                        i2 -= 5;
                                    }
                                    ((C1A8H) c1a8z).LIZLLL(false, z3, i3, LIZ(C2178701A8j.LIZLLL(i2, b2, s3), s3, b2, i3), HeadersMode.HTTP_20_HEADERS);
                                    return true;
                                }
                                C2178701A8j.LIZJ("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                                throw null;
                            case 2:
                                if (i2 == 5) {
                                    if (i3 != 0) {
                                        this.a.readInt();
                                        this.a.readByte();
                                        c1a8z.getClass();
                                        return true;
                                    }
                                    C2178701A8j.LIZJ("TYPE_PRIORITY streamId == 0", new Object[0]);
                                    throw null;
                                }
                                C2178701A8j.LIZJ("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i2));
                                throw null;
                            case 3:
                                if (i2 == 4) {
                                    if (i3 != 0) {
                                        int i4 = this.a.readInt();
                                        ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(i4);
                                        if (errorCodeFromHttp2 != null) {
                                            ((C1A8H) c1a8z).LJFF(i3, errorCodeFromHttp2);
                                            return true;
                                        }
                                        C2178701A8j.LIZJ("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i4));
                                        throw null;
                                    }
                                    C2178701A8j.LIZJ("TYPE_RST_STREAM streamId == 0", new Object[0]);
                                    throw null;
                                }
                                C2178701A8j.LIZJ("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i2));
                                throw null;
                            case 4:
                                if (i3 == 0) {
                                    if ((b2 & 1) != 0) {
                                        if (i2 == 0) {
                                            c1a8z.getClass();
                                            return true;
                                        }
                                        C2178701A8j.LIZJ("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                                        throw null;
                                    }
                                    if (i2 % 6 == 0) {
                                        C1A8U c1a8u = new C1A8U();
                                        for (int i5 = 0; i5 < i2; i5 += 6) {
                                            short s4 = this.a.readShort();
                                            int i6 = this.a.readInt();
                                            switch (s4) {
                                                case 1:
                                                case 6:
                                                    break;
                                                case 2:
                                                    if (i6 != 0 && i6 != 1) {
                                                        C2178701A8j.LIZJ("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                                        throw null;
                                                    }
                                                    break;
                                                    break;
                                                case 3:
                                                    s4 = 4;
                                                    break;
                                                case 4:
                                                    if (i6 >= 0) {
                                                        s4 = 7;
                                                        break;
                                                    } else {
                                                        C2178701A8j.LIZJ("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                                        throw null;
                                                    }
                                                case 5:
                                                    if (i6 < 16384 || i6 > 16777215) {
                                                        C2178701A8j.LIZJ("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i6));
                                                        throw null;
                                                    }
                                                    break;
                                                    break;
                                                default:
                                                    C2178701A8j.LIZJ("PROTOCOL_ERROR invalid settings id: %s", Short.valueOf(s4));
                                                    throw null;
                                            }
                                            c1a8u.LIZJ(s4, 0, i6);
                                        }
                                        ((C1A8H) c1a8z).LJI(false, c1a8u);
                                        int i7 = c1a8u.LIZ;
                                        if ((i7 & 2) != 0 && c1a8u.LIZLLL[1] >= 0) {
                                            C2178681A8h c2178681A8h = this.d;
                                            if ((i7 & 2) != 0) {
                                                i = c1a8u.LIZLLL[1];
                                            } else {
                                                i = -1;
                                            }
                                            c2178681A8h.LIZJ = i;
                                            c2178681A8h.LIZLLL = i;
                                            int i8 = c2178681A8h.LJII;
                                            if (i < i8) {
                                                if (i == 0) {
                                                    ((ArrayList) c2178681A8h.LIZ).clear();
                                                    Arrays.fill(c2178681A8h.LJ, (Object) null);
                                                    c2178681A8h.LJFF = c2178681A8h.LJ.length - 1;
                                                    c2178681A8h.LJI = 0;
                                                    c2178681A8h.LJII = 0;
                                                    return true;
                                                }
                                                c2178681A8h.LIZ(i8 - i);
                                                return true;
                                            }
                                        }
                                        return true;
                                    }
                                    C2178701A8j.LIZJ("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i2));
                                    throw null;
                                }
                                C2178701A8j.LIZJ("TYPE_SETTINGS streamId != 0", new Object[0]);
                                throw null;
                            case 5:
                                if (i3 != 0) {
                                    if ((b2 & 8) != 0) {
                                        s = (short) (this.a.readByte() & 255);
                                    } else {
                                        s = 0;
                                    }
                                    final int i9 = this.a.readInt() & UserPublishActiveness.INVALID_VALUE;
                                    final List<C2178371A7c> listLIZ = LIZ(C2178701A8j.LIZLLL(i2 - 4, b2, s), s, b2, i3);
                                    final C1A8G c1a8g = ((C1A8H) c1a8z).c;
                                    synchronized (c1a8g) {
                                        if (c1a8g.s.contains(Integer.valueOf(i9))) {
                                            c1a8g.LJI(i9, ErrorCode.PROTOCOL_ERROR);
                                            return true;
                                        }
                                        c1a8g.s.add(Integer.valueOf(i9));
                                        c1a8g.i.execute(new AbstractRunnableC20343914cE(new Object[]{c1a8g.e, Integer.valueOf(i9)}) { // from class: X.1A8M
                                            public CallbackRunnable _d_p;

                                            @Override // X.AbstractRunnableC20343914cE
                                            public final void LIZ() {
                                                getClass();
                                                try {
                                                    c1a8g.r.LJIL(i9, ErrorCode.CANCEL);
                                                    synchronized (c1a8g) {
                                                        c1a8g.s.remove(Integer.valueOf(i9));
                                                    }
                                                } catch (IOException unused) {
                                                }
                                            }
                                        });
                                        return true;
                                    }
                                }
                                C2178701A8j.LIZJ("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                                throw null;
                            case 6:
                                if (i2 == 8) {
                                    if (i3 == 0) {
                                        int i10 = this.a.readInt();
                                        int i11 = this.a.readInt();
                                        if ((b2 & 1) != 0) {
                                            z4 = true;
                                        }
                                        ((C1A8H) c1a8z).LJ(z4, i10, i11);
                                        return true;
                                    }
                                    C2178701A8j.LIZJ("TYPE_PING streamId != 0", new Object[0]);
                                    throw null;
                                }
                                C2178701A8j.LIZJ("TYPE_PING length != 8: %s", Integer.valueOf(i2));
                                throw null;
                            case 7:
                                if (i2 >= 8) {
                                    if (i3 == 0) {
                                        int i12 = this.a.readInt();
                                        int i13 = this.a.readInt();
                                        int i14 = i2 - 8;
                                        if (ErrorCode.fromHttp2(i13) != null) {
                                            ByteString byteString = ByteString.EMPTY;
                                            if (i14 > 0) {
                                                byteString = this.a.readByteString(i14);
                                            }
                                            ((C1A8H) c1a8z).LIZJ(i12, byteString);
                                            return true;
                                        }
                                        C2178701A8j.LIZJ("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i13));
                                        throw null;
                                    }
                                    C2178701A8j.LIZJ("TYPE_GOAWAY streamId != 0", new Object[0]);
                                    throw null;
                                }
                                C2178701A8j.LIZJ("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i2));
                                throw null;
                            case 8:
                                if (i2 == 4) {
                                    long j = this.a.readInt() & 2147483647L;
                                    if (j != 0) {
                                        ((C1A8H) c1a8z).LJII(i3, j);
                                        return true;
                                    }
                                    C2178701A8j.LIZJ("windowSizeIncrement was 0", Long.valueOf(j));
                                    throw null;
                                }
                                C2178701A8j.LIZJ("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i2));
                                throw null;
                            default:
                                this.a.skip(i2);
                                return true;
                        }
                    }
                    C2178701A8j.LIZJ("FRAME_SIZE_ERROR: %s", Integer.valueOf(i2));
                    throw null;
                } catch (IOException unused) {
                    return false;
                }
            }

            {
                this.a = bufferedSource;
                this.c = z;
                C2178691A8i c2178691A8i = new C2178691A8i(bufferedSource);
                this.b = c2178691A8i;
                this.d = new C2178681A8h(c2178691A8i);
            }

            public final List<C2178371A7c> LIZ(int i, short s, byte b, int i2) throws IOException {
                C2178691A8i c2178691A8i = this.b;
                c2178691A8i.e = i;
                c2178691A8i.b = i;
                c2178691A8i.f = s;
                c2178691A8i.c = b;
                c2178691A8i.d = i2;
                C2178681A8h c2178681A8h = this.d;
                while (!c2178681A8h.LIZIZ.exhausted()) {
                    int i3 = c2178681A8h.LIZIZ.readByte() & 255;
                    if (i3 != 128) {
                        if ((i3 & 128) == 128) {
                            int iLJ = c2178681A8h.LJ(i3, NitaOptAB.OPEN_ALL) - 1;
                            if (iLJ >= 0 && iLJ <= C1ILI.LIZ.length - 1) {
                                ((ArrayList) c2178681A8h.LIZ).add(C1ILI.LIZ[iLJ]);
                            } else {
                                int length = c2178681A8h.LJFF + 1 + (iLJ - C1ILI.LIZ.length);
                                if (length >= 0) {
                                    C2178371A7c[] c2178371A7cArr = c2178681A8h.LJ;
                                    if (length <= c2178371A7cArr.length - 1) {
                                        ((ArrayList) c2178681A8h.LIZ).add(c2178371A7cArr[length]);
                                    }
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Header index too large ");
                                sb.append(iLJ + 1);
                                throw new IOException(StringBuilderCache.release(sb));
                            }
                        } else if (i3 == 64) {
                            ByteString byteStringLIZLLL = c2178681A8h.LIZLLL();
                            C1ILI.LIZ(byteStringLIZLLL);
                            c2178681A8h.LIZJ(new C2178371A7c(byteStringLIZLLL, c2178681A8h.LIZLLL()));
                        } else if ((i3 & 64) == 64) {
                            c2178681A8h.LIZJ(new C2178371A7c(c2178681A8h.LIZIZ(c2178681A8h.LJ(i3, 63) - 1), c2178681A8h.LIZLLL()));
                        } else if ((i3 & 32) == 32) {
                            int iLJ2 = c2178681A8h.LJ(i3, 31);
                            c2178681A8h.LIZLLL = iLJ2;
                            if (iLJ2 >= 0 && iLJ2 <= c2178681A8h.LIZJ) {
                                int i4 = c2178681A8h.LJII;
                                if (iLJ2 < i4) {
                                    if (iLJ2 == 0) {
                                        ((ArrayList) c2178681A8h.LIZ).clear();
                                        Arrays.fill(c2178681A8h.LJ, (Object) null);
                                        c2178681A8h.LJFF = c2178681A8h.LJ.length - 1;
                                        c2178681A8h.LJI = 0;
                                        c2178681A8h.LJII = 0;
                                    } else {
                                        c2178681A8h.LIZ(i4 - iLJ2);
                                    }
                                }
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Invalid dynamic table size update ");
                                sb2.append(c2178681A8h.LIZLLL);
                                throw new IOException(StringBuilderCache.release(sb2));
                            }
                        } else if (i3 != 16 && i3 != 0) {
                            ((ArrayList) c2178681A8h.LIZ).add(new C2178371A7c(c2178681A8h.LIZIZ(c2178681A8h.LJ(i3, 15) - 1), c2178681A8h.LIZLLL()));
                        } else {
                            ByteString byteStringLIZLLL2 = c2178681A8h.LIZLLL();
                            C1ILI.LIZ(byteStringLIZLLL2);
                            ((ArrayList) c2178681A8h.LIZ).add(new C2178371A7c(byteStringLIZLLL2, c2178681A8h.LIZLLL()));
                        }
                    } else {
                        throw new IOException("index == 0");
                    }
                }
                C2178681A8h c2178681A8h2 = this.d;
                c2178681A8h2.getClass();
                ArrayList arrayList = new ArrayList(c2178681A8h2.LIZ);
                ((ArrayList) c2178681A8h2.LIZ).clear();
                return arrayList;
            }
        };
    }

    @Override // X.C1A8V
    public final InterfaceC2178471A7m LIZIZ(final BufferedSink bufferedSink, final boolean z) {
        return new InterfaceC2178471A7m(bufferedSink, z) { // from class: X.1A8g
            public final BufferedSink a;
            public final boolean b;
            public final Buffer c;
            public final C2178711A8k d;
            public int e;
            public boolean f;

            @Override // X.InterfaceC2178471A7m
            public final int maxDataLength() {
                return this.e;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final synchronized void close() {
                this.f = true;
                this.a.close();
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void flush() {
                if (!this.f) {
                    this.a.flush();
                } else {
                    throw new IOException("closed");
                }
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void connectionPreface() {
                if (!this.f) {
                    if (!this.b) {
                        return;
                    }
                    Logger logger = C2178701A8j.LIZ;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(String.format(">> CONNECTION %s", C2178701A8j.LIZIZ.hex()));
                    }
                    this.a.write(C2178701A8j.LIZIZ.toByteArray());
                    this.a.flush();
                    return;
                }
                throw new IOException("closed");
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void LJII(C1A8U c1a8u) {
                if (!this.f) {
                    int i = this.e;
                    if ((c1a8u.LIZ & 32) != 0) {
                        i = c1a8u.LIZLLL[5];
                    }
                    this.e = i;
                    LIZ(0, 0, (byte) 4, (byte) 1);
                    this.a.flush();
                } else {
                    throw new IOException("closed");
                }
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void LJJIJIIJIL(C1A8U c1a8u) {
                int i;
                if (!this.f) {
                    LIZ(0, Integer.bitCount(c1a8u.LIZ) * 6, (byte) 4, (byte) 0);
                    int i2 = 0;
                    do {
                        if (((1 << i2) & c1a8u.LIZ) != 0) {
                            if (i2 == 4) {
                                i = 3;
                            } else if (i2 == 7) {
                                i = 4;
                            } else {
                                i = i2;
                            }
                            this.a.writeShort(i);
                            this.a.writeInt(c1a8u.LIZLLL[i2]);
                        }
                        i2++;
                    } while (i2 < 10);
                    this.a.flush();
                } else {
                    throw new IOException("closed");
                }
            }

            {
                this.a = bufferedSink;
                this.b = z;
                Buffer buffer = new Buffer();
                this.c = buffer;
                this.d = new C2178711A8k(buffer);
                this.e = 16384;
            }

            public final void LIZJ(int i, long j) {
                byte b;
                while (j > 0) {
                    int iMin = (int) Math.min(this.e, j);
                    long j2 = iMin;
                    j -= j2;
                    if (j == 0) {
                        b = 4;
                    } else {
                        b = 0;
                    }
                    LIZ(i, iMin, (byte) 9, b);
                    this.a.write(this.c, j2);
                }
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void LJIL(int i, ErrorCode errorCode) {
                if (!this.f) {
                    if (errorCode.httpCode != -1) {
                        LIZ(i, 4, (byte) 3, (byte) 0);
                        this.a.writeInt(errorCode.httpCode);
                        this.a.flush();
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IOException("closed");
                }
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void windowUpdate(int i, long j) {
                if (!this.f) {
                    if (j != 0 && j <= 2147483647L) {
                        LIZ(i, 4, (byte) 8, (byte) 0);
                        this.a.writeInt((int) j);
                        this.a.flush();
                    } else {
                        throw new IllegalArgumentException(String.format("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j)));
                    }
                } else {
                    throw new IOException("closed");
                }
            }

            public final void LIZIZ(boolean z2, int i, List<C2178371A7c> list) throws IOException {
                byte b;
                if (!this.f) {
                    this.d.LIZ(list);
                    long size = this.c.size();
                    int iMin = (int) Math.min(this.e, size);
                    long j = iMin;
                    if (size == j) {
                        b = 4;
                    } else {
                        b = 0;
                    }
                    if (z2) {
                        b = (byte) (b | 1);
                    }
                    LIZ(i, iMin, (byte) 1, b);
                    this.a.write(this.c, j);
                    if (size > j) {
                        LIZJ(i, size - j);
                        return;
                    }
                    return;
                }
                throw new IOException("closed");
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void ping(boolean z2, int i, int i2) {
                byte b;
                if (!this.f) {
                    if (z2) {
                        b = 1;
                    } else {
                        b = 0;
                    }
                    LIZ(0, 8, (byte) 6, b);
                    this.a.writeInt(i);
                    this.a.writeInt(i2);
                    this.a.flush();
                } else {
                    throw new IOException("closed");
                }
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void LJIJJLI(int i, ErrorCode errorCode, byte[] bArr) {
                if (!this.f) {
                    if (errorCode.httpCode != -1) {
                        LIZ(0, bArr.length + 8, (byte) 7, (byte) 0);
                        this.a.writeInt(i);
                        this.a.writeInt(errorCode.httpCode);
                        if (bArr.length > 0) {
                            this.a.write(bArr);
                        }
                        this.a.flush();
                    } else {
                        throw new IllegalArgumentException(String.format("errorCode.httpCode == -1", new Object[0]));
                    }
                } else {
                    throw new IOException("closed");
                }
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void LJJI(int i, boolean z2, List list, boolean z3) {
                if (!z3) {
                    if (!this.f) {
                        LIZIZ(z2, i, list);
                    } else {
                        throw new IOException("closed");
                    }
                } else {
                    throw new UnsupportedOperationException();
                }
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void data(boolean z2, int i, Buffer buffer, int i2) {
                byte b;
                if (!this.f) {
                    if (z2) {
                        b = (byte) 1;
                    } else {
                        b = 0;
                    }
                    LIZ(i, i2, (byte) 0, b);
                    if (i2 > 0) {
                        this.a.write(buffer, i2);
                    }
                } else {
                    throw new IOException("closed");
                }
            }

            public final void LIZ(int i, int i2, byte b, byte b2) {
                Logger logger = C2178701A8j.LIZ;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(C2385201IIp.LIZ(false, i, i2, b, b2));
                }
                int i3 = this.e;
                if (i2 <= i3) {
                    if ((Integer.MIN_VALUE & i) == 0) {
                        BufferedSink bufferedSink2 = this.a;
                        bufferedSink2.writeByte((i2 >>> 16) & 255);
                        bufferedSink2.writeByte((i2 >>> 8) & 255);
                        bufferedSink2.writeByte(i2 & 255);
                        this.a.writeByte(b & 255);
                        this.a.writeByte(b2 & 255);
                        this.a.writeInt(i & UserPublishActiveness.INVALID_VALUE);
                        return;
                    }
                    throw new IllegalArgumentException(String.format("reserved bit set: %s", Integer.valueOf(i)));
                }
                throw new IllegalArgumentException(String.format("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2)));
            }
        };
    }

    public static void LIZJ(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(str, objArr));
    }

    public static int LIZLLL(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        LIZJ("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }
}
