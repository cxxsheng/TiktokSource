package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import okio.ByteString;

/* renamed from: X.0jcR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292080jcR {
    public static String LIZ(String str, String str2) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str2);
            String strBase64 = ByteString.of(StringBuilderCache.release(sb).getBytes("ISO-8859-1")).base64();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Basic ");
            sb2.append(strBase64);
            return StringBuilderCache.release(sb2);
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }
}
