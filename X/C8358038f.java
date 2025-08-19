package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8358038f {
    public final String LIZ;
    public final Map<String, LayoutHelperFactory> LIZIZ;

    public C8358038f(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        this.LIZ = businessName;
        this.LIZIZ = new LinkedHashMap();
        ServiceManager.get();
        Set setCom_ss_ugc_android_cachalot_core_layout_LayoutHelperFactory = MonsterSingleTon.com_ss_ugc_android_cachalot_core_layout_LayoutHelperFactory(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_ugc_android_cachalot_core_layout_LayoutHelperFactory, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setCom_ss_ugc_android_cachalot_core_layout_LayoutHelperFactory) {
            LayoutHelperFactory layoutHelperFactory = (LayoutHelperFactory) obj;
            if (Intrinsics.areEqual(layoutHelperFactory.getBusinessName(), this.LIZ) || Intrinsics.areEqual(layoutHelperFactory.getBusinessName(), "cachalot.business.common")) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LayoutHelperFactory layoutHelperFactory2 = (LayoutHelperFactory) it.next();
            Map<String, LayoutHelperFactory> map = this.LIZIZ;
            String strLIZ = layoutHelperFactory2.LIZ();
            Intrinsics.checkNotNull(layoutHelperFactory2);
            LayoutHelperFactory layoutHelperFactoryPut = map.put(strLIZ, layoutHelperFactory2);
            if (layoutHelperFactoryPut != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("duplicate LayoutStrategy.Factory ");
                sb.append(layoutHelperFactory2.LIZ());
                sb.append(", old: ");
                sb.append(layoutHelperFactoryPut.getClass());
                sb.append(", new: ");
                sb.append(layoutHelperFactory2.getClass());
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
    }
}
