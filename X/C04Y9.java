package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Y9, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04Y9 {
    public static final void LIZ(int i, String key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!bundle.containsKey(key)) {
            bundle.putInt(key, i);
        }
    }

    public static final void LIZIZ(Bundle bundle, String key, String str) {
        String string;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            return;
        }
        if (!bundle.containsKey(key) || (string = bundle.getString(key)) == null || string.length() == 0) {
            bundle.putString(key, str);
        }
    }
}
