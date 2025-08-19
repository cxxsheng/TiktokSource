package X;

import com.bytedance.common.utility.DigestUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17y9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21244217y9 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        String strMd5Hex = DigestUtils.md5Hex(str);
        Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
        return strMd5Hex;
    }
}
