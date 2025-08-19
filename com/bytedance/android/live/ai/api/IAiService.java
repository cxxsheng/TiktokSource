package com.bytedance.android.live.ai.api;

import X.AbstractC911030Zhq;
import X.InterfaceC212557180a;
import X.InterfaceC630880Oi3;
import X.InterfaceC910760ZhP;
import X.InterfaceC910970Zhk;
import X.InterfaceC912220Zjl;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.ai.api.anchor.IAudioCallback;
import com.bytedance.android.live.ai.api.anchor.IBroadcastLifecycleListener;
import com.bytedance.android.live.ai.api.anchor.IBroadcastPreviewLifecycleListener;
import com.bytedance.android.live.ai.api.anchor.IVideoCallback;
import com.bytedance.android.live.ai.api.har.LiveHarService;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.ai.impl.AiService")
/* loaded from: classes16.dex */
public interface IAiService extends IService {
    InterfaceC630880Oi3 anchorAiService();

    IAudioCallback audioCallback();

    IBroadcastLifecycleListener broadcastLifecycleListener();

    IBroadcastPreviewLifecycleListener broadcastPreviewLifecycleListener();

    boolean enableAnchorContentDetect(LiveMode liveMode);

    Map<String, String> findDynamicSRRecord(ILivePlayerClient iLivePlayerClient);

    LiveHarService getHarService();

    InterfaceC212557180a getOhrService();

    List<IRoomLifecycleObserverAdapter> getRoomLifecycleObserverList();

    LinkedList<Long> getRoomListNotToPredictResolution();

    void handleAction(int i, JSONObject jSONObject, InterfaceC910970Zhk interfaceC910970Zhk);

    void handleMessage(JSONObject jSONObject);

    boolean isAiEngineReady();

    boolean isAnchorAsrEnable();

    boolean isAnchorOcrEnable();

    boolean isAnchorPornDetectEnable();

    boolean isAnchorQrCodeDetectEnable();

    boolean isDynamicSREnable();

    void preInit();

    boolean predict(AbstractC911030Zhq abstractC911030Zhq);

    String predictResolution();

    void registerGiftAssetDownloadCallback(InterfaceC912220Zjl interfaceC912220Zjl);

    void registerGiftAsyncSortCallback(InterfaceC912220Zjl interfaceC912220Zjl);

    void registerGiftListPreloadCallback(InterfaceC912220Zjl interfaceC912220Zjl);

    void registerLinkPanelPreloadCallback(InterfaceC912220Zjl interfaceC912220Zjl);

    void removeGiftAssetDownloadCallback();

    void removeGiftAsyncSortCallback();

    void removeGiftListPreloadCallback();

    void removeLinkPanelPreloadCallback();

    IRoomLifecycleObserverAdapter roomLifecycleObserver();

    boolean runPredict(String str, JSONObject jSONObject, InterfaceC910970Zhk interfaceC910970Zhk);

    void setResolutionStrategyInput(IRoom iRoom, int i);

    void setRoomListNotToPredictResolution(IRoom iRoom);

    void showDebugDialog(FragmentActivity fragmentActivity);

    void stopGameDetailPreloadPredict();

    void stopGamePredict();

    void triggerDrawerPredict(JSONObject jSONObject);

    void triggerGameDetailPreloadPredict(JSONObject jSONObject, InterfaceC910760ZhP interfaceC910760ZhP);

    void triggerGamePredict(JSONObject jSONObject, InterfaceC910760ZhP interfaceC910760ZhP);

    void triggerGiftAsyncSort(JSONObject jSONObject);

    boolean triggerInnerPredict(JSONObject jSONObject, InterfaceC910970Zhk interfaceC910970Zhk);

    void triggerLinkPanelPredict(JSONObject jSONObject);

    void triggerPreviewWormholePreloadPredict(JSONObject jSONObject);

    void triggerResolutionPredict();

    void triggerSRPredict();

    void triggerSkylightPreloadPredict(JSONObject jSONObject, InterfaceC910970Zhk interfaceC910970Zhk);

    IVideoCallback videoCallback();

    /* loaded from: classes52.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ boolean runPredict$default(IAiService iAiService, String str, JSONObject jSONObject, InterfaceC910970Zhk interfaceC910970Zhk, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    interfaceC910970Zhk = null;
                }
                return iAiService.runPredict(str, jSONObject, interfaceC910970Zhk);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runPredict");
        }
    }
}
