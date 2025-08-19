package X;

import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.base.BaseInfoConfig;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import com.bytedance.lynx.hybrid.param.LoadSession;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.service.impl.HybridService;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562520qed {
    public static final void LIZ(HybridContext hybridContext, HybridSchemaParam hybridSchemaParam, long j) {
        AbstractC1563550qgI abstractC1563550qgI;
        IResourceService iResourceServiceCopyAndModifyConfig;
        if (!Intrinsics.areEqual(hybridSchemaParam.getBid(), "hybridkit_default_bid")) {
            hybridContext.LIZIZ = hybridSchemaParam.getBid();
        }
        String containerId = hybridContext.getContainerId();
        if (containerId == null) {
            containerId = "";
        }
        C1562740qez.LIZ(containerId, "prepare_component_start", j);
        hybridContext.LIZ(LoadSession.class);
        hybridContext.putDependency(C1521980pbF.class, new C1521980pbF(hybridContext.getContainerId()));
        hybridContext.putDependency(InterfaceC1563780qgf.class, new InterfaceC1563780qgf() { // from class: X.0qg5
            {
                new LinkedHashMap();
            }
        });
        if (hybridContext.LIZ(IResourceService.class) == null) {
            HybridService.LIZJ.getClass();
            IResourceService iResourceService = (IResourceService) C1563860qgn.LIZIZ().LIZIZ(IResourceService.class, hybridContext.LIZIZ);
            if (iResourceService != null && (abstractC1563550qgI = (AbstractC1563550qgI) hybridContext.LIZ(AbstractC1563550qgI.class)) != null && (iResourceServiceCopyAndModifyConfig = iResourceService.copyAndModifyConfig(abstractC1563550qgI)) != null) {
                hybridContext.putDependency(IResourceService.class, iResourceServiceCopyAndModifyConfig);
                HybridEnvironment.LJI.getClass();
                hybridContext.putDependency(C1562180qe5.class, new C1562180qe5(C1562830qf8.LIZ().LIZ(), new C1562090qdw(iResourceServiceCopyAndModifyConfig.getResourceConfig())));
            }
        }
    }

    public static final void LIZIZ(IKitView iKitView, IKitInitParam iKitInitParam, HybridContext hybridContext, int i, HybridSchemaParam hybridSchemaParam) {
        HashMap<String, Object> preloadSettingKeys;
        HashMap<String, Object> commonVarParams;
        HybridEnvironment.LJI.getClass();
        BaseInfoConfig baseInfoConfig = C1562830qf8.LIZ().LIZLLL;
        if (baseInfoConfig != null && (commonVarParams = baseInfoConfig.getCommonVarParams(iKitView)) != null && iKitInitParam != null) {
            iKitInitParam.setGlobalProps(commonVarParams);
        }
        BaseInfoConfig baseInfoConfig2 = C1562830qf8.LIZ().LIZLLL;
        if (baseInfoConfig2 != null && (preloadSettingKeys = baseInfoConfig2.getPreloadSettingKeys(iKitView, hybridSchemaParam.getPreloadSettingsKeys())) != null && iKitInitParam != null) {
            iKitInitParam.setGlobalProps(preloadSettingKeys);
        }
        if (hybridContext.LJ.size() > 0 && iKitInitParam != null) {
            iKitInitParam.setGlobalProps(hybridContext.LJ);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContainerStandardApi.INSTANCE.collectInt(hybridContext.getContainerId(), Scene.SCENE_SERVICE, i);
        String containerId = hybridContext.getContainerId();
        if (containerId == null) {
            containerId = "";
        }
        C1562740qez.LIZ(containerId, "prepare_component_end", jCurrentTimeMillis);
        hybridContext.LIZ(LoadSession.class);
    }
}
