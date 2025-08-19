package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.02xU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C798902xU {
    public static final List<Aweme> LIZ(List<? extends Aweme> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Aweme) it.next()).m838clone());
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
