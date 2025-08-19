package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277981DzF {
    public static String LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = "E_Commerce".toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return lowerCase;
            }
            if (num.intValue() == 2) {
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                String lowerCase2 = "Accompany".toLowerCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return lowerCase2;
            }
            if (num.intValue() == 3) {
                Locale ROOT3 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT3, "ROOT");
                String lowerCase3 = "Local_Service".toLowerCase(ROOT3);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                return lowerCase3;
            }
            if (num.intValue() == 4) {
                return MiPushMessage.KEY_TOPIC;
            }
            if (num.intValue() == 5) {
                return "play_script";
            }
            if (num.intValue() == 6) {
                return "virtual";
            }
            return "";
        }
        return "";
    }
}
