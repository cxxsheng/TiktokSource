package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC1586930rI0;
import X.C04W4;
import X.C1578910r54;
import X.C1579700r6L;
import X.C1627510sLS;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1575470qzW;
import X.InterfaceC1575560qzf;
import X.InterfaceC1576000r0N;
import X.InterfaceC1578460r4L;
import X.InterfaceC1585910rGM;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IItemShareMessage;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelChatResponse;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.InteractivityInjectService")
/* loaded from: classes27.dex */
public interface IInteractivityInjectService extends IService {
    void appendCastSDKLogCommonParams(Map<String, String> map);

    RedDot audienceRoomBarrageSetting();

    void buildVsRoomLog(DataCenter dataCenter, Map<String, String> map);

    boolean canShowCastDanmakuBtn(DataCenter dataCenter);

    void changeDrawCleanScreen(DataCenter dataCenter, View view, IRoom iRoom);

    Observable<C941030aUE<ChannelChatResponse>> channelChat(long j, long j2, String str, int i, long j3, String str2, String str3);

    void checkThenDoInjectMiniAppParams(IItemShareMessage iItemShareMessage, Map<String, String> map);

    void createChatChannel(C1579700r6L c1579700r6L, boolean z);

    Pair<String, JSONObject> createSamiTokenParams();

    ILivePlayerClient currentClient();

    boolean currentInSubMatchCamera();

    ILivePlayerClient currentPlayer(long j, boolean z);

    void dataChannelMonitorLink(DataCenter dataCenter);

    boolean enableToolbarFastGiftOptimize();

    Class<?> getBackendModelClass();

    void getChannelGreetingManager(C1627510sLS c1627510sLS, Function1<? super InterfaceC1575560qzf, Unit> function1);

    Pair<Boolean, String> getChannelValidStatus(long j);

    InterfaceC1575470qzW getChatChannelCommentFlowPlugin(C1627510sLS c1627510sLS, InterfaceC1576000r0N interfaceC1576000r0N, DataCenter dataCenter);

    C1578910r54 getCurrentChannelTrackInfo();

    long getCurrentChatChannelId();

    InterfaceC1162204Zt<Boolean> getLandscapeDialogState(C1627510sLS c1627510sLS);

    Map<String, String> getLiveAnchorChooseButtonReportParam(String str);

    C1627510sLS getLiveVisibilityControlContext(DataCenter dataCenter);

    String getMatchAgainstLeftName(DataCenter dataCenter);

    String getMatchAgainstRightName(DataCenter dataCenter);

    float getScore(boolean z);

    Integer getVideoTalkRoomSubScene(DataCenter dataCenter);

    String getVrMachineLogStr(DataCenter dataCenter);

    void handleLiveAdExtraData(JSONObject jSONObject);

    long hasSecretChatChannel(String str, String str2);

    void initKmpRoomMessageCenter(long j, IMessageManager iMessageManager);

    boolean isInMultiTabMode(C1627510sLS c1627510sLS);

    boolean isInVrLandscape(DataCenter dataCenter);

    boolean isShowWebAnim();

    boolean isUserEnterMessage();

    void logHighScoreSongLabelClick(String str, String str2, String str3, String str4);

    void logHighScoreSongLabelShow(String str, String str2, String str3, String str4);

    IMessage mockChatEmojiMessageWithResponse(long j, long j2, ChannelChatResponse channelChatResponse);

    IMessage mockChatTextMessageWithResponse(long j, ChannelChatResponse channelChatResponse);

    void muteLivePlayerClient();

    void onMessageSendSuccess(Room room);

    void onShowMiniAppItem(String str);

    void openMiniAppFromPublicScreen(String str);

    void openMiniAppToShare(String str);

    void openPSOperatePanel(IBaseLiveMessage iBaseLiveMessage, Context context, AbstractC1586930rI0 abstractC1586930rI0, InterfaceC1578460r4L interfaceC1578460r4L);

    void preloadMiniAPPForInteractivityShare(String str);

    void preloadMiniApp(String str);

    void reportAdEvent(DataCenter dataCenter, String str, String str2, String str3, long j);

    void sendMessageBoardPin(IMessageBoardInfo iMessageBoardInfo);

    void showLiveFloatWindow(Context context, String str, HashMap<String, String> map);

    Disposable subscribeSEITimePair(long j, Function1<? super C04W4, Unit> function1);

    void subscribeVideoTalkRoomSubScene(DataCenter dataCenter, CompositeDisposable compositeDisposable, InterfaceC1585910rGM interfaceC1585910rGM);

    void traceChatFailed(long j, String str, long j2, String str2, Throwable th);

    boolean trySwitchToChannel(long j);

    void unmuteLivePlayerClient();
}
