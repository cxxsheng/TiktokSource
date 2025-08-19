package X;

import com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522180pbZ {
    public static C1522170pbY LIZ(boolean z, IPermissionConfigProvider permissionConfigProvider, boolean z2, InterfaceC1522210pbc interfaceC1522210pbc) {
        List<Class<? extends AbstractC1522160pbX>> list;
        Intrinsics.checkNotNullParameter(permissionConfigProvider, "permissionConfigProvider");
        C1522220pbd.LIZ = permissionConfigProvider;
        if (z) {
            list = C1522170pbY.LJII;
        } else {
            list = C1522170pbY.LJI;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC1522160pbX abstractC1522160pbX = (AbstractC1522160pbX) ((Class) it.next()).newInstance();
            abstractC1522160pbX.LIZJ(permissionConfigProvider);
            arrayList.add(abstractC1522160pbX);
        }
        return new C1522170pbY(arrayList, permissionConfigProvider, z2, interfaceC1522210pbc);
    }
}
