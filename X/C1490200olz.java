package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0olz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490200olz {
    public static void LIZ(Bundle bundle, String key, String str) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            bundle.putString(key, str);
        }
    }
}
