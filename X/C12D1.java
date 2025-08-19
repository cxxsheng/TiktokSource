package X;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.12D1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12D1<T> {
    public List<? extends T> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public final void LIZ(T t2) {
        List<? extends T> listPlus;
        if (this.LIZ.isEmpty()) {
            listPlus = CollectionsKt__CollectionsJVMKt.listOf(t2);
        } else {
            listPlus = CollectionsKt___CollectionsKt.plus((Collection) this.LIZ, (Object) t2);
        }
        this.LIZ = listPlus;
    }
}
