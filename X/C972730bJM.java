package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bJM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972730bJM {
    public static C972740bJN LIZ(String version) {
        int iIntValue;
        int iIntValue2;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Intrinsics.checkNotNullParameter(version, "version");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) version, new String[]{"."}, false, 0, 6, (Object) null);
        int iIntValue3 = 0;
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
        if (str != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull3.intValue();
        } else {
            iIntValue = 0;
        }
        String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
        if (str2 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
            iIntValue2 = intOrNull2.intValue();
        } else {
            iIntValue2 = 0;
        }
        String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 2);
        if (str3 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
            iIntValue3 = intOrNull.intValue();
        }
        return new C972740bJN(iIntValue, iIntValue2, iIntValue3);
    }
}
