package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0P0F, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P0F {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"rtc", "client", "mix", "interact"});

    public static boolean LIZ(String str) {
        for (String str2 : LIZ) {
            if (str != null) {
                String lowerCase = str.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str2, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }
}
