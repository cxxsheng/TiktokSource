package X;

import Y.AComparatorS95S0000000_45;
import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.Cache;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Response;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;

/* renamed from: X.1A7H, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7H {
    public final String LIZ;
    public final C1A7S LIZIZ;
    public final String LIZJ;
    public final Protocol LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final C1A7S LJI;
    public final C1A15 LJII;

    public static List LIZ(BufferedSource bufferedSource) throws IOException, CertificateException {
        int i = Cache.readInt(bufferedSource);
        if (i == -1) {
            return Collections.emptyList();
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                String utf8LineStrict = bufferedSource.readUtf8LineStrict();
                Buffer buffer = new Buffer();
                buffer.write(ByteString.decodeBase64(utf8LineStrict));
                arrayList.add(certificateFactory.generateCertificate(buffer.inputStream()));
            }
            return arrayList;
        } catch (CertificateException e) {
            throw new IOException(e.getMessage());
        }
    }

    public C1A7H(Response response) {
        C1A7S c1a7s;
        this.LIZ = response.request().urlString();
        AComparatorS95S0000000_45 aComparatorS95S0000000_45 = C1A7C.LIZ;
        C1A7S c1a7sHeaders = response.networkResponse().request().headers();
        Set<String> setLJ = C1A7C.LJ(response.headers());
        if (setLJ.isEmpty()) {
            c1a7s = new C1A7S(new C1A7O());
        } else {
            C1A7O c1a7o = new C1A7O();
            int length = c1a7sHeaders.LIZ.length / 2;
            for (int i = 0; i < length; i++) {
                String strLIZIZ = c1a7sHeaders.LIZIZ(i);
                if (setLJ.contains(strLIZIZ)) {
                    c1a7o.LIZ(strLIZIZ, c1a7sHeaders.LIZLLL(i));
                }
            }
            c1a7s = new C1A7S(c1a7o);
        }
        this.LIZIZ = c1a7s;
        this.LIZJ = response.request().method();
        this.LIZLLL = response.protocol();
        this.LJ = response.code();
        this.LJFF = response.message();
        this.LJI = response.headers();
        this.LJII = response.handshake();
    }

    public final void LIZJ(C1A7R c1a7r) throws IOException {
        BufferedSink bufferedSinkBuffer = Okio.buffer(c1a7r.LIZJ(0));
        bufferedSinkBuffer.writeUtf8(this.LIZ);
        bufferedSinkBuffer.writeByte(10);
        bufferedSinkBuffer.writeUtf8(this.LIZJ);
        bufferedSinkBuffer.writeByte(10);
        bufferedSinkBuffer.writeDecimalLong(this.LIZIZ.LIZ.length / 2);
        bufferedSinkBuffer.writeByte(10);
        int length = this.LIZIZ.LIZ.length / 2;
        for (int i = 0; i < length; i++) {
            bufferedSinkBuffer.writeUtf8(this.LIZIZ.LIZIZ(i));
            bufferedSinkBuffer.writeUtf8(": ");
            bufferedSinkBuffer.writeUtf8(this.LIZIZ.LIZLLL(i));
            bufferedSinkBuffer.writeByte(10);
        }
        bufferedSinkBuffer.writeUtf8(new C1A7T(this.LIZLLL, this.LJ, this.LJFF).toString());
        bufferedSinkBuffer.writeByte(10);
        bufferedSinkBuffer.writeDecimalLong(this.LJI.LIZ.length / 2);
        bufferedSinkBuffer.writeByte(10);
        int length2 = this.LJI.LIZ.length / 2;
        for (int i2 = 0; i2 < length2; i2++) {
            bufferedSinkBuffer.writeUtf8(this.LJI.LIZIZ(i2));
            bufferedSinkBuffer.writeUtf8(": ");
            bufferedSinkBuffer.writeUtf8(this.LJI.LIZLLL(i2));
            bufferedSinkBuffer.writeByte(10);
        }
        if (this.LIZ.startsWith("https://")) {
            bufferedSinkBuffer.writeByte(10);
            bufferedSinkBuffer.writeUtf8(this.LJII.LIZ);
            bufferedSinkBuffer.writeByte(10);
            LIZIZ(bufferedSinkBuffer, this.LJII.LIZIZ);
            LIZIZ(bufferedSinkBuffer, this.LJII.LIZJ);
        }
        bufferedSinkBuffer.close();
    }

    public C1A7H(Source source) {
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(source);
            this.LIZ = bufferedSourceBuffer.readUtf8LineStrict();
            this.LIZJ = bufferedSourceBuffer.readUtf8LineStrict();
            C1A7O c1a7o = new C1A7O();
            int i = Cache.readInt(bufferedSourceBuffer);
            for (int i2 = 0; i2 < i; i2++) {
                c1a7o.LIZIZ(bufferedSourceBuffer.readUtf8LineStrict());
            }
            this.LIZIZ = new C1A7S(c1a7o);
            C1A7T c1a7tLIZ = C1A7T.LIZ(bufferedSourceBuffer.readUtf8LineStrict());
            this.LIZLLL = c1a7tLIZ.LIZ;
            this.LJ = c1a7tLIZ.LIZIZ;
            this.LJFF = c1a7tLIZ.LIZJ;
            C1A7O c1a7o2 = new C1A7O();
            int i3 = Cache.readInt(bufferedSourceBuffer);
            for (int i4 = 0; i4 < i3; i4++) {
                c1a7o2.LIZIZ(bufferedSourceBuffer.readUtf8LineStrict());
            }
            this.LJI = new C1A7S(c1a7o2);
            if (this.LIZ.startsWith("https://")) {
                String utf8LineStrict = bufferedSourceBuffer.readUtf8LineStrict();
                if (utf8LineStrict.length() <= 0) {
                    String utf8LineStrict2 = bufferedSourceBuffer.readUtf8LineStrict();
                    List listLIZ = LIZ(bufferedSourceBuffer);
                    List listLIZ2 = LIZ(bufferedSourceBuffer);
                    if (utf8LineStrict2 != null) {
                        this.LJII = new C1A15(utf8LineStrict2, C1292090jcS.LJI(listLIZ), C1292090jcS.LJI(listLIZ2));
                    } else {
                        throw new IllegalArgumentException("cipherSuite == null");
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("expected \"\" but was \"");
                    sb.append(utf8LineStrict);
                    sb.append("\"");
                    throw new IOException(StringBuilderCache.release(sb));
                }
            } else {
                this.LJII = null;
            }
        } finally {
            source.close();
        }
    }

    public static void LIZIZ(BufferedSink bufferedSink, List list) throws IOException {
        try {
            bufferedSink.writeDecimalLong(list.size());
            bufferedSink.writeByte(10);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                bufferedSink.writeUtf8(ByteString.of(((Certificate) list.get(i)).getEncoded()).base64());
                bufferedSink.writeByte(10);
            }
        } catch (CertificateEncodingException e) {
            throw new IOException(e.getMessage());
        }
    }
}
