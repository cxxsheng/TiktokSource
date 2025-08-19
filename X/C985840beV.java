package X;

import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0beV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985840beV {
    public static String LIZ(String card_type) {
        Intrinsics.checkNotNullParameter(card_type, "card_type");
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) card_type, new String[]{"#"}, false, 0, 6, (Object) null), 1);
        if (str == null) {
            return "";
        }
        return str;
    }

    public static String LIZIZ(String card_type) {
        Intrinsics.checkNotNullParameter(card_type, "card_type");
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) card_type, new String[]{"#"}, false, 0, 6, (Object) null));
        if (str == null) {
            return "";
        }
        return str;
    }
}
