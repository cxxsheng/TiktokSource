package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.030e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C8149030e implements InterfaceC885603Rj {
    public List<String> LIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC885603Rj
    public final List<String> getScenes() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("entertainment");
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
