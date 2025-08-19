package X;

import android.os.Bundle;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0R6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694720R6t {
    @JvmStatic
    public static final void LIZ(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.remove("android:fragments");
        bundle.remove("android:support:fragments");
        Bundle bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        if (bundle2 != null) {
            bundle2.remove("android:support:fragments");
        }
    }
}
