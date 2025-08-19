package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01cW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C414101cW {
    public final HashSet<String> LIZ = new HashSet<>();
    public final HashSet<String> LIZIZ = new HashSet<>();
    public final List<String> LIZJ = new ArrayList();

    public final void onPlayEvent(String str) {
        if (str == null) {
            return;
        }
        this.LIZ.add(str);
        if (this.LIZIZ.contains(str)) {
            ((ArrayList) this.LIZJ).add(str);
        }
    }

    public final void LIZ(List<? extends Aweme> itemList, boolean z) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        if (z) {
            this.LIZIZ.clear();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : itemList) {
            if (((Aweme) obj).getAid() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String aid = ((Aweme) it.next()).getAid();
            Intrinsics.checkNotNull(aid);
            arrayList2.add(aid);
        }
        this.LIZIZ.addAll(arrayList2);
    }
}
