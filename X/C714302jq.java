package X;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C714302jq {
    public static JsonObject LIZJ;
    public static final C714302jq LIZLLL = new C714302jq();
    public static final ArrayList<AbstractC714502js> LIZ = new ArrayList<>();
    public static final ArrayList<InterfaceC714602jt> LIZIZ = new ArrayList<>();

    public final synchronized void LIZ(AbstractC714502js abstractC714502js) {
        ArrayList<AbstractC714502js> arrayList = LIZ;
        if (!arrayList.contains(abstractC714502js)) {
            arrayList.add(abstractC714502js);
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator<T>() { // from class: X.02jr
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbstractC714502js) t3).LIZ()), Integer.valueOf(((AbstractC714502js) t2).LIZ()));
                    }
                });
            }
        }
    }

    public final synchronized void LIZIZ(AbstractC714502js abstractC714502js) {
        ArrayList<AbstractC714502js> arrayList = LIZ;
        if (arrayList.contains(abstractC714502js)) {
            Iterator<AbstractC714502js> it = arrayList.iterator();
            while (it.hasNext()) {
                JsonObject jsonObject = it.next().LIZ;
                if (jsonObject != null && (!Intrinsics.areEqual(jsonObject, LIZJ))) {
                    LIZJ = jsonObject;
                    Iterator<InterfaceC714602jt> it2 = LIZIZ.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZ(jsonObject);
                    }
                    return;
                }
            }
        }
    }
}
