package X;

import com.bytedance.multi.rpc.annotation.ContentType;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okio.Buffer;
import okio.Source;

/* renamed from: X.1GFO, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GFO {
    public static final byte[] LIZ(Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        new Buffer();
        Buffer buffer = new Buffer();
        Buffer buffer2 = new Buffer();
        while (true) {
            long j = source.read(buffer2, 8192L);
            if (j != -1) {
                buffer.write(buffer2, j);
            } else {
                buffer.flush();
                byte[] byteArray = buffer.readByteArray();
                source.close();
                buffer2.close();
                buffer.close();
                return byteArray;
            }
        }
    }

    public static final ContentType LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "application/json", false, 2, (Object) null)) {
            return ContentType.JSON;
        }
        String lowerCase2 = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "application/x-protobuf", false, 2, (Object) null)) {
            return ContentType.PB;
        }
        String lowerCase3 = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) "application/x-www-form-urlencoded", false, 2, (Object) null)) {
            return ContentType.FORM;
        }
        return ContentType.UNKNOWN;
    }
}
