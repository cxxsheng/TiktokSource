package X;

import android.os.Bundle;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0elo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105690elo {
    public static final C1105700elp LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("activity_id");
        if (string == null) {
            string = null;
        }
        String string2 = bundle.getString(MiPushMessage.KEY_TOPIC);
        if (string2 == null) {
            string2 = null;
        }
        String string3 = bundle.getString("task_token");
        if (string3 == null) {
            string3 = null;
        }
        if (string == null || StringsKt__StringsKt.isBlank(string) || string2 == null || StringsKt__StringsKt.isBlank(string2) || string3 == null || StringsKt__StringsKt.isBlank(string3)) {
            return null;
        }
        return new C1105700elp(string, string2, string3);
    }
}
