package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449170nho {
    public static void LIZ(String key, Map settings, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(key, "key");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        settings.put(key, str);
    }
}
