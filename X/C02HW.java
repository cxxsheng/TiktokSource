package X;

import com.bytedance.squirtle.security.logbook.tessa.data.RouterTessaUsage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02HW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HW {
    public static RouterTessaUsage LIZ(String str) {
        RouterTessaUsage routerTessaUsage = new RouterTessaUsage();
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
        }
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = new CopyOnWriteArrayList<>(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        while (copyOnWriteArrayList.size() < 8) {
            copyOnWriteArrayList.add(0L);
        }
        routerTessaUsage.LIZ = copyOnWriteArrayList;
        return routerTessaUsage;
    }
}
