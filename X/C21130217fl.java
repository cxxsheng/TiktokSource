package X;

import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21130217fl implements InterfaceC21131217fv {
    public static final Map<Class<?>, List<C21131117fu>> LIZIZ = new LinkedHashMap();
    public final ServiceDescriptor LIZ;

    @Override // X.InterfaceC21131217fv
    public final Class<?> LIZ() {
        return this.LIZ.getServiceCls();
    }

    @Override // X.InterfaceC21131217fv
    public final C21130317fm LIZIZ() {
        String strServiceFullName;
        Map<Class<?>, List<C21131117fu>> map = LIZIZ;
        Class<? extends C07VH> serviceCls = this.LIZ.getServiceCls();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object obj = linkedHashMap.get(serviceCls);
        Object obj2 = obj;
        if (obj == null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = this.LIZ.getServiceTypes().iterator();
            while (it.hasNext()) {
                Class cls = (Class) it.next();
                BindsService bindsService = (BindsService) cls.getAnnotation(BindsService.class);
                if (bindsService != null && (strServiceFullName = bindsService.serviceFullName()) != null) {
                    Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out com.bytedance.tools.kcp.aio.runtime.AioContainerService>");
                    arrayList.add(new C21131117fu(strServiceFullName, cls));
                }
            }
            linkedHashMap.put(serviceCls, arrayList);
            obj2 = arrayList;
        }
        List list = (List) obj2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj3 : list) {
            linkedHashMap2.put(((C21131117fu) obj3).LIZ, obj3);
        }
        return new C21130317fm(this.LIZ.getServiceCls(), linkedHashMap2);
    }

    public C21130217fl(ServiceDescriptor serviceDesc) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        this.LIZ = serviceDesc;
    }
}
