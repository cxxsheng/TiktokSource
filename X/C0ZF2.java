package X;

import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.layout.LinearLayoutHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZF2, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZF2 implements InterfaceC898450Z6i {
    public final WeakReference<CachalotContext> LIZ;

    public C0ZF2(CachalotContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new WeakReference<>(context);
    }

    @Override // X.InterfaceC898450Z6i
    public final LayoutHelper get(int i) {
        LayoutHelper layoutHelperCreate;
        CachalotContext cachalotContext = this.LIZ.get();
        if (cachalotContext != null) {
            C8358038f c8358038f = cachalotContext.LIZ.LIZJ;
            String strategyName = String.valueOf(i);
            c8358038f.getClass();
            Intrinsics.checkNotNullParameter(strategyName, "strategyName");
            LayoutHelperFactory layoutHelperFactory = (LayoutHelperFactory) ((LinkedHashMap) c8358038f.LIZIZ).get(strategyName);
            if (layoutHelperFactory == null || (layoutHelperCreate = layoutHelperFactory.create()) == null) {
                return new LinearLayoutHelper();
            }
            return layoutHelperCreate;
        }
        CachalotALog.LIZJ("CachalotLayoutHelperProvider", "context is null when getLayoutHelper!", null);
        return new LinearLayoutHelper();
    }
}
