package X;

import bytekn.foundation.io.file.ContentEncoding;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1FdQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315411FdQ {
    public static final byte[] LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final String LIZIZ(byte[] bArr, int i, int i2, ContentEncoding contentEncoding) {
        Charset charset;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(contentEncoding, "contentEncoding");
        if (C2315651Fdo.LIZ[contentEncoding.ordinal()] == 1) {
            charset = Charsets.US_ASCII;
        } else {
            charset = Charsets.UTF_8;
        }
        return new String(bArr, i, i2, charset);
    }
}
