package com.bytedance.android.live.openplatform.api.minigame;

import X.C1463530o4y;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleObserver;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.openplatform.impl.base.OpenPlatformMgAnchorServiceImpl")
@ServiceDummyLookup("com.bytedance.android.live.openpMglatform.api.minigame.OpenPlatformMgAnchorServiceDummy")
/* loaded from: classes34.dex */
public interface IOpenPlatformMgAnchorService extends IOpenPlatformMgService {
    LayerDescriptor<? extends LayerContext> getAnchorMiniGameWidgetDescriptor();

    Map<String, String> getMiniGameAppCommonLogMap();

    Map<String, String> getMiniGameLotteryCommonLogMap();

    LifecycleObserver getPreviewMiniGameWidgetLifecycleObserver(Context context, ViewGroup viewGroup, PreviewSourceParam previewSourceParam);

    void handleCommonJSBInvoke(String str, JsonObject jsonObject, Function1<? super JsonObject, Unit> function1);

    boolean isMiniGameMounted();

    boolean isOpeningLynxPanelInGame();

    void mount(Context context, C1463530o4y c1463530o4y);

    void openBottomFeaturePanel(Context context, JSONObject jSONObject);

    void openMountedGame();

    void previewItemClick(Context context);

    void previewSwitchTask(String str, String str2);

    void reportMiniGameAppLog(String str, HashMap<String, String> map);

    void setMountStatus(boolean z);

    void unmount();
}
