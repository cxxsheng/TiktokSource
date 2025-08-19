package X;

import android.view.View;
import com.bytedance.android.life.service.map.LifeCollectMap;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.ability.model.AbilityInfo;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.impl.CubeFontService;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.action.TopModelActionHandler;
import com.bytedance.locallife.dito.common.view.DitoToolbarDataAgent;
import com.bytedance.locallife.dito.event.action.IDitoActionHandlerSpi;
import com.bytedance.locallife.dito.performance.DitoActionPerformancePlugin;
import com.bytedance.locallife.dito.performance.DitoComponentPerformancePlugin;
import com.bytedance.locallife.dito.performance.DitoPagePerformancePlugin;
import com.bytedance.locallife.dito.performance.DitoPluginPerformancePlugin;
import com.bytedance.locallife.host.ILifeHostService;
import com.bytedance.locallife.pdp.PdpService;
import com.bytedance.locallife.poi.dito.container.ui.DitoContainerLynxAgent;
import com.bytedance.locallife.poi.dito.container.ui.DitoSketchViewAgent;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1912150zkY {
    public static final LifeCollectMap LIZ;

    static {
        LifeCollectMap lifeCollectMap = new LifeCollectMap();
        LIZ = lifeCollectMap;
        lifeCollectMap.put(InterfaceC1492840oqF.class, new InterfaceC1492840oqF() { // from class: X.16IG
            @Override // X.InterfaceC1492840oqF
            public final Map<String, String> LIZIZ() {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ability_info", C1019080cW7.LIZIZ));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1492840oqF
            public final void init() {
                AtomicBoolean atomicBoolean = C1019080cW7.LIZJ;
                if (!atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    InterfaceC835740Wjh interfaceC835740WjhLJJJJIZL = HostServiceUtilsKt.LJJJJIZL();
                    int iLJIIZILJ = 0;
                    if (interfaceC835740WjhLJJJJIZL != null && interfaceC835740WjhLJJJJIZL.LJIIZILJ()) {
                        C1019080cW7.LIZ.clear();
                        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                        ILifeHostService iLifeHostService = (ILifeHostService) LifeServiceManager.LIZ(ILifeHostService.class);
                        C1019080cW7.LIZ(iLifeHostService.getLifeCollectService());
                        C1019080cW7.LIZ(iLifeHostService.getLifeShareService());
                        C1019080cW7.LIZ(iLifeHostService.getLifeSearchService());
                        C1019080cW7.LIZ(iLifeHostService.getLifeTempoService());
                        C1019080cW7.LIZ(iLifeHostService.getLifeRouterService());
                        C1019080cW7.LIZ(iLifeHostService.getLifeUtilsService());
                        C1019080cW7.LIZ(iLifeHostService.getLifeNearbyService());
                        C1019080cW7.LIZ(iLifeHostService.getLifeVideoService());
                        C1019080cW7.LIZ(iLifeHostService.getFeedsService());
                        C1019080cW7.LIZ(iLifeHostService.getLifePhotoService());
                        C1987607jj c1987607jj = (C1987607jj) HostServiceUtilsKt.LJJJJLI().LIZ(C1987607jj.class, null, "ability_info");
                        if (c1987607jj != null && c1987607jj.LIZ() == 1) {
                            Map<String, AbilityInfo> mapLIZIZ = c1987607jj.LIZIZ();
                            for (Object obj : mapLIZIZ.keySet()) {
                                AbilityInfo abilityInfo = mapLIZIZ.get(obj);
                                if (abilityInfo == null || abilityInfo.getSupport() != 1) {
                                    C1019080cW7.LIZ.remove(obj);
                                }
                            }
                        }
                        String str = C1019080cW7.LIZIZ;
                        if (str == null || str.length() == 0) {
                            ConcurrentHashMap<String, AbilityInfo> concurrentHashMap2 = C1019080cW7.LIZ;
                            InterfaceC835740Wjh interfaceC835740WjhLJJJJIZL2 = HostServiceUtilsKt.LJJJJIZL();
                            if (interfaceC835740WjhLJJJJIZL2 != null) {
                                iLJIIZILJ = interfaceC835740WjhLJJJJIZL2.LJIIZILJ();
                            }
                            String strLIZJ = C02A9.LIZJ(new Object(concurrentHashMap2, iLJIIZILJ) { // from class: X.07jj

                                @SerializedName("ability_map")
                                public final Map<String, AbilityInfo> LIZ;

                                @SerializedName("ability_enable")
                                public final int LIZIZ;

                                public final Object[] LIZJ() {
                                    return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
                                }

                                public final boolean equals(Object obj2) {
                                    if (this == obj2) {
                                        return true;
                                    }
                                    if (obj2 instanceof C1987607jj) {
                                        return CheckNpe.checkEqual(((C1987607jj) obj2).LIZJ(), LIZJ());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LIZJ());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("AbilityControlValue:%s,%s", LIZJ());
                                }

                                public final int LIZ() {
                                    return this.LIZIZ;
                                }

                                public final Map<String, AbilityInfo> LIZIZ() {
                                    return this.LIZ;
                                }

                                {
                                    Intrinsics.checkNotNullParameter(concurrentHashMap2, "abilityMap");
                                    this.LIZ = concurrentHashMap2;
                                    this.LIZIZ = iLJIIZILJ;
                                }
                            });
                            if (strLIZJ == null) {
                                strLIZJ = "";
                            }
                            C1019080cW7.LIZIZ = strLIZJ;
                        }
                    }
                }
            }

            @Override // X.InterfaceC1492840oqF
            public final boolean LIZ(AbilityEnum abilityService) {
                AbilityInfo abilityInfo;
                Intrinsics.checkNotNullParameter(abilityService, "abilityService");
                InterfaceC835740Wjh interfaceC835740WjhLJJJJIZL = HostServiceUtilsKt.LJJJJIZL();
                if (interfaceC835740WjhLJJJJIZL != null && interfaceC835740WjhLJJJJIZL.LJIIZILJ() && ((abilityInfo = C1019080cW7.LIZ.get(abilityService.getValues())) == null || abilityInfo.getSupport() != 1)) {
                    return false;
                }
                return true;
            }
        });
        lifeCollectMap.put(InterfaceC1916430zrS.class, new InterfaceC1916430zrS() { // from class: X.0zqS
            /* JADX WARN: Multi-variable type inference failed */
            public static InterfaceC1915830zqU LIZIZ(View view) {
                View view2 = null;
                if (view == 0) {
                    return null;
                }
                if (view instanceof InterfaceC1915830zqU) {
                    return (InterfaceC1915830zqU) view;
                }
                if (view.getParent() == null) {
                    return null;
                }
                Object parent = view.getParent();
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
                return LIZIZ(view2);
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
            @Override // X.InterfaceC1916430zrS
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate r5, java.util.Map<java.lang.String, java.lang.Object> r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "category"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    r3 = 0
                    if (r5 == 0) goto L60
                    com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r5.contextProviderFactory()
                    if (r1 == 0) goto L1e
                    java.lang.Class<X.0zqU> r0 = X.InterfaceC1915830zqU.class
                    com.bytedance.ies.bullet.core.model.context.IContextProvider r0 = r1.getProvider(r0)
                    if (r0 == 0) goto L1e
                    java.lang.Object r2 = r0.provideInstance()
                    X.0zqU r2 = (X.InterfaceC1915830zqU) r2
                    if (r2 != 0) goto L28
                L1e:
                    android.view.View r0 = r5.realView()
                L22:
                    X.0zqU r2 = LIZIZ(r0)
                    if (r2 == 0) goto L5d
                L28:
                    com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r2.V7()
                    if (r0 == 0) goto L5e
                    com.bytedance.locallife.dito.data.DitoPageInfo r0 = r0.f
                    if (r0 == 0) goto L5e
                    java.lang.String r1 = r0.getSessionId()
                L36:
                    java.lang.String r0 = "dito_session_id"
                    r6.put(r0, r1)
                    com.bytedance.locallife.dito.model.BaseDitoModel r0 = r2.zc()
                    if (r0 == 0) goto L45
                    java.lang.String r3 = X.C1915800zqR.LJFF(r0)
                L45:
                    java.lang.String r0 = "dito_custom_tag"
                    r6.put(r0, r3)
                    com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r2.V7()
                    if (r0 == 0) goto L5d
                    com.bytedance.locallife.dito.data.DitoPageInfo r0 = r0.f
                    if (r0 == 0) goto L5d
                    java.util.Map r0 = r0.getGlobalTrackParamsStrMap()
                    if (r0 == 0) goto L5d
                    r6.putAll(r0)
                L5d:
                    return
                L5e:
                    r1 = r3
                    goto L36
                L60:
                    r0 = r3
                    goto L22
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1915810zqS.LIZ(com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate, java.util.Map):void");
            }
        });
        lifeCollectMap.put(InterfaceC1911410zjM.class, new InterfaceC1911410zjM() { // from class: X.0zqV
            @Override // X.InterfaceC1911410zjM
            public final List<InterfaceC1911430zjO> getPlugins() {
                Dito dito = Dito.LIZ;
                InterfaceC1915860zqX interfaceC1915860zqX = (InterfaceC1915860zqX) Dito.LIZ().LIZ(InterfaceC1915860zqX.class);
                if (interfaceC1915860zqX != null && interfaceC1915860zqX.enable()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new DitoPluginPerformancePlugin());
                    arrayList.add(new DitoComponentPerformancePlugin());
                    arrayList.add(new DitoActionPerformancePlugin());
                    arrayList.add(new DitoPagePerformancePlugin());
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        lifeCollectMap.put(IDitoActionHandlerSpi.class, new TopModelActionHandler());
        lifeCollectMap.put(InterfaceC1906270zb4.class, new DitoToolbarDataAgent());
        lifeCollectMap.put(InterfaceC1488670ojW.class, new PdpService());
        lifeCollectMap.put(C16IU.class, new C1908710zf0());
        lifeCollectMap.put(InterfaceC1906270zb4.class, Arrays.asList(new DitoContainerLynxAgent(), new DitoSketchViewAgent()));
        lifeCollectMap.put(C16QI.class, new C16QI() { // from class: X.10CY
            public Observer<BreakPointUpdate> LIZ;

            @Override // X.C16QI
            public final void release() {
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                Observer<BreakPointUpdate> observer = this.LIZ;
                duxWindowAdaptManager.getClass();
                DuxWindowAdaptManager.LJIJ(observer);
                this.LIZ = null;
            }

            @Override // X.C16QI
            public final void LIZ(BreakPointConfig config, OnBreakPointChangeListener listener) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(listener, "listener");
                DuxWindowAdaptManager.INSTANCE.getClass();
                this.LIZ = DuxWindowAdaptManager.LIZ(config, listener);
            }
        });
        lifeCollectMap.put(InterfaceC1914000znX.class, new CubeFontService());
        lifeCollectMap.put(C16IT.class, new C1908450zea());
    }
}
