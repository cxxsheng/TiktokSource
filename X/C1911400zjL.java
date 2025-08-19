package X;

import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoNestedRecycleViewPlugin;
import com.bytedance.ies.ugc.aweme.dito.provider.DitoSpiComponentManager;
import com.bytedance.ies.ugc.aweme.dito.provider.IDitoSpiComponentProvider;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911400zjL {
    public final DitoViewModel LIZ;
    public final Map<String, InterfaceC1911420zjN> LIZIZ;

    public final void LIZIZ(List<? extends InterfaceC1911420zjN> pluginList) {
        Intrinsics.checkNotNullParameter(pluginList, "pluginList");
        Iterator<T> it = pluginList.iterator();
        while (it.hasNext()) {
            LIZ((InterfaceC1911420zjN) it.next());
        }
    }

    public C1911400zjL(DitoViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = new LinkedHashMap();
        List<? extends IDitoSpiComponentProvider> list = DitoSpiComponentManager.LJ.getValue().LIZLLL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                LIZIZ(((IDitoSpiComponentProvider) it.next()).getPlugins());
            }
        }
        LIZ(new DitoNestedRecycleViewPlugin());
    }

    public final void LIZ(InterfaceC1911420zjN plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addPlugin: ");
        sb.append(plugin.getName());
        c1916670zrq.i("dito_log", StringBuilderCache.release(sb));
        if (this.LIZIZ.containsKey(plugin.getName())) {
            return;
        }
        plugin.LIZJ(this.LIZ);
        this.LIZIZ.put(plugin.getName(), plugin);
    }
}
