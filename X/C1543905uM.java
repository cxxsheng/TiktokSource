package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LIVE_COMPONENT_STRATEGY_DETAIL;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentLoadStrategyInfo;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentSchedulingManager;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.CompatComponentScheduler;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler;
import com.bytedance.android.livesdk.config.LoadStrategyConfig;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategyConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05uM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1543905uM implements InterfaceC1546805up, C06MG {
    public final ComponentLoadStrategyInfo a;
    public final LinkedHashMap<LayerType, LayerDescriptorList> b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ CompatComponentScheduler g;

    @Override // X.InterfaceC1546805up
    public final /* synthetic */ InterfaceC1570705yg LIZ() {
        return null;
    }

    @Override // X.C06MG
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1546805up
    public final /* synthetic */ void LJFF() {
    }

    @Override // X.InterfaceC1546805up
    public final /* synthetic */ void LJIIIIZZ() {
    }

    @Override // X.InterfaceC1546805up
    public final /* synthetic */ void LJIIIZ() {
    }

    @Override // X.InterfaceC1546805up
    public final /* synthetic */ void LJIIJ() {
    }

    @Override // X.InterfaceC1546805up
    public final void stop() {
    }

    @Override // X.InterfaceC1546805up
    public final void LIZJ() {
        this.d = true;
        LJIIL("loadContinue");
        final CompatComponentScheduler compatComponentScheduler = this.g;
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.05uT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1561705xE interfaceC1561705xE = compatComponentScheduler.LJ;
                if (interfaceC1561705xE == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("componentManager");
                    interfaceC1561705xE = null;
                }
                interfaceC1561705xE.qj();
            }
        });
    }

    @Override // X.InterfaceC1546805up
    public final void LJI() {
        this.c = true;
        this.d = false;
        InterfaceC1561705xE interfaceC1561705xE = this.g.LJ;
        C1567305y8 c1567305y8 = null;
        if (interfaceC1561705xE == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentManager");
            interfaceC1561705xE = null;
        }
        C1528405rr c1528405rr = new C1528405rr(true);
        ComponentSchedulingManager.ScenInfo scenInfoLJIIJJI = LJIIJJI();
        LinkedHashMap<LayerType, LayerDescriptorList> linkedHashMap = this.b;
        C1567305y8 c1567305y82 = this.g.LJI;
        if (c1567305y82 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentContext");
        } else {
            c1567305y8 = c1567305y82;
        }
        interfaceC1561705xE.mj(c1528405rr, scenInfoLJIIJJI, linkedHashMap, c1567305y8, this.a, this);
    }

    @Override // X.InterfaceC1546805up
    public final void LJII() {
        this.c = false;
        this.d = false;
        InterfaceC1561705xE interfaceC1561705xE = this.g.LJ;
        C1567305y8 c1567305y8 = null;
        if (interfaceC1561705xE == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentManager");
            interfaceC1561705xE = null;
        }
        C1528405rr c1528405rr = new C1528405rr(false);
        ComponentSchedulingManager.ScenInfo scenInfoLJIIJJI = LJIIJJI();
        LinkedHashMap<LayerType, LayerDescriptorList> linkedHashMap = this.b;
        C1567305y8 c1567305y82 = this.g.LJI;
        if (c1567305y82 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentContext");
        } else {
            c1567305y8 = c1567305y82;
        }
        interfaceC1561705xE.mj(c1528405rr, scenInfoLJIIJJI, linkedHashMap, c1567305y8, this.a, this);
    }

    public final ComponentSchedulingManager.ScenInfo LJIIJJI() {
        RoomContext roomContext = this.g.LJIIIIZZ;
        RoomContext roomContext2 = null;
        if (roomContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roomContext");
            roomContext = null;
        }
        if (roomContext.isAnchor().getValue().booleanValue()) {
            return ComponentSchedulingManager.ScenInfo.ANCHOR;
        }
        RoomContext roomContext3 = this.g.LJIIIIZZ;
        if (roomContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roomContext");
        } else {
            roomContext2 = roomContext3;
        }
        if (!roomContext2.LJJJJZI().getValue().booleanValue()) {
            return ComponentSchedulingManager.ScenInfo.AUDIENCE_LANDSCAPE;
        }
        return ComponentSchedulingManager.ScenInfo.AUDIENCE_PORTRAIT;
    }

    public final void LJIIL(String str) {
        if (!this.g.LJIILL && !this.f) {
            if (this.c && (!this.d || !this.e)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load ImmediatelyP1, source is ");
            sb.append(str);
            C1633706Lc.LIZIZ(StringBuilderCache.release(sb));
            this.f = true;
            this.g.LJIJI();
        }
    }

    public C1543905uM(CompatComponentScheduler compatComponentScheduler) {
        int iLIZIZ;
        Map<String, ? extends LiveComponentStrategyConfig> value;
        LiveComponentStrategyConfig liveComponentStrategyConfig;
        PropertyOwner<C1594080rTX> propertyOwnerZK0;
        C1594080rTX c1594080rTX;
        this.g = compatComponentScheduler;
        RoomContext roomContext = compatComponentScheduler.LJIIIIZZ;
        InterfaceC1546605un interfaceC1546605un = null;
        if (roomContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roomContext");
            roomContext = null;
        }
        IDynamicStrategyContext value2 = roomContext.Cl1().getValue();
        if (value2 != null && (propertyOwnerZK0 = value2.ZK0("live_component_strategy")) != null && (c1594080rTX = propertyOwnerZK0.c) != null) {
            iLIZIZ = c1594080rTX.LIZIZ(0);
        } else {
            iLIZIZ = 0;
        }
        C1526905rc c1526905rc = C1526905rc.LIZ;
        if (c1526905rc.getValue().LIZ()) {
            RoomContext roomContext2 = compatComponentScheduler.LJIIIIZZ;
            if (roomContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roomContext");
                roomContext2 = null;
            }
            if (roomContext2.LJJJJZI().getValue().booleanValue() && c1526905rc.getValue().LIZJ() != 0) {
                iLIZIZ = c1526905rc.getValue().LIZJ();
            } else {
                RoomContext roomContext3 = compatComponentScheduler.LJIIIIZZ;
                if (roomContext3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roomContext");
                    roomContext3 = null;
                }
                if (!roomContext3.LJJJJZI().getValue().booleanValue() && c1526905rc.getValue().LIZIZ() != 0) {
                    iLIZIZ = c1526905rc.getValue().LIZIZ();
                }
            }
        }
        ComponentLoadStrategyInfo componentLoadStrategyInfo = new ComponentLoadStrategyInfo();
        LIVE_COMPONENT_STRATEGY_DETAIL live_component_strategy_detail = LIVE_COMPONENT_STRATEGY_DETAIL.INSTANCE;
        if (live_component_strategy_detail.getValue() != null && (value = live_component_strategy_detail.getValue()) != null && (liveComponentStrategyConfig = value.get(String.valueOf(iLIZIZ))) != null) {
            LoadStrategyConfig loadStrategyConfig = liveComponentStrategyConfig.getLoadStrategyConfig();
            Map<String, Double> loadPriorityConfig = liveComponentStrategyConfig.getLoadPriorityConfig();
            if (loadStrategyConfig != null) {
                LinkedHashMap<Integer, Long> linkedHashMap = new LinkedHashMap<>();
                linkedHashMap.put(0, Long.valueOf(loadStrategyConfig.getLoadP0DelayTime()));
                linkedHashMap.put(1, Long.valueOf(loadStrategyConfig.getLoadP1DelayTime()));
                linkedHashMap.put(2, Long.valueOf(loadStrategyConfig.getLoadP2DelayTime()));
                linkedHashMap.put(3, Long.valueOf(loadStrategyConfig.getLoadOtherDelayTime()));
                componentLoadStrategyInfo.setAllBatchLoadConfig(linkedHashMap);
                componentLoadStrategyInfo.setLoadStrategy(loadStrategyConfig.getLoadStrategy());
                componentLoadStrategyInfo.setSinglePriorityConfig(loadPriorityConfig);
            }
        }
        this.a = componentLoadStrategyInfo;
        InterfaceC1546605un interfaceC1546605un2 = compatComponentScheduler.LIZLLL;
        if (interfaceC1546605un2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
        } else {
            interfaceC1546605un = interfaceC1546605un2;
        }
        this.b = interfaceC1546605un.LJII();
    }

    @Override // X.C06MG
    public final void LIZIZ(LayerType layerType, String batchKey) {
        String description;
        Intrinsics.checkNotNullParameter(batchKey, "batchKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("layerType = ");
        RecyclableWidgetManager recyclableWidgetManager = null;
        if (layerType != null) {
            description = layerType.getDescription();
        } else {
            description = null;
        }
        sb.append(description);
        sb.append("  batchKey = ");
        sb.append(batchKey);
        ALogger.i("AbsInteractionFragment", StringBuilderCache.release(sb));
        if (TextUtils.equals(batchKey, "0")) {
            this.g.LJIIJJI();
            RecyclableWidgetManager recyclableWidgetManager2 = this.g.LJFF;
            if (recyclableWidgetManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            } else {
                recyclableWidgetManager = recyclableWidgetManager2;
            }
            recyclableWidgetManager.load(R.id.hqn, (Widget) new C1539105ta(), false);
            InterfaceC1546905uq interfaceC1546905uq = this.g.LJIILIIL;
            if (interfaceC1546905uq != null) {
                interfaceC1546905uq.LIZIZ(IComponentScheduler.LoadBatch.P0);
            }
            C1572105yu.LIZIZ("load p0 widget end all");
            this.e = true;
            LJIIL("endLoadBatch");
            return;
        }
        if (TextUtils.equals(batchKey, ProfileManager.VERSION)) {
            this.g.LJIIL();
            RecyclableWidgetManager recyclableWidgetManager3 = this.g.LJFF;
            if (recyclableWidgetManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            } else {
                recyclableWidgetManager = recyclableWidgetManager3;
            }
            recyclableWidgetManager.load(R.id.hqn, new C1539005tZ());
            C1572105yu.LIZIZ("load p1 widget end all");
            InterfaceC1546905uq interfaceC1546905uq2 = this.g.LJIILIIL;
            if (interfaceC1546905uq2 == null) {
                return;
            }
            interfaceC1546905uq2.LIZIZ(IComponentScheduler.LoadBatch.P1);
            return;
        }
        if (TextUtils.equals(batchKey, "2")) {
            this.g.LJIILIIL();
            RecyclableWidgetManager recyclableWidgetManager4 = this.g.LJFF;
            if (recyclableWidgetManager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            } else {
                recyclableWidgetManager = recyclableWidgetManager4;
            }
            recyclableWidgetManager.load(R.id.hqn, new C1539205tb());
            C1572105yu.LIZIZ("load p2 widget end all");
            InterfaceC1546905uq interfaceC1546905uq3 = this.g.LJIILIIL;
            if (interfaceC1546905uq3 == null) {
                return;
            }
            interfaceC1546905uq3.LIZIZ(IComponentScheduler.LoadBatch.P2);
            return;
        }
        if (!TextUtils.equals(batchKey, "3")) {
            return;
        }
        this.g.LJIILJJIL();
        this.g.LJIJJ(false);
        C1572105yu.LIZIZ("load other widget end all");
        InterfaceC1546905uq interfaceC1546905uq4 = this.g.LJIILIIL;
        if (interfaceC1546905uq4 == null) {
            return;
        }
        interfaceC1546905uq4.LIZIZ(IComponentScheduler.LoadBatch.POTHER);
    }

    @Override // X.C06MG
    public final void LJ(LayerType layerType, String batchKey) {
        String description;
        Intrinsics.checkNotNullParameter(batchKey, "batchKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("layerType = ");
        if (layerType != null) {
            description = layerType.getDescription();
        } else {
            description = null;
        }
        sb.append(description);
        sb.append("  batchKey = ");
        sb.append(batchKey);
        ALogger.i("CompatComponentScheduler", StringBuilderCache.release(sb));
        if (TextUtils.equals(batchKey, "0")) {
            C1572105yu.LIZIZ("load child p0 widget start");
            InterfaceC1546905uq interfaceC1546905uq = this.g.LJIILIIL;
            if (interfaceC1546905uq != null) {
                interfaceC1546905uq.LIZ(IComponentScheduler.LoadBatch.P0, null);
            }
            this.g.LJIILL();
            return;
        }
        if (TextUtils.equals(batchKey, ProfileManager.VERSION)) {
            C1572105yu.LIZIZ("load child p1 widget start");
            InterfaceC1546905uq interfaceC1546905uq2 = this.g.LJIILIIL;
            if (interfaceC1546905uq2 != null) {
                interfaceC1546905uq2.LIZ(IComponentScheduler.LoadBatch.P1, null);
            }
            this.g.LJIILLIIL();
            return;
        }
        if (TextUtils.equals(batchKey, "2")) {
            C1572105yu.LIZIZ("load child p2 widget start");
            InterfaceC1546905uq interfaceC1546905uq3 = this.g.LJIILIIL;
            if (interfaceC1546905uq3 != null) {
                interfaceC1546905uq3.LIZ(IComponentScheduler.LoadBatch.P2, null);
            }
            this.g.LJIIZILJ();
            return;
        }
        if (!TextUtils.equals(batchKey, "3")) {
            return;
        }
        C1572105yu.LIZIZ("load child p3 widget start");
        InterfaceC1546905uq interfaceC1546905uq4 = this.g.LJIILIIL;
        if (interfaceC1546905uq4 != null) {
            interfaceC1546905uq4.LIZ(IComponentScheduler.LoadBatch.POTHER, null);
        }
        this.g.LJIJ();
    }
}
