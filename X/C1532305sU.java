package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.setting.LIVE_COMPONENT_STRATEGY_DETAIL;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LoadStrategyConfig;
import com.bytedance.android.livesdk.config.ShowStrategyConfig;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widgetdescriptor.DescriptorList;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategyConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05sU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1532305sU {
    public final Map<String, LiveComponentStrategyConfig> LIZ;
    public final LoadStrategyConfig LIZIZ;
    public final Map<String, Double> LIZJ;
    public final ShowStrategyConfig LIZLLL;
    public final C068E LJ;
    public InterfaceC15833061s LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public final AbsLiveWidgetLoadTaskScheduler LIZ(C069X widgetLoadStep, InterfaceC1144304Sw interactionRoomSupplier) {
        Intrinsics.checkNotNullParameter(widgetLoadStep, "widgetLoadStep");
        Intrinsics.checkNotNullParameter(interactionRoomSupplier, "interactionRoomSupplier");
        AbsLiveWidgetLoadTaskScheduler absLiveWidgetLoadTaskSchedulerLIZ = new C1534305so(interactionRoomSupplier, this.LIZIZ, widgetLoadStep).LIZ();
        if (absLiveWidgetLoadTaskSchedulerLIZ instanceof InterfaceC15833061s) {
            this.LJFF = (InterfaceC15833061s) absLiveWidgetLoadTaskSchedulerLIZ;
        }
        return absLiveWidgetLoadTaskSchedulerLIZ;
    }

    public C1532305sU(DescriptorList descriptorList, DataCenter dataCenter, C1567305y8 layerContext) {
        LiveComponentStrategyConfig liveComponentStrategyConfigCreateFailure;
        LoadStrategyConfig loadStrategyConfig;
        Map<String, Double> loadPriorityConfig;
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epCl1;
        IDynamicStrategyContext value;
        PropertyOwner<C1594080rTX> propertyOwnerZK0;
        C1594080rTX c1594080rTX;
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        int iLIZIZ = 0;
        if (roomContextLIZLLL != null && (interfaceC1702406epCl1 = roomContextLIZLLL.Cl1()) != null && (value = interfaceC1702406epCl1.getValue()) != null && (propertyOwnerZK0 = value.ZK0("live_component_strategy")) != null && (c1594080rTX = propertyOwnerZK0.c) != null) {
            iLIZIZ = c1594080rTX.LIZIZ(0);
        }
        Map<String, LiveComponentStrategyConfig> map = (Map) LIVE_COMPONENT_STRATEGY_DETAIL.INSTANCE.getValue();
        this.LIZ = map;
        if (map == null) {
            liveComponentStrategyConfigCreateFailure = null;
        } else {
            try {
                liveComponentStrategyConfigCreateFailure = map.get(String.valueOf(iLIZIZ));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.wid1.str.liv399", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                liveComponentStrategyConfigCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(liveComponentStrategyConfigCreateFailure);
            }
        }
        Result.m1866constructorimpl(liveComponentStrategyConfigCreateFailure);
        LiveComponentStrategyConfig liveComponentStrategyConfig = (LiveComponentStrategyConfig) (Result.m1872isFailureimpl(liveComponentStrategyConfigCreateFailure) ? null : liveComponentStrategyConfigCreateFailure);
        if (liveComponentStrategyConfig != null) {
            loadStrategyConfig = liveComponentStrategyConfig.getLoadStrategyConfig();
        } else {
            loadStrategyConfig = null;
        }
        this.LIZIZ = loadStrategyConfig;
        if (liveComponentStrategyConfig != null) {
            loadPriorityConfig = liveComponentStrategyConfig.getLoadPriorityConfig();
        } else {
            loadPriorityConfig = null;
        }
        this.LIZJ = loadPriorityConfig;
        this.LIZLLL = liveComponentStrategyConfig != null ? liveComponentStrategyConfig.getShowStrategyConfig() : null;
        LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
        layerDescriptorList.addAll(descriptorList.LJIIIIZZ());
        layerDescriptorList.addAll(descriptorList.LJFF());
        layerDescriptorList.addAll(descriptorList.LJI());
        layerDescriptorList.addAll(descriptorList.LIZLLL());
        if (!C079C.LIZJ(dataCenter, true)) {
            layerDescriptorList.addAll(descriptorList.LIZJ());
        }
        LayerDescriptorList layerDescriptorList2 = new LayerDescriptorList();
        layerDescriptorList2.addAll(descriptorList.LJII());
        layerDescriptorList2.addAll(descriptorList.LJ());
        if (!C079C.LIZJ(dataCenter, true)) {
            layerDescriptorList2.addAll(descriptorList.LIZIZ());
        }
        C068E c068e = new C068E(loadPriorityConfig, new C1532505sW(layerDescriptorList, layerDescriptorList2), dataCenter, layerContext);
        this.LJ = c068e;
        c068e.LIZIZ.LJ();
    }
}
