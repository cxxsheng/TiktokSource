package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425250GfA {

    @SerializedName("contents")
    public List<C0L7S> LIZ = new ArrayList();
    public Boolean LIZIZ;
    public Boolean LIZJ;
    public Boolean LIZLLL;
    public int LJ;

    public final List<C0L7S> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        List<C0L7S> list = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0L7S) it.next()).LIZ);
        }
        return arrayList;
    }

    public final void LIZJ(List<C0L7S> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZ = list;
    }
}
