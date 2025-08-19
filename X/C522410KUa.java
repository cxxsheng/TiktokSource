package X;

import android.util.Base64;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0KUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C522410KUa {
    public static final long LJ(String str) {
        Long longOrNull;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            return longOrNull.longValue();
        }
        return -1L;
    }

    public static final String LIZ(String str) {
        byte[] bytes;
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            if (str != null) {
                bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = null;
            }
            String strEncodeToString = Base64.encodeToString(bytes, 0);
            Intrinsics.checkNotNull(strEncodeToString);
            return strEncodeToString;
        }
        return "";
    }

    public static final int LIZIZ(int i, String str) {
        Integer intOrNull;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return i;
    }

    public static final long LIZLLL(long j, String str) {
        Long longOrNull;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            return longOrNull.longValue();
        }
        return j;
    }
}
