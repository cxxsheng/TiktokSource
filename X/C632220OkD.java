package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C632220OkD {
    public static final ConcurrentHashMap<Integer, List<Function1<Integer, AbstractC632190OkA<?>>>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, Integer> LIZIZ = new ConcurrentHashMap<>();

    static {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public static List LIZ(int i) {
        List<Function1<Integer, AbstractC632190OkA<?>>> list = LIZ.get(Integer.valueOf(i));
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Object objInvoke = ((Function1) it.next()).invoke(0);
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.common.Result.Instance<*>");
                arrayList.add(((C632210OkC) objInvoke).LIZ);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
