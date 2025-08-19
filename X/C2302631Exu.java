package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.impl.paramcheck.checker.BcmCheckErrorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.1Exu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302631Exu implements InterfaceC2302571Exo {
    public static Set<String> LIZ = SetsKt__SetsKt.emptySet();

    @Override // X.InterfaceC2302571Exo
    public final List<C2302601Exr> LIZ(InterfaceC2302561Exn interfaceC2302561Exn, C2302581Exp c2302581Exp, boolean z) {
        BcmParams bcmParams = interfaceC2302561Exn.getBcmParams();
        if (bcmParams != null) {
            List<C2302721Ey3> list = c2302581Exp.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C2302721Ey3) it.next()).LIZIZ());
            }
            Set<String> setKeySet = bcmParams.toMap().keySet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : setKeySet) {
                if (LIZ.contains(obj) && !arrayList.contains(obj)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(C2302651Exw.LIZ((String) it2.next(), BcmCheckErrorType.UNNEEDED_PARAM, null, null));
            }
            return arrayList3;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
