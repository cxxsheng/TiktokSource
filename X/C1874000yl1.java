package X;

import android.view.animation.PathInterpolator;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874000yl1 {
    public static final PathInterpolator LIZ(String str) {
        PathInterpolator pathInterpolator = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        if (str != null) {
            if (Intrinsics.areEqual(str, "linear")) {
                return new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f);
            }
            if (Intrinsics.areEqual(str, "ease")) {
                return pathInterpolator;
            }
            if (Intrinsics.areEqual(str, "ease-in")) {
                return new PathInterpolator(0.42f, 0.0f, 1.0f, 1.0f);
            }
            if (Intrinsics.areEqual(str, "ease-out")) {
                return new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f);
            }
            if (Intrinsics.areEqual(str, "ease-in-out")) {
                return new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f);
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(StringsKt__StringsKt.trim((CharSequence) str).toString(), "cubic-bezier", false, 2, null)) {
                return pathInterpolator;
            }
            String strSubstring = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, '(', 0, false, 6, (Object) null) + 1, StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ')', 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            Double dLIZ = C0IOD.LIZ((String) listSplit$default.get(0));
            Double dLIZ2 = C0IOD.LIZ((String) listSplit$default.get(1));
            Double dLIZ3 = C0IOD.LIZ((String) listSplit$default.get(2));
            Double dLIZ4 = C0IOD.LIZ((String) listSplit$default.get(3));
            if (dLIZ == null || dLIZ2 == null || dLIZ3 == null || dLIZ4 == null) {
                return pathInterpolator;
            }
            return new PathInterpolator((float) dLIZ.doubleValue(), (float) dLIZ2.doubleValue(), (float) dLIZ3.doubleValue(), (float) dLIZ4.doubleValue());
        }
        return pathInterpolator;
    }
}
