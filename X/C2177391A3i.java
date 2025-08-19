package X;

import com.bytedance.security.Sword.Sword;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1A3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177391A3i {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArrClientUnpackedBase64 = Sword.clientUnpackedBase64(data);
        Intrinsics.checkNotNull(bArrClientUnpackedBase64);
        return new String(bArrClientUnpackedBase64, Charsets.UTF_8);
    }

    public static String LIZIZ(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bytes = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strClientPackedBase64 = Sword.clientPackedBase64(bytes, bytes.length);
        Intrinsics.checkNotNullExpressionValue(strClientPackedBase64, "clientPackedBase64(...)");
        return strClientPackedBase64;
    }
}
