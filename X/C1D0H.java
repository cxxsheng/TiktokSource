package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D0H, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D0H {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(C1D0J c1d0j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1d0j.getTag());
        sb.append(':');
        sb.append(c1d0j.LIZIZ());
        return StringBuilderCache.release(sb);
    }

    public static List LIZ(List list) {
        C1D0F c1d0f;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Calendar calendar = Calendar.getInstance();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MIN_VALUE;
        while (it.hasNext()) {
            C1D0C c1d0c = (C1D0C) it.next();
            calendar.setTimeInMillis(c1d0c.LIZ());
            int i3 = calendar.get(1);
            int i4 = calendar.get(2);
            if (i3 != i && (!arrayList.isEmpty())) {
                arrayList.add(new C1D0K(i3));
            }
            List otherList = CollectionsKt__CollectionsKt.mutableListOf(c1d0c);
            if (i3 == i && i4 == i2) {
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (listIterator.hasPrevious()) {
                    Object objPrevious = listIterator.previous();
                    if (objPrevious instanceof C1D0F) {
                        if ((objPrevious instanceof C1D0F) && (c1d0f = (C1D0F) objPrevious) != null) {
                            Intrinsics.checkNotNullParameter(otherList, "otherList");
                            c1d0f.LIZ.addAll(otherList);
                        }
                    }
                }
                throw new NoSuchElementException("List contains no element matching the predicate.");
            }
            arrayList.add(new C1D0F(c1d0c.LIZ(), otherList));
            i = i3;
            i2 = i4;
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS407S0000000_48.get$arr$(159), 31, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedListToSectionList, feeds:");
        sb.append(list.size());
        sb.append(", sectionList:[");
        sb.append(strJoinToString$default);
        sb.append(']');
        C2253271D1e.LJ("post_data", StringBuilderCache.release(sb));
        return arrayList;
    }
}
