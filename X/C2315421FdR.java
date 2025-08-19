package X;

import bytekn.foundation.io.file.ContentEncoding;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1FdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315421FdR {
    public static final String LIZIZ(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<this>");
        int length = strArr.length - 1;
        if (length == -1) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        int i = 0;
        while (true) {
            sb.append(strArr[i]);
            if (i == length) {
                sb.append(']');
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "builder.append(']').toString()");
                return string;
            }
            sb.append(", ");
            i++;
        }
    }

    public static final String LIZ(byte[] bArr, ContentEncoding contentEncoding) {
        Charset charset;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(contentEncoding, "contentEncoding");
        if (C2315721Fdv.LIZ[contentEncoding.ordinal()] == 1) {
            charset = Charsets.US_ASCII;
        } else {
            charset = Charsets.UTF_8;
        }
        return new String(bArr, charset);
    }
}
