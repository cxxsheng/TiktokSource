package X;

import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.internal.framed.ErrorCode;
import com.squareup.okhttp.internal.framed.HeadersMode;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ProtocolException;
import java.util.List;
import java.util.zip.Deflater;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.DeflaterSink;
import okio.Okio;
import okio.Sink;

/* renamed from: X.1A8N, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A8N implements C1A8V {
    public static final byte[] LIZ;

    static {
        try {
            LIZ = "\u0000\u0000\u0000\u0007options\u0000\u0000\u0000\u0004head\u0000\u0000\u0000\u0004post\u0000\u0000\u0000\u0003put\u0000\u0000\u0000\u0006delete\u0000\u0000\u0000\u0005trace\u0000\u0000\u0000\u0006accept\u0000\u0000\u0000\u000eaccept-charset\u0000\u0000\u0000\u000faccept-encoding\u0000\u0000\u0000\u000faccept-language\u0000\u0000\u0000\raccept-ranges\u0000\u0000\u0000\u0003age\u0000\u0000\u0000\u0005allow\u0000\u0000\u0000\rauthorization\u0000\u0000\u0000\rcache-control\u0000\u0000\u0000\nconnection\u0000\u0000\u0000\fcontent-base\u0000\u0000\u0000\u0010content-encoding\u0000\u0000\u0000\u0010content-language\u0000\u0000\u0000\u000econtent-length\u0000\u0000\u0000\u0010content-location\u0000\u0000\u0000\u000bcontent-md5\u0000\u0000\u0000\rcontent-range\u0000\u0000\u0000\fcontent-type\u0000\u0000\u0000\u0004date\u0000\u0000\u0000\u0004etag\u0000\u0000\u0000\u0006expect\u0000\u0000\u0000\u0007expires\u0000\u0000\u0000\u0004from\u0000\u0000\u0000\u0004host\u0000\u0000\u0000\bif-match\u0000\u0000\u0000\u0011if-modified-since\u0000\u0000\u0000\rif-none-match\u0000\u0000\u0000\bif-range\u0000\u0000\u0000\u0013if-unmodified-since\u0000\u0000\u0000\rlast-modified\u0000\u0000\u0000\blocation\u0000\u0000\u0000\fmax-forwards\u0000\u0000\u0000\u0006pragma\u0000\u0000\u0000\u0012proxy-authenticate\u0000\u0000\u0000\u0013proxy-authorization\u0000\u0000\u0000\u0005range\u0000\u0000\u0000\u0007referer\u0000\u0000\u0000\u000bretry-after\u0000\u0000\u0000\u0006server\u0000\u0000\u0000\u0002te\u0000\u0000\u0000\u0007trailer\u0000\u0000\u0000\u0011transfer-encoding\u0000\u0000\u0000\u0007upgrade\u0000\u0000\u0000\nuser-agent\u0000\u0000\u0000\u0004vary\u0000\u0000\u0000\u0003via\u0000\u0000\u0000\u0007warning\u0000\u0000\u0000\u0010www-authenticate\u0000\u0000\u0000\u0006method\u0000\u0000\u0000\u0003get\u0000\u0000\u0000\u0006status\u0000\u0000\u0000\u0006200 OK\u0000\u0000\u0000\u0007version\u0000\u0000\u0000\bHTTP/1.1\u0000\u0000\u0000\u0003url\u0000\u0000\u0000\u0006public\u0000\u0000\u0000\nset-cookie\u0000\u0000\u0000\nkeep-alive\u0000\u0000\u0000\u0006origin100101201202205206300302303304305306307402405406407408409410411412413414415416417502504505203 Non-Authoritative Information204 No Content301 Moved Permanently400 Bad Request401 Unauthorized403 Forbidden404 Not Found500 Internal Server Error501 Not Implemented503 Service UnavailableJan Feb Mar Apr May Jun Jul Aug Sept Oct Nov Dec 00:00:00 Mon, Tue, Wed, Thu, Fri, Sat, Sun, GMTchunked,text/html,image/png,image/jpg,image/gif,application/xml,application/xhtml+xml,text/plain,text/javascript,publicprivatemax-age=gzip,deflate,sdchcharset=utf-8charset=iso-8859-1,utf-,*,enq=0.".getBytes(C1292090jcS.LIZJ.name());
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }

    @Override // X.C1A8V
    public final C1A8W LIZ(final BufferedSource bufferedSource, final boolean z) {
        return new C1A8W(bufferedSource, z) { // from class: X.1A8P
            public final BufferedSource a;
            public final boolean b;
            public final C2178641A8d c;

            @Override // X.C1A8W
            public final void LJJIIZI() {
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                this.c.LIZJ.close();
            }

            @Override // X.C1A8W
            public final boolean LJJIJL(C1A8Z c1a8z) throws IOException {
                boolean z2;
                boolean z3;
                boolean z4;
                boolean z5;
                boolean z6;
                boolean z7;
                boolean z8 = false;
                try {
                    int i = this.a.readInt();
                    int i2 = this.a.readInt();
                    if ((Integer.MIN_VALUE & i) == 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    int i3 = (i2 & ViewCompat.MEASURED_STATE_MASK) >>> 24;
                    int i4 = i2 & ViewCompat.MEASURED_SIZE_MASK;
                    if (z2) {
                        int i5 = (2147418112 & i) >>> 16;
                        int i6 = i & 65535;
                        if (i5 == 3) {
                            switch (i6) {
                                case 1:
                                    int i7 = this.a.readInt();
                                    this.a.readInt();
                                    int i8 = i7 & UserPublishActiveness.INVALID_VALUE;
                                    this.a.readShort();
                                    List<C2178371A7c> listLIZ = this.c.LIZ(i4 - 10);
                                    if ((i3 & 1) != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if ((i3 & 2) != 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    ((C1A8H) c1a8z).LIZLLL(z7, z6, i8, listLIZ, HeadersMode.SPDY_SYN_STREAM);
                                    return true;
                                case 2:
                                    int i9 = this.a.readInt() & UserPublishActiveness.INVALID_VALUE;
                                    List<C2178371A7c> listLIZ2 = this.c.LIZ(i4 - 4);
                                    if ((i3 & 1) != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    ((C1A8H) c1a8z).LIZLLL(false, z5, i9, listLIZ2, HeadersMode.SPDY_REPLY);
                                    return true;
                                case 3:
                                    if (i4 == 8) {
                                        int i10 = this.a.readInt() & UserPublishActiveness.INVALID_VALUE;
                                        int i11 = this.a.readInt();
                                        ErrorCode errorCodeFromSpdy3Rst = ErrorCode.fromSpdy3Rst(i11);
                                        if (errorCodeFromSpdy3Rst != null) {
                                            ((C1A8H) c1a8z).LJFF(i10, errorCodeFromSpdy3Rst);
                                            return true;
                                        }
                                        LIZ("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i11));
                                        throw null;
                                    }
                                    LIZ("TYPE_RST_STREAM length: %d != 8", Integer.valueOf(i4));
                                    throw null;
                                case 4:
                                    int i12 = this.a.readInt();
                                    if (i4 == (i12 * 8) + 4) {
                                        C1A8U c1a8u = new C1A8U();
                                        for (int i13 = 0; i13 < i12; i13++) {
                                            int i14 = this.a.readInt();
                                            c1a8u.LIZJ(i14 & ViewCompat.MEASURED_SIZE_MASK, (i14 & ViewCompat.MEASURED_STATE_MASK) >>> 24, this.a.readInt());
                                        }
                                        if ((i3 & 1) != 0) {
                                            z8 = true;
                                        }
                                        ((C1A8H) c1a8z).LJI(z8, c1a8u);
                                        return true;
                                    }
                                    LIZ("TYPE_SETTINGS length: %d != 4 + 8 * %d", Integer.valueOf(i4), Integer.valueOf(i12));
                                    throw null;
                                case 5:
                                default:
                                    this.a.skip(i4);
                                    return true;
                                case 6:
                                    if (i4 == 4) {
                                        int i15 = this.a.readInt();
                                        boolean z9 = this.b;
                                        if ((i15 & 1) == 1) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z9 == z3) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        ((C1A8H) c1a8z).LJ(z4, i15, 0);
                                        return true;
                                    }
                                    LIZ("TYPE_PING length: %d != 4", Integer.valueOf(i4));
                                    throw null;
                                case 7:
                                    if (i4 == 8) {
                                        int i16 = this.a.readInt() & UserPublishActiveness.INVALID_VALUE;
                                        int i17 = this.a.readInt();
                                        if (ErrorCode.fromSpdyGoAway(i17) != null) {
                                            ((C1A8H) c1a8z).LIZJ(i16, ByteString.EMPTY);
                                            return true;
                                        }
                                        LIZ("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i17));
                                        throw null;
                                    }
                                    LIZ("TYPE_GOAWAY length: %d != 8", Integer.valueOf(i4));
                                    throw null;
                                case 8:
                                    ((C1A8H) c1a8z).LIZLLL(false, false, this.a.readInt() & UserPublishActiveness.INVALID_VALUE, this.c.LIZ(i4 - 4), HeadersMode.SPDY_HEADERS);
                                    return true;
                                case 9:
                                    if (i4 == 8) {
                                        int i18 = this.a.readInt();
                                        int i19 = this.a.readInt();
                                        int i20 = i18 & UserPublishActiveness.INVALID_VALUE;
                                        long j = i19 & UserPublishActiveness.INVALID_VALUE;
                                        if (j != 0) {
                                            ((C1A8H) c1a8z).LJII(i20, j);
                                            return true;
                                        }
                                        LIZ("windowSizeIncrement was 0", Long.valueOf(j));
                                        throw null;
                                    }
                                    LIZ("TYPE_WINDOW_UPDATE length: %d != 8", Integer.valueOf(i4));
                                    throw null;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("version != 3: ");
                        sb.append(i5);
                        throw new ProtocolException(StringBuilderCache.release(sb));
                    }
                    int i21 = i & UserPublishActiveness.INVALID_VALUE;
                    if ((i3 & 1) != 0) {
                        z8 = true;
                    }
                    ((C1A8H) c1a8z).LIZIZ(z8, i21, this.a, i4);
                    return true;
                } catch (IOException unused) {
                    return false;
                }
            }

            {
                this.a = bufferedSource;
                this.c = new C2178641A8d(bufferedSource);
                this.b = z;
            }

            public static void LIZ(String str, Object... objArr) throws IOException {
                throw new IOException(String.format(str, objArr));
            }
        };
    }

    @Override // X.C1A8V
    public final InterfaceC2178471A7m LIZIZ(final BufferedSink bufferedSink, final boolean z) {
        return new InterfaceC2178471A7m(bufferedSink, z) { // from class: X.1A8O
            public final BufferedSink a;
            public final Buffer b;
            public final BufferedSink c;
            public final boolean d;
            public boolean e;

            @Override // X.InterfaceC2178471A7m
            public final void LJII(C1A8U c1a8u) {
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void connectionPreface() {
            }

            @Override // X.InterfaceC2178471A7m
            public final int maxDataLength() {
                return 16383;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final synchronized void close() {
                this.e = true;
                C1292090jcS.LIZIZ(this.a, this.c);
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void flush() {
                if (!this.e) {
                    this.a.flush();
                } else {
                    throw new IOException("closed");
                }
            }

            public final void LIZIZ(List<C2178371A7c> list) {
                this.c.writeInt(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ByteString byteString = list.get(i).LIZ;
                    this.c.writeInt(byteString.size());
                    this.c.write(byteString);
                    ByteString byteString2 = list.get(i).LIZIZ;
                    this.c.writeInt(byteString2.size());
                    this.c.write(byteString2);
                }
                this.c.flush();
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void LJJIJIIJIL(C1A8U c1a8u) {
                if (!this.e) {
                    int iBitCount = Integer.bitCount(c1a8u.LIZ);
                    this.a.writeInt(-2147287036);
                    this.a.writeInt(((iBitCount * 8) + 4) & ViewCompat.MEASURED_SIZE_MASK);
                    this.a.writeInt(iBitCount);
                    int i = 0;
                    do {
                        if (((1 << i) & c1a8u.LIZ) != 0) {
                            this.a.writeInt(((c1a8u.LIZ(i) & 255) << 24) | (i & ViewCompat.MEASURED_SIZE_MASK));
                            this.a.writeInt(c1a8u.LIZLLL[i]);
                        }
                        i++;
                    } while (i <= 10);
                    this.a.flush();
                } else {
                    throw new IOException("closed");
                }
            }

            {
                this.a = bufferedSink;
                this.d = z;
                Deflater deflater = new Deflater();
                deflater.setDictionary(C1A8N.LIZ);
                Buffer buffer = new Buffer();
                this.b = buffer;
                this.c = Okio.buffer(new DeflaterSink((Sink) buffer, deflater));
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void LJIL(int i, ErrorCode errorCode) {
                if (!this.e) {
                    if (errorCode.spdyRstCode != -1) {
                        this.a.writeInt(-2147287037);
                        this.a.writeInt(8);
                        this.a.writeInt(i & UserPublishActiveness.INVALID_VALUE);
                        this.a.writeInt(errorCode.spdyRstCode);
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
                if (!this.e) {
                    if (j != 0 && j <= 2147483647L) {
                        this.a.writeInt(-2147287031);
                        this.a.writeInt(8);
                        this.a.writeInt(i);
                        this.a.writeInt((int) j);
                        this.a.flush();
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("windowSizeIncrement must be between 1 and 0x7fffffff: ");
                        sb.append(j);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                } else {
                    throw new IOException("closed");
                }
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void LJIJJLI(int i, ErrorCode errorCode, byte[] bArr) {
                if (!this.e) {
                    if (errorCode.spdyGoAwayCode != -1) {
                        this.a.writeInt(-2147287033);
                        this.a.writeInt(8);
                        this.a.writeInt(i);
                        this.a.writeInt(errorCode.spdyGoAwayCode);
                        this.a.flush();
                    } else {
                        throw new IllegalArgumentException("errorCode.spdyGoAwayCode == -1");
                    }
                } else {
                    throw new IOException("closed");
                }
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void ping(boolean z2, int i, int i2) {
                boolean z3;
                if (!this.e) {
                    boolean z4 = this.d;
                    boolean z5 = true;
                    if ((i & 1) != 1) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z4 == z3) {
                        z5 = false;
                    }
                    if (z2 == z5) {
                        this.a.writeInt(-2147287034);
                        this.a.writeInt(4);
                        this.a.writeInt(i);
                        this.a.flush();
                    } else {
                        throw new IllegalArgumentException("payload != reply");
                    }
                } else {
                    throw new IOException("closed");
                }
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void data(boolean z2, int i, Buffer buffer, int i2) {
                LIZ(i, z2 ? 1 : 0, buffer, i2);
            }

            public final void LIZ(int i, int i2, Buffer buffer, int i3) throws IOException {
                if (!this.e) {
                    long j = i3;
                    if (j <= 16777215) {
                        this.a.writeInt(i & UserPublishActiveness.INVALID_VALUE);
                        this.a.writeInt(((i2 & 255) << 24) | (16777215 & i3));
                        if (i3 > 0) {
                            this.a.write(buffer, j);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FRAME_TOO_LARGE max size is 16Mib: ");
                    sb.append(i3);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                throw new IOException("closed");
            }

            @Override // X.InterfaceC2178471A7m
            public final synchronized void LJJI(int i, boolean z2, List list, boolean z3) {
                int i2;
                if (!this.e) {
                    LIZIZ(list);
                    int size = (int) (this.b.size() + 10);
                    if (z3) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    int i3 = (z2 ? 1 : 0) | i2;
                    this.a.writeInt(-2147287039);
                    this.a.writeInt(((i3 & 255) << 24) | (size & ViewCompat.MEASURED_SIZE_MASK));
                    this.a.writeInt(i & UserPublishActiveness.INVALID_VALUE);
                    this.a.writeInt(0);
                    this.a.writeShort(0);
                    this.a.writeAll(this.b);
                    this.a.flush();
                } else {
                    throw new IOException("closed");
                }
            }
        };
    }
}
