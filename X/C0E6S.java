package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0E6S, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E6S {
    public static final Long LIZ(String str) {
        Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null));
        if (objLastOrNull != null) {
            return C02GR.LJ(objLastOrNull);
        }
        return null;
    }
}
