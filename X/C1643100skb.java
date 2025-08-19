package X;

import android.util.Base64;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0skb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643100skb {
    public static final /* synthetic */ int LIZ = 0;

    public static byte[] LIZ(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        byte[] bArrDecode = Base64.decode(input, 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(input, Base64.DEFAULT)");
        return bArrDecode;
    }
}
