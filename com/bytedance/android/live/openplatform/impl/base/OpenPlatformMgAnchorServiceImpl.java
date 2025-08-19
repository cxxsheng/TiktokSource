package com.bytedance.android.live.openplatform.impl.base;

import X.C09T3;
import X.C1461850o2G;
import X.C1461910o2M;
import X.C1463530o4y;
import X.C1467720oBj;
import X.C1469280oEF;
import X.C1477390oRK;
import X.InterfaceC1162204Zt;
import X.InterfaceC1468110oCM;
import X.InterfaceC1469320oEJ;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleObserver;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class OpenPlatformMgAnchorServiceImpl implements IOpenPlatformMgAnchorService {
    public static final C1467720oBj Companion = new Object() { // from class: X.0oBj
    };
    public static final InterfaceC1469320oEJ diComponent;
    public InterfaceC1468110oCM miniGameAnchorService;

    public final InterfaceC1468110oCM getMiniGameAnchorService() {
        return this.miniGameAnchorService;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void unmount() {
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            interfaceC1468110oCM.unmount();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public LayerDescriptor<? extends LayerContext> getAnchorMiniGameWidgetDescriptor() {
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            return interfaceC1468110oCM.getAnchorMiniGameWidgetDescriptor();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public Map<String, String> getMiniGameAppCommonLogMap() {
        Map<String, String> miniGameAppCommonLogMap;
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM == null || (miniGameAppCommonLogMap = interfaceC1468110oCM.getMiniGameAppCommonLogMap()) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return miniGameAppCommonLogMap;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public Map<String, String> getMiniGameLotteryCommonLogMap() {
        if (isMiniGameMounted()) {
            return getMiniGameAppCommonLogMap();
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public boolean isMiniGameMounted() {
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            return interfaceC1468110oCM.LIZLLL();
        }
        return false;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void openMountedGame() {
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            interfaceC1468110oCM.LIZJ("");
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0oBj] */
    static {
        C1469280oEF c1469280oEFLIZ = C1477390oRK.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1469280oEFLIZ, "create(...)");
        diComponent = c1469280oEFLIZ;
    }

    public OpenPlatformMgAnchorServiceImpl() {
        setMiniGameAnchorService(((C1469280oEF) diComponent).LJ.get());
        ServiceManager.registerService(IOpenPlatformMgAnchorService.class, this);
        C09T3.LIZ();
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public boolean isOpeningLynxPanelInGame() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ != null && (interfaceC1162204ZtDl1 = c1461850o2GLIZ.dl1()) != null && interfaceC1162204ZtDl1.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final void setMiniGameAnchorService(InterfaceC1468110oCM interfaceC1468110oCM) {
        this.miniGameAnchorService = interfaceC1468110oCM;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void setMountStatus(boolean z) {
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            interfaceC1468110oCM.setMountStatus(z);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void previewItemClick(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            interfaceC1468110oCM.previewItemClick(context);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void previewSwitchTask(String str, String str2) {
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            interfaceC1468110oCM.previewSwitchTask(str, str2);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void openBottomFeaturePanel(Context context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            interfaceC1468110oCM.openBottomFeaturePanel(context, jSONObject);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void reportMiniGameAppLog(String event, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            interfaceC1468110oCM.reportMiniGameAppLog(event, map);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void mount(Context context, C1463530o4y item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            interfaceC1468110oCM.mount(context, item);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public LifecycleObserver getPreviewMiniGameWidgetLifecycleObserver(Context context, ViewGroup viewGroup, PreviewSourceParam previewSourceParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            return interfaceC1468110oCM.getPreviewMiniGameWidgetLifecycleObserver(context, viewGroup, previewSourceParam);
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void handleCommonJSBInvoke(String method, JsonObject param, Function1<? super JsonObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            interfaceC1468110oCM.handleCommonJSBInvoke(method, param, function1);
        }
    }
}
