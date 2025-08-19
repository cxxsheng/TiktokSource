package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import okio.ByteString;

/* renamed from: X.1ILI, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ILI {
    public static final C2178371A7c[] LIZ;
    public static final Map<ByteString, Integer> LIZIZ;

    static {
        int i = 0;
        ByteString byteString = C2178371A7c.LJ;
        ByteString byteString2 = C2178371A7c.LJFF;
        ByteString byteString3 = C2178371A7c.LJI;
        ByteString byteString4 = C2178371A7c.LIZLLL;
        C2178371A7c[] c2178371A7cArr = {new C2178371A7c(C2178371A7c.LJII, ""), new C2178371A7c(byteString, "GET"), new C2178371A7c(byteString, "POST"), new C2178371A7c(byteString2, "/"), new C2178371A7c(byteString2, "/index.html"), new C2178371A7c(byteString3, "http"), new C2178371A7c(byteString3, "https"), new C2178371A7c(byteString4, "200"), new C2178371A7c(byteString4, "204"), new C2178371A7c(byteString4, "206"), new C2178371A7c(byteString4, "304"), new C2178371A7c(byteString4, "400"), new C2178371A7c(byteString4, "404"), new C2178371A7c(byteString4, "500"), new C2178371A7c("accept-charset", ""), new C2178371A7c("accept-encoding", "gzip, deflate"), new C2178371A7c("accept-language", ""), new C2178371A7c("accept-ranges", ""), new C2178371A7c("accept", ""), new C2178371A7c("access-control-allow-origin", ""), new C2178371A7c("age", ""), new C2178371A7c("allow", ""), new C2178371A7c("authorization", ""), new C2178371A7c("cache-control", ""), new C2178371A7c("content-disposition", ""), new C2178371A7c("content-encoding", ""), new C2178371A7c("content-language", ""), new C2178371A7c("content-length", ""), new C2178371A7c("content-location", ""), new C2178371A7c("content-range", ""), new C2178371A7c("content-type", ""), new C2178371A7c("cookie", ""), new C2178371A7c("date", ""), new C2178371A7c("etag", ""), new C2178371A7c("expect", ""), new C2178371A7c("expires", ""), new C2178371A7c("from", ""), new C2178371A7c("host", ""), new C2178371A7c("if-match", ""), new C2178371A7c("if-modified-since", ""), new C2178371A7c("if-none-match", ""), new C2178371A7c("if-range", ""), new C2178371A7c("if-unmodified-since", ""), new C2178371A7c("last-modified", ""), new C2178371A7c("link", ""), new C2178371A7c("location", ""), new C2178371A7c("max-forwards", ""), new C2178371A7c("proxy-authenticate", ""), new C2178371A7c("proxy-authorization", ""), new C2178371A7c("range", ""), new C2178371A7c("referer", ""), new C2178371A7c("refresh", ""), new C2178371A7c("retry-after", ""), new C2178371A7c("server", ""), new C2178371A7c("set-cookie", ""), new C2178371A7c("strict-transport-security", ""), new C2178371A7c("transfer-encoding", ""), new C2178371A7c("user-agent", ""), new C2178371A7c("vary", ""), new C2178371A7c("via", ""), new C2178371A7c("www-authenticate", "")};
        LIZ = c2178371A7cArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(c2178371A7cArr.length);
        while (true) {
            C2178371A7c[] c2178371A7cArr2 = LIZ;
            if (i < c2178371A7cArr2.length) {
                if (!linkedHashMap.containsKey(c2178371A7cArr2[i].LIZ)) {
                    linkedHashMap.put(c2178371A7cArr2[i].LIZ, Integer.valueOf(i));
                }
                i++;
            } else {
                LIZIZ = Collections.unmodifiableMap(linkedHashMap);
                return;
            }
        }
    }

    public static void LIZ(ByteString byteString) throws IOException {
        int size = byteString.size();
        for (int i = 0; i < size; i++) {
            byte b = byteString.getByte(i);
            if (b >= 65 && b <= 90) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PROTOCOL_ERROR response malformed: mixed case name: ");
                sb.append(byteString.utf8());
                throw new IOException(StringBuilderCache.release(sb));
            }
        }
    }
}
