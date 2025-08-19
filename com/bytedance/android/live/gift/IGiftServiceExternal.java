package com.bytedance.android.live.gift;

import X.AbstractC1543305uG;
import X.AbstractC1639400sed;
import X.AbstractC281020At7;
import X.AbstractC955140aqz;
import X.C0QHB;
import X.C1593800rT5;
import X.C1639700sf7;
import X.C1645340soD;
import X.InterfaceC1413640mmV;
import X.InterfaceC1529905s6;
import X.InterfaceC15960066p;
import X.InterfaceC1640410sgG;
import X.InterfaceC1646030spK;
import X.InterfaceC1646210spc;
import X.InterfaceC1646220spd;
import X.InterfaceC21212917t6;
import X.InterfaceC2338711GZu;
import X.InterfaceC277280An5;
import X.InterfaceC955150ar0;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.model.Gift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.IPropConsumeResult;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.revenue.service.gift.GiftServiceWrapper")
/* loaded from: classes27.dex */
public interface IGiftServiceExternal extends IService {
    void autoPlayMP4(String str, Long l, String str2);

    void cleanGiftDishCache();

    Long clearAppAssetDir(Boolean bool);

    void clearAssets(String str);

    void clearGiftExposureCache();

    void clearMarkResource();

    Bundle clearOverdueResource();

    void clearSensitiveLRUAsset();

    void downloadAssets(String str, long j, InterfaceC21212917t6 interfaceC21212917t6, int i);

    Gift findGiftById(long j);

    InterfaceC1413640mmV findGiftExtraInfo(long j);

    ILiteGiftProtocol findLiteGiftById(long j);

    AssetsModel getAssets(String str, long j);

    IAssetsManager getAssetsManager();

    String getAssetsPath(String str, long j);

    AbstractC281020At7 getCommentGiftGuideView(Context context);

    InterfaceC2338711GZu getCommonPlayerControllerManager();

    Gift getFastGift();

    LiveRecyclableWidget getGestureGiftGuideWidget();

    LiveRecyclableWidget getGiftEffectInfoLynxWidget();

    LiveRecyclableWidget getGiftFrontSeatLayerEffectWidget();

    Dialog getGiftGuideDialog(Context context, Room room, IUser iUser, InterfaceC1529905s6 interfaceC1529905s6, long j, String str, long j2, String str2, DataCenter dataCenter);

    AbstractC1543305uG getGiftGuidePresenter(DataCenter dataCenter);

    List<InterfaceC277280An5> getGiftNitaViewList();

    List<InterfaceC277280An5> getGiftPanelNitaViewList();

    Class<? extends LiveRecyclableWidget> getGiftPreviewDebugWidget();

    LiveRecyclableWidget getGiftTouchReceiveWidget();

    C1593800rT5 getGiftTrayHeightInfo();

    InterfaceC955150ar0 getGiftTrayPreviewView(Context context, AbstractC955140aqz abstractC955140aqz);

    InterfaceC1646210spc getGiftUIStrategy();

    int getGiftUseDiskCacheSize();

    InterfaceC15960066p getGiftWidget(Context context, LifecycleOwner lifecycleOwner, DataCenter dataCenter, int i);

    Class<? extends Widget> getGiftWidgetClass();

    long getLastEnterRoomTime();

    Widget getMatchRoomGiftTrayWidget();

    Class<? extends Widget> getMultiPlayerClass();

    LiveRecyclableWidget getPKBattlePropEffectWidget();

    LiveRecyclableWidget getPKTrayWidget();

    long getSendGiftMoney();

    long getSendGiftTime();

    long getSensitiveClearAssetSize();

    List<Gift> getStickerGifts();

    LiveRecyclableWidget getTopAtmosphereEffectWidget();

    int getUserConsumeLevel();

    InterfaceC1640410sgG giftPlayControllerManager();

    void initGiftModule(Context context, LifecycleOwner lifecycleOwner, DataCenter dataCenter);

    void initGiftResourceCache();

    void initGiftResourceManager(Context context);

    boolean isAssetsDownloaded(String str, long j);

    boolean isGiftListLoaded();

    void monitorEffectPlayEvent(EffectMessage effectMessage, String str, int i, String str2, JSONObject jSONObject);

    void monitorEffectPlayEvent(IGiftMessage iGiftMessage, String str, int i, String str2, JSONObject jSONObject);

    Observable<JSONObject> observeGiftMsgContent();

    void openGiftEffectConfigurationDialog(Context context, Boolean bool, Boolean bool2);

    void openGroupLiveDialog(String str);

    void receiveStickGiftMSgEvent(IGiftMessage iGiftMessage);

    void registerInRoomService(InterfaceC1646030spK interfaceC1646030spK);

    void registerMonkeyGameEngine(InterfaceC1646220spd interfaceC1646220spd);

    void removeAnimationEngine(GiftType giftType);

    void removeFastGiftFromMap(long j);

    void removeMonkeyGameEngine();

    void removeTemporaryFastGift(long j);

    void reportStickEffectRenderResult(HashMap<String, String> map);

    void reportStickResourceLoadResult(HashMap<String, String> map);

    Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> sendGift(C1645340soD c1645340soD, int i);

    void sendPlayAlphaVideoEvent(C1639700sf7 c1639700sf7);

    Observable<ExtraResponse<IPropConsumeResult, Extra>> sendProp(C1645340soD c1645340soD, int i);

    void setAllowSendToGuest(boolean z);

    void setGiftAnimationEngine(GiftType giftType, C0QHB c0qhb);

    void setTemporaryFastGift(long j);

    void stickFirstFrameEvent(String str, String str2, JSONObject jSONObject, HashMap<String, String> map);

    void syncAssetsList(String str, int i);

    void syncGiftList();

    void syncGiftList(int i);

    void syncGiftList(AbstractC1639400sed abstractC1639400sed, long j, int i, boolean z, String str);

    void syncGiftPanel();

    void syncMultiAnchorList();

    void toggleVideoGiftView(boolean z);

    void triggerGiftAsyncSort(JSONObject jSONObject);

    void unRegisterInRoomService();

    void updateHotRoomInfo(float f, double d, double d2);
}
