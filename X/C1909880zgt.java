package X;

import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.dito.core.DitoScrollConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zgt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909880zgt {
    public final String LIZ;
    public final InterfaceC1908400zeV LIZIZ;
    public final List<InterfaceC1908820zfB> LIZJ;
    public final List<AbsDitoPlugin> LIZLLL;
    public final C1911080zip LJ;
    public final C1906350zbC LJFF;
    public final List<InterfaceC1910380zhh> LJI;
    public final List<InterfaceC1912040zkN> LJII;
    public final DitoScrollConfig LJIIIIZZ;
    public final C1909900zgv LJIIIZ;
    public final ConcurrentHashMap<String, String> LJIIJ;
    public final ConcurrentHashMap<String, Object> LJIIJJI;
    public final ConcurrentHashMap<String, Object> LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public C1910080zhD LJIILLIIL;
    public final boolean LJIIZILJ;
    public final C1909680zgZ LJIJ;

    public C1909880zgt() {
        throw null;
    }

    public C1909880zgt(String page, InterfaceC1908400zeV requestApi, List list, List list2, C1911080zip c1911080zip, C1906350zbC c1906350zbC, DitoScrollConfig ditoScrollConfig, C1909900zgv c1909900zgv, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        ArrayList ditoEventBusProviderList;
        ArrayList actionProviderList;
        ConcurrentHashMap<String, String> mobParams;
        ConcurrentHashMap<String, Object> paramsMap;
        boolean z5 = z4;
        boolean z6 = z2;
        boolean z7 = z3;
        boolean z8 = z;
        C1909900zgv ditoUIConfig = c1909900zgv;
        DitoScrollConfig scrollConfig = ditoScrollConfig;
        C1906350zbC monitorData = c1906350zbC;
        C1911080zip ditoInteractParams = c1911080zip;
        List pluginList = list2;
        List viewProviderList = list;
        viewProviderList = (i & 4) != 0 ? new ArrayList() : viewProviderList;
        pluginList = (i & 8) != 0 ? new ArrayList() : pluginList;
        ditoInteractParams = (i & 16) != 0 ? new C1911080zip(0, null, null, 15) : ditoInteractParams;
        monitorData = (i & 32) != 0 ? new C1906350zbC(null, 0L, 0L, 0L, 31) : monitorData;
        if ((i & 64) != 0) {
            ditoEventBusProviderList = new ArrayList();
        } else {
            ditoEventBusProviderList = null;
        }
        if ((i & 128) != 0) {
            actionProviderList = new ArrayList();
        } else {
            actionProviderList = null;
        }
        scrollConfig = (i & 256) != 0 ? DitoScrollConfig.DEFAULT : scrollConfig;
        ditoUIConfig = (i & 512) != 0 ? new C1909900zgv(null, null, null, false, false, false, 1023) : ditoUIConfig;
        if ((i & 1024) != 0) {
            mobParams = new ConcurrentHashMap<>();
        } else {
            mobParams = null;
        }
        if ((i & 2048) != 0) {
            paramsMap = new ConcurrentHashMap<>();
        } else {
            paramsMap = null;
        }
        ConcurrentHashMap<String, Object> lynxQueryParams = (i & 4096) != 0 ? new ConcurrentHashMap<>() : null;
        z8 = (i & 8192) != 0 ? false : z8;
        z6 = (i & 16384) != 0 ? false : z6;
        z7 = (32768 & i) != 0 ? true : z7;
        z5 = (i & 131072) != 0 ? false : z5;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(requestApi, "requestApi");
        Intrinsics.checkNotNullParameter(viewProviderList, "viewProviderList");
        Intrinsics.checkNotNullParameter(pluginList, "pluginList");
        Intrinsics.checkNotNullParameter(ditoInteractParams, "ditoInteractParams");
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(ditoEventBusProviderList, "ditoEventBusProviderList");
        Intrinsics.checkNotNullParameter(actionProviderList, "actionProviderList");
        Intrinsics.checkNotNullParameter(scrollConfig, "scrollConfig");
        Intrinsics.checkNotNullParameter(ditoUIConfig, "ditoUIConfig");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Intrinsics.checkNotNullParameter(lynxQueryParams, "lynxQueryParams");
        this.LIZ = page;
        this.LIZIZ = requestApi;
        this.LIZJ = viewProviderList;
        this.LIZLLL = pluginList;
        this.LJ = ditoInteractParams;
        this.LJFF = monitorData;
        this.LJI = ditoEventBusProviderList;
        this.LJII = actionProviderList;
        this.LJIIIIZZ = scrollConfig;
        this.LJIIIZ = ditoUIConfig;
        this.LJIIJ = mobParams;
        this.LJIIJJI = paramsMap;
        this.LJIIL = lynxQueryParams;
        this.LJIILIIL = z8;
        this.LJIILJJIL = z6;
        this.LJIILL = z7;
        this.LJIILLIIL = null;
        this.LJIIZILJ = z5;
        C1909680zgZ c1909680zgZ = new C1909680zgZ(null);
        this.LJIJ = c1909680zgZ;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoParams - ditoUIConfig: ");
        sb.append(ditoUIConfig);
        c1916390zrO.i("dito_log", StringBuilderCache.release(sb));
        Pair<String, Object> pair = ditoUIConfig.LIZ;
        if (pair != null) {
            c1909680zgZ.LIZJ.add(TuplesKt.to(pair.getFirst(), pair.getSecond()));
        }
        c1909680zgZ.LIZJ.addAll(ditoUIConfig.LIZJ);
        Pair<String, Object> pair2 = ditoUIConfig.LIZIZ;
        if (pair2 != null) {
            c1909680zgZ.LIZ.add(TuplesKt.to(pair2.getFirst(), pair2.getSecond()));
        }
        c1909680zgZ.LIZLLL.addAll(ditoUIConfig.LIZLLL);
        c1909680zgZ.LJ.addAll(ditoUIConfig.LJ);
        c1909680zgZ.LJFF = ditoUIConfig.LJII;
        c1909680zgZ.LJI = ditoUIConfig.LJIIIIZZ;
        c1909680zgZ.LJII = ditoUIConfig.LJFF;
        c1909680zgZ.LJIIIIZZ = ditoUIConfig.LJI;
    }
}
