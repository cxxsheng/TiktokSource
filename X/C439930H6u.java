package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439930H6u {
    public static final Boolean LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        boolean zAreEqual = true;
        if (obj instanceof String) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = ((String) obj).toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!Intrinsics.areEqual(lowerCase, "true")) {
                zAreEqual = Intrinsics.areEqual(lowerCase, ProfileManager.VERSION);
            }
            return Boolean.valueOf(zAreEqual);
        }
        if (obj instanceof Number) {
            return Boolean.valueOf(Intrinsics.areEqual(obj, (Object) 1));
        }
        return null;
    }
}
