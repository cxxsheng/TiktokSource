package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.internal.framed.ErrorCode;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.ByteString;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;

/* renamed from: X.1A7L, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7L implements InterfaceC2178391A7e {
    public static final List<ByteString> LJ;
    public static final List<ByteString> LJFF;
    public static final List<ByteString> LJI;
    public static final List<ByteString> LJII;
    public final C1A76 LIZ;
    public final C1A8G LIZIZ;
    public C1A7E LIZJ;
    public C1A8E LIZLLL;

    @Override // X.InterfaceC2178391A7e
    public final void cancel() {
        C1A8E c1a8e = this.LIZLLL;
        if (c1a8e != null) {
            c1a8e.LJ(ErrorCode.CANCEL);
        }
    }

    @Override // X.InterfaceC2178391A7e
    public final void finishRequest() throws IOException {
        this.LIZLLL.LJI().close();
    }

    static {
        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8("connection");
        ByteString byteStringEncodeUtf82 = ByteString.encodeUtf8("host");
        ByteString byteStringEncodeUtf83 = ByteString.encodeUtf8("keep-alive");
        ByteString byteStringEncodeUtf84 = ByteString.encodeUtf8("proxy-connection");
        ByteString byteStringEncodeUtf85 = ByteString.encodeUtf8("transfer-encoding");
        ByteString byteStringEncodeUtf86 = ByteString.encodeUtf8("te");
        ByteString byteStringEncodeUtf87 = ByteString.encodeUtf8("encoding");
        ByteString byteStringEncodeUtf88 = ByteString.encodeUtf8("upgrade");
        ByteString byteString = C2178371A7c.LJ;
        ByteString byteString2 = C2178371A7c.LJFF;
        ByteString byteString3 = C2178371A7c.LJI;
        ByteString byteString4 = C2178371A7c.LJII;
        ByteString byteString5 = C2178371A7c.LJIIIIZZ;
        ByteString byteString6 = C2178371A7c.LJIIIZ;
        LJ = C1292090jcS.LJII(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf85, byteString, byteString2, byteString3, byteString4, byteString5, byteString6);
        LJFF = C1292090jcS.LJII(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf85);
        LJI = C1292090jcS.LJII(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf86, byteStringEncodeUtf85, byteStringEncodeUtf87, byteStringEncodeUtf88, byteString, byteString2, byteString3, byteString4, byteString5, byteString6);
        LJII = C1292090jcS.LJII(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf86, byteStringEncodeUtf85, byteStringEncodeUtf87, byteStringEncodeUtf88);
    }

    @Override // X.InterfaceC2178391A7e
    public final C1A7K LIZJ() throws ProtocolException, NumberFormatException {
        String str = null;
        if (this.LIZIZ.a == Protocol.HTTP_2) {
            List<C2178371A7c> listLJFF = this.LIZLLL.LJFF();
            C1A7O c1a7o = new C1A7O();
            int size = listLJFF.size();
            for (int i = 0; i < size; i++) {
                ByteString byteString = listLJFF.get(i).LIZ;
                String strUtf8 = listLJFF.get(i).LIZIZ.utf8();
                if (byteString.equals(C2178371A7c.LIZLLL)) {
                    str = strUtf8;
                } else if (!LJII.contains(byteString)) {
                    c1a7o.LIZ(byteString.utf8(), strUtf8);
                }
            }
            if (str != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HTTP/1.1 ");
                sb.append(str);
                C1A7T c1a7tLIZ = C1A7T.LIZ(StringBuilderCache.release(sb));
                C1A7K c1a7k = new C1A7K();
                c1a7k.LIZIZ = Protocol.HTTP_2;
                c1a7k.LIZJ = c1a7tLIZ.LIZIZ;
                c1a7k.LIZLLL = c1a7tLIZ.LIZJ;
                c1a7k.LJFF = new C1A7S(c1a7o).LIZJ();
                return c1a7k;
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
        List<C2178371A7c> listLJFF2 = this.LIZLLL.LJFF();
        C1A7O c1a7o2 = new C1A7O();
        int size2 = listLJFF2.size();
        String str2 = "HTTP/1.1";
        for (int i2 = 0; i2 < size2; i2++) {
            ByteString byteString2 = listLJFF2.get(i2).LIZ;
            String strUtf82 = listLJFF2.get(i2).LIZIZ.utf8();
            int i3 = 0;
            while (i3 < strUtf82.length()) {
                int iIndexOf = strUtf82.indexOf(0, i3);
                if (iIndexOf == -1) {
                    iIndexOf = strUtf82.length();
                }
                String strSubstring = strUtf82.substring(i3, iIndexOf);
                if (byteString2.equals(C2178371A7c.LIZLLL)) {
                    str = strSubstring;
                } else if (byteString2.equals(C2178371A7c.LJIIIZ)) {
                    str2 = strSubstring;
                } else if (!LJFF.contains(byteString2)) {
                    c1a7o2.LIZ(byteString2.utf8(), strSubstring);
                }
                i3 = iIndexOf + 1;
            }
        }
        if (str != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(" ");
            sb2.append(str);
            C1A7T c1a7tLIZ2 = C1A7T.LIZ(StringBuilderCache.release(sb2));
            C1A7K c1a7k2 = new C1A7K();
            c1a7k2.LIZIZ = Protocol.SPDY_3;
            c1a7k2.LIZJ = c1a7tLIZ2.LIZIZ;
            c1a7k2.LIZLLL = c1a7tLIZ2.LIZJ;
            c1a7k2.LJFF = new C1A7S(c1a7o2).LIZJ();
            return c1a7k2;
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // X.InterfaceC2178391A7e
    public final void LIZ(C1A7E c1a7e) {
        this.LIZJ = c1a7e;
    }

    @Override // X.InterfaceC2178391A7e
    public final C2178451A7k LJ(Response response) {
        final C1A8F c1a8f = this.LIZLLL.LJI;
        return new C2178451A7k(response.headers(), Okio.buffer(new ForwardingSource(c1a8f) { // from class: X.1A7o
            @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                C1A7L c1a7l = this.a;
                c1a7l.LIZ.LJ(c1a7l);
                super.close();
            }
        }));
    }

    @Override // X.InterfaceC2178391A7e
    public final void LIZIZ(C1A7Z c1a7z) throws IOException {
        C1A8D c1a8dLJI = this.LIZLLL.LJI();
        c1a7z.getClass();
        Buffer buffer = new Buffer();
        Buffer buffer2 = c1a7z.c;
        buffer2.copyTo(buffer, 0L, buffer2.size());
        c1a8dLJI.write(buffer, buffer.size());
    }

    @Override // X.InterfaceC2178391A7e
    public final void LIZLLL(Request request) {
        ArrayList arrayList;
        int i;
        C1A8E c1a8e;
        if (this.LIZLLL != null) {
            return;
        }
        C1A7E c1a7e = this.LIZJ;
        if (c1a7e.LJ == -1) {
            c1a7e.LJ = System.currentTimeMillis();
            this.LIZJ.getClass();
            boolean zLIZIZ = C2178441A7j.LIZIZ(request.method());
            if (this.LIZIZ.a == Protocol.HTTP_2) {
                C1A7S c1a7sHeaders = request.headers();
                arrayList = new ArrayList((c1a7sHeaders.LIZ.length / 2) + 4);
                arrayList.add(new C2178371A7c(C2178371A7c.LJ, request.method()));
                arrayList.add(new C2178371A7c(C2178371A7c.LJFF, C1292010jcK.LIZ(request.httpUrl())));
                arrayList.add(new C2178371A7c(C2178371A7c.LJII, C1292090jcS.LJFF(request.httpUrl())));
                arrayList.add(new C2178371A7c(C2178371A7c.LJI, request.httpUrl().LIZ));
                int length = c1a7sHeaders.LIZ.length / 2;
                for (int i2 = 0; i2 < length; i2++) {
                    ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(c1a7sHeaders.LIZIZ(i2).toLowerCase(Locale.US));
                    if (!LJI.contains(byteStringEncodeUtf8)) {
                        arrayList.add(new C2178371A7c(byteStringEncodeUtf8, c1a7sHeaders.LIZLLL(i2)));
                    }
                }
            } else {
                C1A7S c1a7sHeaders2 = request.headers();
                arrayList = new ArrayList((c1a7sHeaders2.LIZ.length / 2) + 5);
                arrayList.add(new C2178371A7c(C2178371A7c.LJ, request.method()));
                arrayList.add(new C2178371A7c(C2178371A7c.LJFF, C1292010jcK.LIZ(request.httpUrl())));
                arrayList.add(new C2178371A7c(C2178371A7c.LJIIIZ, "HTTP/1.1"));
                arrayList.add(new C2178371A7c(C2178371A7c.LJIIIIZZ, C1292090jcS.LJFF(request.httpUrl())));
                arrayList.add(new C2178371A7c(C2178371A7c.LJI, request.httpUrl().LIZ));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int length2 = c1a7sHeaders2.LIZ.length / 2;
                for (int i3 = 0; i3 < length2; i3++) {
                    ByteString byteStringEncodeUtf82 = ByteString.encodeUtf8(c1a7sHeaders2.LIZIZ(i3).toLowerCase(Locale.US));
                    if (!LJ.contains(byteStringEncodeUtf82)) {
                        String strLIZLLL = c1a7sHeaders2.LIZLLL(i3);
                        if (linkedHashSet.add(byteStringEncodeUtf82)) {
                            arrayList.add(new C2178371A7c(byteStringEncodeUtf82, strLIZLLL));
                        } else {
                            int i4 = 0;
                            while (true) {
                                if (i4 >= arrayList.size()) {
                                    break;
                                }
                                if (((C2178371A7c) arrayList.get(i4)).LIZ.equals(byteStringEncodeUtf82)) {
                                    arrayList.set(i4, new C2178371A7c(byteStringEncodeUtf82, ((C2178371A7c) arrayList.get(i4)).LIZIZ.utf8() + (char) 0 + strLIZLLL));
                                    break;
                                }
                                i4++;
                            }
                        }
                    }
                }
            }
            C1A8G c1a8g = this.LIZIZ;
            boolean z = !zLIZIZ;
            synchronized (c1a8g.r) {
                synchronized (c1a8g) {
                    if (!c1a8g.h) {
                        i = c1a8g.g;
                        c1a8g.g = i + 2;
                        c1a8e = new C1A8E(i, c1a8g, z, false, arrayList);
                        if (c1a8e.LJII()) {
                            ((HashMap) c1a8g.d).put(Integer.valueOf(i), c1a8e);
                            c1a8g.LIZLLL(false);
                        }
                    } else {
                        throw new IOException("shutdown");
                    }
                }
                c1a8g.r.LJJI(i, z, arrayList, false);
            }
            if (!zLIZIZ) {
                c1a8g.r.flush();
            }
            this.LIZLLL = c1a8e;
            C1A8C c1a8c = c1a8e.LJIIIIZZ;
            long readTimeout = this.LIZJ.LIZ.getReadTimeout();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c1a8c.timeout(readTimeout, timeUnit);
            this.LIZLLL.LJIIIZ.timeout(this.LIZJ.LIZ.getWriteTimeout(), timeUnit);
            return;
        }
        throw new IllegalStateException();
    }

    public C1A7L(C1A76 c1a76, C1A8G c1a8g) {
        this.LIZ = c1a76;
        this.LIZIZ = c1a8g;
    }

    @Override // X.InterfaceC2178391A7e
    public final Sink LJFF(Request request, long j) {
        return this.LIZLLL.LJI();
    }
}
