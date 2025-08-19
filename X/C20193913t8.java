package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13t8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20193913t8 {
    public static final List LIZIZ(int i, List list, boolean z) {
        InterfaceC2178808Yt c20140813kZ;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (z && C1699130uCy.LJIILIIL(aweme)) {
                c20140813kZ = new ListenFeedCompilationItem(0, i, aweme);
            } else {
                c20140813kZ = new C20140813kZ(0, i, aweme);
            }
            arrayList.add(c20140813kZ);
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static C20140813kZ LIZ(Aweme aweme, int i, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        if (aweme == null) {
            return null;
        }
        if (C1699130uCy.LIZJ() && z && C1699130uCy.LJIILIIL(aweme)) {
            return new ListenFeedCompilationItem(i, 0, aweme);
        }
        return new C20140813kZ(i, 0, aweme);
    }
}
