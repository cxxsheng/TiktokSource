package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8359038g {
    public final String LIZ;
    public final Map<String, ContainerCore.Factory> LIZIZ;

    public C8359038g(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        this.LIZ = businessName;
        this.LIZIZ = new LinkedHashMap();
        ServiceManager.get();
        Set setCom_ss_ugc_android_cachalot_core_container_ContainerCore$Factory = MonsterSingleTon.com_ss_ugc_android_cachalot_core_container_ContainerCore$Factory(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_ugc_android_cachalot_core_container_ContainerCore$Factory, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setCom_ss_ugc_android_cachalot_core_container_ContainerCore$Factory) {
            ContainerCore.Factory factory = (ContainerCore.Factory) obj;
            if (Intrinsics.areEqual(factory.getBusinessName(), this.LIZ) || Intrinsics.areEqual(factory.getBusinessName(), "cachalot.business.common")) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ContainerCore.Factory factory2 = (ContainerCore.Factory) it.next();
            Intrinsics.checkNotNull(factory2);
            ContainerCore.Factory factoryPut = this.LIZIZ.put(factory2.getContainerName(), factory2);
            if (factoryPut != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("duplicate Container.Factory ");
                sb.append(factory2.getContainerName());
                sb.append(", old: ");
                sb.append(factoryPut.getClass());
                sb.append(", new: ");
                sb.append(factory2.getClass());
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
    }

    public final ContainerCore LIZ(CachalotContext cachalotContext, Integer num, String containerType) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        ContainerCore.Factory factory = (ContainerCore.Factory) ((LinkedHashMap) this.LIZIZ).get(containerType);
        if (factory != null) {
            return factory.LIZ(cachalotContext, num);
        }
        return null;
    }
}
