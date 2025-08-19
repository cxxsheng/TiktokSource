package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0CuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332800CuR {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        List listSplit$default;
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"·"}, false, 0, 6, (Object) null)) != null) {
            return (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
        }
        return null;
    }
}
