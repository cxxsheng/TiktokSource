package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01Yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C394401Yl {
    @JvmStatic
    public static final int LIZ(String version1) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(version1, "version1");
        if (version1.length() != 0 && "6.1.3".length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) version1, new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) "6.1.3", new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2, 10));
            Iterator it2 = listSplit$default2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
            }
            int iMax = Math.max(arrayList.size(), arrayList2.size());
            for (int i = 0; i < iMax; i++) {
                if (i < arrayList.size()) {
                    iIntValue = ((Number) arrayList.get(i)).intValue();
                } else {
                    iIntValue = 0;
                }
                if (i < arrayList2.size()) {
                    iIntValue2 = ((Number) arrayList2.get(i)).intValue();
                } else {
                    iIntValue2 = 0;
                }
                if (iIntValue < iIntValue2) {
                    return -1;
                }
                if (iIntValue > iIntValue2) {
                    return 1;
                }
            }
        }
        return 0;
    }
}
