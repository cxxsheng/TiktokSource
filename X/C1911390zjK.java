package X;

import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.plugin.DitoNestedRecycleViewPlugin;
import com.bytedance.locallife.dito.provider.DitoSpiComponentManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911390zjK {
    public final DitoViewModel LIZ;
    public final Map<String, InterfaceC1911430zjO> LIZIZ;

    public final void LIZIZ(List<? extends InterfaceC1911430zjO> pluginList) {
        Intrinsics.checkNotNullParameter(pluginList, "pluginList");
        Iterator<T> it = pluginList.iterator();
        while (it.hasNext()) {
            LIZ((InterfaceC1911430zjO) it.next());
        }
    }

    public C1911390zjK(DitoViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = new LinkedHashMap();
        List<? extends InterfaceC1911410zjM> list = DitoSpiComponentManager.LJ.getValue().LIZLLL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                LIZIZ(((InterfaceC1911410zjM) it.next()).getPlugins());
            }
        }
        LIZ(new DitoNestedRecycleViewPlugin());
    }

    public final void LIZ(InterfaceC1911430zjO plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addPlugin: ");
        sb.append(plugin.getName());
        c1916390zrO.i("dito_log", StringBuilderCache.release(sb));
        if (this.LIZIZ.containsKey(plugin.getName())) {
            return;
        }
        plugin.LIZJ(this.LIZ);
        this.LIZIZ.put(plugin.getName(), plugin);
    }
}
