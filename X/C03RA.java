package X;

import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.03RA, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03RA {
    public static final boolean LIZ(Intent intent, String key, boolean z) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String stringExtra = intent.getStringExtra(key);
        if (stringExtra != null) {
            if (StringsKt__StringsJVMKt.equals("true", stringExtra, true) || Intrinsics.areEqual(ProfileManager.VERSION, stringExtra)) {
                return true;
            }
            return false;
        }
        return z;
    }
}
