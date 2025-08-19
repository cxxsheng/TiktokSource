package X;

import Y.ACallableS4S2100000_19;
import bolts.Task;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.dialog.source.PopViewTriggerIdentifyKt;
import com.ss.android.ugc.aweme.homepage.popview.DynamicPopViewConfigManager;
import com.ss.android.ugc.aweme.homepage.popview.registry.DynamicPopViewRegistry;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService;
import com.ss.android.ugc.aweme.service.PizzaPopViewExtendService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ckj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243501Ckj implements InterfaceC19819512Zq {
    public final CopyOnWriteArraySet<String> LIZ = new CopyOnWriteArraySet<>();
    public final ConcurrentHashMap<String, List<DynamicPopViewRegistry>> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, List<C2243511Ckk>> LIZJ = new ConcurrentHashMap<>();
    public final HashMap<String, IDynamicPopViewHandler> LIZLLL = new HashMap<>();
    public boolean LJ;

    public C2243501Ckj() {
        InterfaceC965050b6y interfaceC965050b6y = new InterfaceC965050b6y() { // from class: X.0b6z
            @Override // X.InterfaceC965050b6y
            public final void LIZ(Map<String, C2243471Ckg> dialogConfigs) {
                Intrinsics.checkNotNullParameter(dialogConfigs, "dialogConfigs");
                this.LIZ.LIZJ(dialogConfigs);
            }
        };
        Set<InterfaceC965050b6y> set = DynamicPopViewConfigManager.LIZ;
        DynamicPopViewConfigManager.LIZ.add(interfaceC965050b6y);
    }

    public final void LIZIZ() {
        if (!this.LJ) {
            synchronized (this) {
                if (!this.LJ) {
                    Map<String, C2243471Ckg> mapLIZ = DynamicPopViewConfigManager.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DynamicPopViewManager getConfigByNameAsync ");
                    sb.append(mapLIZ);
                    C618880O9b.LIZ(StringBuilderCache.release(sb), true);
                    if (mapLIZ != null) {
                        LIZJ(mapLIZ);
                    }
                    this.LJ = true;
                }
            }
        }
    }

    @Override // X.InterfaceC19819412Zp
    public final void LIZ(C793070Ux4 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on trigger ");
        sb.append(param.LIZIZ.getTag());
        C618880O9b.LIZ(StringBuilderCache.release(sb), true);
        LIZIZ();
        String strLIZ = PopViewTriggerIdentifyKt.LIZ(param.LIZIZ);
        if (strLIZ == null) {
            return;
        }
        synchronized (this) {
            List<C2243511Ckk> list = this.LIZJ.get(strLIZ);
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C2243521Ckl c2243521Ckl = new C2243521Ckl((C2243511Ckk) it.next(), param.LIZIZ);
                    C2243511Ckk c2243511Ckk = c2243521Ckl.LIZ;
                    DynamicPopViewRegistry dynamicPopViewRegistry = new DynamicPopViewRegistry(c2243511Ckk.LIZIZ, c2243521Ckl.LIZIZ, c2243511Ckk.LIZLLL, c2243511Ckk.LIZ, c2243511Ckk.LJ);
                    PopViewManager.LJIIJ(dynamicPopViewRegistry);
                    this.LIZ.add(dynamicPopViewRegistry.LIZLLL);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("register\ncomponentId: ");
                    sb2.append(dynamicPopViewRegistry.LIZ);
                    sb2.append("\ntrigger: ");
                    sb2.append(strLIZ);
                    sb2.append("\npriority: ");
                    sb2.append(dynamicPopViewRegistry.LIZJ);
                    C618880O9b.LIZ(StringBuilderCache.release(sb2), true);
                    if (this.LIZIZ.get(strLIZ) == null) {
                        this.LIZIZ.put(strLIZ, new ArrayList());
                    }
                    List<DynamicPopViewRegistry> list2 = this.LIZIZ.get(strLIZ);
                    if (list2 != null) {
                        list2.add(dynamicPopViewRegistry);
                    }
                }
            }
            this.LIZJ.remove(strLIZ);
        }
    }

    public final void LIZJ(Map<String, C2243471Ckg> map) {
        Map<String, Integer> mapLJFF;
        if (this.LIZLLL.isEmpty()) {
            ServiceManager.get();
            Set<IDynamicPopViewHandler> setCom_ss_android_ugc_aweme_api_popview_IDynamicPopViewHandler = MonsterSingleTon.com_ss_android_ugc_aweme_api_popview_IDynamicPopViewHandler(true);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_api_popview_IDynamicPopViewHandler, "getServices(...)");
            for (IDynamicPopViewHandler iDynamicPopViewHandler : setCom_ss_android_ugc_aweme_api_popview_IDynamicPopViewHandler) {
                this.LIZLLL.put(iDynamicPopViewHandler.getBusinessId(), iDynamicPopViewHandler);
            }
        }
        synchronized (this) {
            this.LIZIZ.clear();
            this.LIZJ.clear();
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.LIZ);
            for (Map.Entry<String, C2243471Ckg> entry : map.entrySet()) {
                if (entry.getValue().LJ()) {
                    IPizzaPopViewExtendService iPizzaPopViewExtendServiceLJI = PizzaPopViewExtendService.LJI();
                    if (iPizzaPopViewExtendServiceLJI != null && (mapLJFF = iPizzaPopViewExtendServiceLJI.LJFF(entry.getKey())) != null) {
                        for (Map.Entry<String, Integer> entry2 : mapLJFF.entrySet()) {
                            if (this.LIZJ.get(entry2.getKey()) == null) {
                                this.LIZJ.put(entry2.getKey(), new ArrayList());
                            }
                            C2243511Ckk c2243511Ckk = new C2243511Ckk(entry.getValue(), entry.getKey(), entry2.getKey(), entry2.getValue().intValue(), this.LIZLLL.get(entry.getValue().LIZ()));
                            List<C2243511Ckk> list = this.LIZJ.get(entry2.getKey());
                            if (list != null) {
                                list.add(c2243511Ckk);
                            }
                            String str = c2243511Ckk.LIZJ;
                            String strLIZ = c2243511Ckk.LIZ.LIZ();
                            if (strLIZ == null) {
                                strLIZ = "";
                            }
                            copyOnWriteArraySet.remove(C11HM.LIZ(str, strLIZ));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("generate registry from pizza trigger\ncomponentId: ");
                            sb.append(entry.getKey());
                            sb.append("\ntrigger: ");
                            sb.append(entry2.getKey());
                            sb.append("\npriority: ");
                            sb.append(entry2.getValue().intValue());
                            C618880O9b.LIZ(StringBuilderCache.release(sb), true);
                        }
                    }
                } else {
                    String componentId = entry.getKey();
                    C2243471Ckg config = entry.getValue();
                    Intrinsics.checkNotNullParameter(componentId, "componentId");
                    Intrinsics.checkNotNullParameter(config, "config");
                    Task.callInBackground(new ACallableS4S2100000_19(componentId, config, "", 1));
                }
            }
            Iterator it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                this.LIZ.remove(str2);
                PopViewManager.LJIILLIIL(str2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("remove registry ");
                sb2.append(str2);
                C618880O9b.LIZ(StringBuilderCache.release(sb2), true);
            }
        }
    }
}
