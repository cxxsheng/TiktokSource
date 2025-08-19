package X;

import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0HPG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPG {
    public static final String LIZ(String uriComponent) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(uriComponent, "uriComponent");
        String strEncode = URLEncoder.encode(uriComponent, StandardCharsets.UTF_8.name());
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(uriComponent, Sta…ardCharsets.UTF_8.name())");
        return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null), "*", "%2A", false, 4, (Object) null), "%7E", Constants.WAVE_SEPARATOR, false, 4, (Object) null);
    }
}
