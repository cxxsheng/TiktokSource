package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D0y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253211D0y {
    public static C1D11 LIZIZ(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString("bundle_key_social_tab_config")) != null) {
            return C2253201D0x.f.remove(string);
        }
        return null;
    }

    public static C2253201D0x LIZJ(String key, C1D11 config) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(config, "config");
        C2253201D0x c2253201D0x = new C2253201D0x();
        Bundle bundle = new Bundle();
        LIZ(bundle, key, config);
        c2253201D0x.setArguments(bundle);
        return c2253201D0x;
    }

    public static void LIZ(Bundle arguments, String key, C1D11 config) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(config, "config");
        C2253201D0x.f.put(key, config);
        arguments.putString("bundle_key_social_tab_config", key);
    }
}
