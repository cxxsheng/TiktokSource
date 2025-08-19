package X;

import com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GJY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GJY {
    public static final C0GJT LIZ(C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IDraftRestorerProvider.LIZ.getClass();
        List<IDraftRestorerProvider> value = IDraftRestorerProvider.Companion.LIZIZ.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (((IDraftRestorerProvider) obj).LIZIZ(params)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            C0GFS c0gfs = C0GFS.LIZIZ;
            StringBuilder sb = new StringBuilder("invalid draft for restorer ");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((IDraftRestorerProvider) it.next()).scene());
            }
            sb.append(arrayList2);
            C1G59.LJI(c0gfs, sb.toString());
            throw new IllegalStateException("invalid draft for restorer");
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        C0GJT c0gjtLIZ = ((IDraftRestorerProvider) arrayList.get(0)).LIZ(params);
        if (!c0gjtLIZ.LIZ()) {
            return null;
        }
        return c0gjtLIZ;
    }
}
