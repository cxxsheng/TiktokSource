package X;

import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.DitoScrollConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zgs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909870zgs {
    public final String LIZ;
    public final InterfaceC1908500zef LIZIZ;
    public final List<InterfaceC944803fv> LIZJ;
    public final List<AbsDitoPlugin> LIZLLL;
    public final C1911070zio LJ;
    public final C1906420zbJ LJFF;
    public final List<InterfaceC1909760zgh> LJI;
    public final List<InterfaceC1912030zkM> LJII;
    public final DitoScrollConfig LJIIIIZZ;
    public final C1909890zgu LJIIIZ;
    public final ConcurrentHashMap<String, String> LJIIJ;
    public final ConcurrentHashMap<String, Object> LJIIJJI;
    public final ConcurrentHashMap<String, Object> LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public C1910070zhC LJIILLIIL;
    public final boolean LJIIZILJ;
    public final C1909730zge LJIJ;

    public C1909870zgs() {
        throw null;
    }

    public C1909870zgs(String page, InterfaceC1908500zef requestApi, List list, List list2, C1911070zio c1911070zio, C1906420zbJ c1906420zbJ, DitoScrollConfig ditoScrollConfig, C1909890zgu c1909890zgu, boolean z, int i) {
        ArrayList ditoEventBusProviderList;
        ArrayList actionProviderList;
        ConcurrentHashMap<String, String> mobParams;
        ConcurrentHashMap<String, Object> paramsMap;
        ConcurrentHashMap<String, Object> lynxQueryParams;
        boolean z2 = z;
        C1909890zgu ditoUIConfig = c1909890zgu;
        DitoScrollConfig scrollConfig = ditoScrollConfig;
        C1906420zbJ monitorData = c1906420zbJ;
        C1911070zio ditoInteractParams = c1911070zio;
        List pluginList = list2;
        List viewProviderList = list;
        viewProviderList = (i & 4) != 0 ? new ArrayList() : viewProviderList;
        pluginList = (i & 8) != 0 ? new ArrayList() : pluginList;
        ditoInteractParams = (i & 16) != 0 ? new C1911070zio(15) : ditoInteractParams;
        monitorData = (i & 32) != 0 ? new C1906420zbJ(null, 0L, 0L, 31) : monitorData;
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
        ditoUIConfig = (i & 512) != 0 ? new C1909890zgu(null, null, false, false, false, 1023) : ditoUIConfig;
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
        if ((i & 4096) != 0) {
            lynxQueryParams = new ConcurrentHashMap<>();
        } else {
            lynxQueryParams = null;
        }
        z2 = (i & 32768) != 0 ? true : z2;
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
        this.LJIILIIL = false;
        this.LJIILJJIL = false;
        this.LJIILL = z2;
        this.LJIILLIIL = null;
        this.LJIIZILJ = false;
        C1909730zge c1909730zge = new C1909730zge(null);
        this.LJIJ = c1909730zge;
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoParams - ditoUIConfig: ");
        sb.append(ditoUIConfig);
        c1916670zrq.i("dito_log", StringBuilderCache.release(sb));
        Pair<String, Object> pair = ditoUIConfig.LIZ;
        if (pair != null) {
            c1909730zge.LIZJ.add(TuplesKt.to(pair.getFirst(), pair.getSecond()));
        }
        c1909730zge.LIZJ.addAll(ditoUIConfig.LIZJ);
        Pair<String, Object> pair2 = ditoUIConfig.LIZIZ;
        if (pair2 != null) {
            c1909730zge.LIZ.add(TuplesKt.to(pair2.getFirst(), pair2.getSecond()));
        }
        c1909730zge.LIZLLL.addAll(ditoUIConfig.LIZLLL);
        c1909730zge.LJ.addAll(ditoUIConfig.LJ);
        c1909730zge.LJFF = ditoUIConfig.LJII;
        c1909730zge.LJI = ditoUIConfig.LJIIIIZZ;
        c1909730zge.LJII = ditoUIConfig.LJFF;
        c1909730zge.LJIIIIZZ = ditoUIConfig.LJI;
    }
}
