package X;

import com.ss.android.ugc.aweme.activitytab.data.TimeRes;
import com.ss.android.ugc.aweme.activitytab.title.DataValidFilter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18CA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18CA {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <E extends TimeRes> List<E> LIZ(List<? extends E> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (!((Boolean) DataValidFilter.LIZ.getValue()).booleanValue()) {
            return list;
        }
        List<TimeRes> listReversed = CollectionsKt___CollectionsKt.reversed(list);
        for (TimeRes timeRes : listReversed) {
            for (TimeRes timeRes2 : listReversed) {
                if (timeRes2.isValid() && timeRes.isValid() && timeRes.hasCoincidenceWithMe(timeRes2)) {
                    timeRes2.setValid(false);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listReversed) {
            if (((TimeRes) obj).isValid()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.reversed(arrayList);
    }
}
