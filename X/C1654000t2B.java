package X;

import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t2B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1654000t2B {
    @JvmStatic
    public static void LIZIZ(QUIModule rootModule, List modules, List buildSubModuleListeners) {
        Intrinsics.checkNotNullParameter(rootModule, "rootModule");
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(buildSubModuleListeners, "buildSubModuleListeners");
        C1654010t2C c1654010t2C = new C1654010t2C();
        c1654010t2C.LIZ = modules;
        Iterator it = buildSubModuleListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC1653790t1q) it.next()).LIZIZ(rootModule, modules);
        }
        List<QUIModule> list = c1654010t2C.LIZ;
        if (list != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) new ALambdaS917S0100000_33(c1654010t2C, 542));
        }
    }

    @JvmStatic
    public static void LIZ(QUIModule rootModule, List modules, List buildSubModuleListeners) {
        Intrinsics.checkNotNullParameter(rootModule, "rootModule");
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(buildSubModuleListeners, "buildSubModuleListeners");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(modules, 10));
        Iterator it = modules.iterator();
        while (it.hasNext()) {
            arrayList.add(((QUIModule) it.next()).getModuleKey());
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
        Iterator it2 = buildSubModuleListeners.iterator();
        while (it2.hasNext()) {
            List<QUIModule> listLIZ = ((InterfaceC1653790t1q) it2.next()).LIZ(rootModule);
            if (listLIZ != null) {
                for (QUIModule qUIModule : listLIZ) {
                    if (!mutableSet.contains(qUIModule.getModuleKey())) {
                        ((ArrayList) modules).add(qUIModule);
                        mutableSet.add(qUIModule.getModuleKey());
                    }
                }
            }
        }
    }
}
