package com.bytedance.android.live.openplatform.api.minigame;

import X.C1463530o4y;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleObserver;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.utility.ServiceManager;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class OpenPlatformMgAnchorServiceDummy implements IOpenPlatformMgAnchorService {
    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public LayerDescriptor<? extends LayerContext> getAnchorMiniGameWidgetDescriptor() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public LifecycleObserver getPreviewMiniGameWidgetLifecycleObserver(Context context, ViewGroup viewGroup, PreviewSourceParam previewSourceParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void handleCommonJSBInvoke(String method, JsonObject param, Function1<? super JsonObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public boolean isMiniGameMounted() {
        return false;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public boolean isOpeningLynxPanelInGame() {
        return false;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void mount(Context context, C1463530o4y item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void openBottomFeaturePanel(Context context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void openMountedGame() {
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void previewItemClick(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void previewSwitchTask(String str, String str2) {
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void reportMiniGameAppLog(String event, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void setMountStatus(boolean z) {
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public void unmount() {
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public Map<String, String> getMiniGameAppCommonLogMap() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService
    public Map<String, String> getMiniGameLotteryCommonLogMap() {
        return MapsKt__MapsKt.emptyMap();
    }

    public OpenPlatformMgAnchorServiceDummy() {
        ServiceManager.registerService(IOpenPlatformMgAnchorService.class, this);
    }
}
