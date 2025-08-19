package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0hny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1222350hny {
    @JvmStatic
    public static boolean LIZ(Context context) {
        String string;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            string = configuration.toString();
        } else {
            string = null;
        }
        if (string == null || !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "hw-magic-windows", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }
}
