package X;

import com.ss.android.ugc.aweme.cache.processor.factory.DisasterFactoryCreator;
import com.ss.android.ugc.aweme.cache.processor.factory.OutsideFactoryCreator;
import com.ss.android.ugc.aweme.cache.processor.factory.ScheduledFactoryCreator;
import com.ss.android.ugc.aweme.experiment.FeedCacheCenterEnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GE1, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GE1 {
    public static final List<InterfaceC2333021GDx> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.addAll(new ScheduledFactoryCreator().LIZ());
        arrayList.addAll(new DisasterFactoryCreator().LIZ());
        arrayList.addAll(new OutsideFactoryCreator().LIZ());
    }

    public static C1GE2 LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!((Boolean) FeedCacheCenterEnable.LIZ.getValue()).booleanValue()) {
            return new C1GE2(CollectionsKt__CollectionsKt.emptyList());
        }
        final List<InterfaceC2333021GDx> list = LIZ;
        return new C1GE2(new InterfaceC2333021GDx(list) { // from class: X.1GDz
            public final List<InterfaceC2333021GDx> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(list, "factories");
                this.LIZ = list;
            }

            @Override // X.InterfaceC2333021GDx
            public final <C, D> List<C1GE3<C, D>> create(String tag2) {
                int iLIZ;
                InterfaceC2333031GDy interfaceC2333031GDy;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Object obj : this.LIZ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    InterfaceC2333021GDx interfaceC2333021GDx = (InterfaceC2333021GDx) obj;
                    List<C1GE3<C, D>> listCreate = interfaceC2333021GDx.create(tag2);
                    if (listCreate != null) {
                        if ((interfaceC2333021GDx instanceof InterfaceC2333031GDy) && (interfaceC2333031GDy = (InterfaceC2333031GDy) interfaceC2333021GDx) != null) {
                            iLIZ = interfaceC2333031GDy.LIZ(tag2);
                            if (-100 > iLIZ || iLIZ >= 101) {
                                "priority must in -100..100".toString();
                                throw new IllegalArgumentException("priority must in -100..100");
                            }
                        } else {
                            iLIZ = 0;
                        }
                        arrayList.add(new C1GE0(listCreate, iLIZ, i));
                    }
                    i = i2;
                }
                CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((C1GE0) it.next()).a);
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2;
                }
                "not found processors".toString();
                throw new IllegalArgumentException("not found processors");
            }
        }.create(tag));
    }
}
