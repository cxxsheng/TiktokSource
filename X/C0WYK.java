package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0WYK, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WYK extends C0WYL {

    @SerializedName("assets_eye")
    public C0WYJ LIZJ;

    public final C0WYJ LJFF() {
        return this.LIZJ;
    }

    public final C0WYK LJ() {
        ArrayList arrayList;
        C0WYK c0wyk = new C0WYK();
        c0wyk.LIZJ = this.LIZJ;
        c0wyk.LIZLLL(LIZIZ());
        List<C0WY6> listLIZ = LIZ();
        if (listLIZ != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(C0WY6.LIZ((C0WY6) it.next()));
            }
        } else {
            arrayList = null;
        }
        c0wyk.LIZJ(arrayList);
        return c0wyk;
    }
}
