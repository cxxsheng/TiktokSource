package X;

import com.bytedance.contactsKit.internal.db.ContactsDao;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10v1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19441210v1 {
    public static final C19441210v1 LIZIZ = new C19441210v1();
    public static final ConcurrentHashMap<String, ContactsDao> LIZ = new ConcurrentHashMap<>();

    public final synchronized void LIZ() {
        ConcurrentHashMap<String, ContactsDao> concurrentHashMap = LIZ;
        Collection<ContactsDao> collectionValues = concurrentHashMap.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "dbMap.values");
        List list = CollectionsKt___CollectionsKt.toList(collectionValues);
        concurrentHashMap.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ContactsDao) it.next()).close();
        }
    }
}
