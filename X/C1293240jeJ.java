package X;

import com.bytedance.retrofit2.mime.DigestUtil;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jeJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293240jeJ {
    public static final Charset LIZ = Charset.forName("UTF-8");

    public static String LIZ(String str) {
        byte[] bytes;
        if (str != null) {
            Charset charsets = LIZ;
            Intrinsics.checkNotNullExpressionValue(charsets, "charsets");
            bytes = str.getBytes(charsets);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        return DigestUtil.md5Hex(bytes);
    }
}
