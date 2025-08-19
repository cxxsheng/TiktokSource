package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01Ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C394501Ym {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String compareVersion, List appVersion) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(compareVersion, "compareVersion");
        int i = 0;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) compareVersion, new String[]{"."}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next()));
        }
        if (appVersion.size() != 3 || arrayList.size() != 3) {
            return -2;
        }
        do {
            Integer num = (Integer) appVersion.get(i);
            Integer num2 = (Integer) arrayList.get(i);
            if (num == null || num2 == null) {
                return -2;
            }
            if (num.intValue() < num2.intValue()) {
                return -1;
            }
            if (num.intValue() > num2.intValue()) {
                return 1;
            }
            i++;
        } while (i < 3);
        return 0;
    }
}
