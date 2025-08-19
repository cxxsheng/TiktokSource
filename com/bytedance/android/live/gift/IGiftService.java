package com.bytedance.android.live.gift;

import X.AbstractC1543305uG;
import X.AbstractC1639400sed;
import X.AbstractC281020At7;
import X.AbstractC955140aqz;
import X.C0QGH;
import X.C0QHB;
import X.C1639700sf7;
import X.C1645340soD;
import X.C1647850ssG;
import X.InterfaceC1413640mmV;
import X.InterfaceC1529905s6;
import X.InterfaceC15960066p;
import X.InterfaceC1610706Cg;
import X.InterfaceC1636390sZm;
import X.InterfaceC1640410sgG;
import X.InterfaceC1644990sne;
import X.InterfaceC1645360soF;
import X.InterfaceC1646030spK;
import X.InterfaceC1646210spc;
import X.InterfaceC1646220spd;
import X.InterfaceC21212917t6;
import X.InterfaceC2338711GZu;
import X.InterfaceC277280An5;
import X.InterfaceC954680aqF;
import X.InterfaceC955150ar0;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.IPropConsumeResult;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.log.model.SendGiftResultLog;
import com.bytedance.android.livesdk.log.model.WishComboDataLog;
import com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.livesdk.gift.platform.core.GiftServiceKt")
/* loaded from: classes49.dex */
public interface IGiftService extends InterfaceC1636390sZm, IService, InterfaceC1610706Cg {
    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void addGiftSendResultListener(InterfaceC1644990sne interfaceC1644990sne);

    /* synthetic */ boolean allowSendToGuest();

    /* synthetic */ void autoPlayMP4(String str, Long l, String str2);

    /* synthetic */ boolean checkGroupContainerType(int i);

    /* synthetic */ void cleanGiftDishCache();

    /* synthetic */ Long clearAppAssetDir(Boolean bool);

    /* synthetic */ void clearAssets(String str);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void clearBattlePropCardMessageQueue();

    /* synthetic */ void clearGiftExposureCache();

    /* synthetic */ void clearMarkResource();

    /* synthetic */ Bundle clearOverdueResource();

    /* synthetic */ void clearSensitiveLRUAsset();

    /* synthetic */ void closeGiftDialog();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void convertHonorImageModel(IImageModel iImageModel);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ List<String> convertRichContentImageUrls(List<String> list);

    View createView(String str, Context context, AttributeSet attributeSet);

    /* synthetic */ void downloadAssets(String str, long j, InterfaceC21212917t6 interfaceC21212917t6, int i);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void downloadAssets(String str, long j, InterfaceC21212917t6 interfaceC21212917t6, int i, AssetDownloadPriority assetDownloadPriority);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ IGift findGiftById(long j);

    /* synthetic */ InterfaceC1413640mmV findGiftExtraInfo(long j);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ ILiteGiftProtocol findLiteGiftById(long j);

    /* synthetic */ IAssetsModel getAssets(String str, long j);

    @Override // X.InterfaceC1636390sZm
    /* renamed from: getAssetsManager */
    /* synthetic */ IAssetsManager mo306getAssetsManager();

    /* synthetic */ String getAssetsPath(String str, long j);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ AbstractC281020At7 getCommentGiftGuideView(Context context);

    /* synthetic */ InterfaceC2338711GZu getCommonPlayerControllerManager();

    /* synthetic */ IBaseUser getDefaultUserToSendGift();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ IGift getFastGift();

    /* synthetic */ LiveRecyclableWidget getGestureGiftGuideWidget();

    /* synthetic */ LiveRecyclableWidget getGiftEffectInfoLynxWidget();

    /* synthetic */ LiveRecyclableWidget getGiftFrontSeatLayerEffectWidget();

    /* synthetic */ Dialog getGiftGuideDialog(Context context, IRoom iRoom, IBaseUser iBaseUser, InterfaceC1529905s6 interfaceC1529905s6, long j, String str, long j2, String str2, DataCenter dataCenter);

    /* synthetic */ AbstractC1543305uG getGiftGuidePresenter(DataCenter dataCenter);

    IGiftMessage getGiftMessage(long j, ISendGiftResult iSendGiftResult, IBaseUser iBaseUser);

    /* synthetic */ List<InterfaceC277280An5> getGiftNitaViewList();

    /* synthetic */ List<InterfaceC277280An5> getGiftPanelNitaViewList();

    /* synthetic */ Class<? extends LiveRecyclableWidget> getGiftPreviewDebugWidget();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ C0QGH getGiftRenderFilterWrapper();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ BehaviorSubject<Long> getGiftSelectObservable();

    /* synthetic */ LiveRecyclableWidget getGiftTouchReceiveWidget();

    /* synthetic */ InterfaceC955150ar0 getGiftTrayPreviewView(Context context, AbstractC955140aqz abstractC955140aqz);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ boolean getGiftTraySwitch();

    /* synthetic */ InterfaceC1646210spc getGiftUIStrategy();

    /* synthetic */ int getGiftUseDiskCacheSize();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ InterfaceC954680aqF getGiftWallPreRequestManager();

    /* synthetic */ InterfaceC15960066p getGiftWidget(Context context, LifecycleOwner lifecycleOwner, DataCenter dataCenter, int i);

    /* synthetic */ Class<? extends Widget> getGiftWidgetClass();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ List<IBaseUser> getGroupMemberList();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ int getGroupMemberNum();

    /* synthetic */ boolean getIsNewGiftPanel();

    /* synthetic */ long getLastEnterRoomTime();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ Widget getMatchRoomGiftTrayWidget();

    /* synthetic */ Class<? extends Widget> getMultiPlayerClass();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ boolean getNeedShowGiftEffectSwitch();

    /* synthetic */ LiveRecyclableWidget getPKBattlePropEffectWidget();

    /* synthetic */ LiveRecyclableWidget getPKTrayWidget();

    /* synthetic */ long getSendGiftMoney();

    SendGiftResultLog getSendGiftResultLog(ISendGiftResult iSendGiftResult);

    /* synthetic */ long getSendGiftTime();

    /* synthetic */ long getSensitiveClearAssetSize();

    /* synthetic */ List<IGift> getStickerGifts();

    /* synthetic */ LiveRecyclableWidget getTopAtmosphereEffectWidget();

    /* synthetic */ int getUserConsumeLevel();

    WishComboDataLog getWishComboDataMap();

    /* synthetic */ InterfaceC1640410sgG giftPlayControllerManager();

    /* synthetic */ boolean hasExpiredPKPropCard();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ boolean hasPKPropCard();

    /* synthetic */ void initGiftEffectDialog();

    /* synthetic */ void initGiftModule(Context context, LifecycleOwner lifecycleOwner, DataCenter dataCenter);

    /* synthetic */ void initGiftResourceCache();

    /* synthetic */ void initGiftResourceManager(Context context);

    /* synthetic */ boolean isAssetsDownloaded(String str, long j);

    /* synthetic */ boolean isGiftListLoaded();

    /* synthetic */ boolean isVSGiftIconShow(DataCenter dataCenter);

    void monitorEffectPlayEvent(EffectMessage effectMessage, String str, int i, String str2, JSONObject jSONObject);

    void monitorEffectPlayEvent(IGiftMessage iGiftMessage, String str, int i, String str2, JSONObject jSONObject);

    /* synthetic */ boolean needFrequencyRoomNotifyMessage();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void notifyLowPriorityDownloadTask(Boolean bool);

    /* synthetic */ Observable<JSONObject> observeGiftMsgContent();

    Observable onDialogHide();

    void openGiftDialog(int i);

    /* synthetic */ void openGiftDialog(int i, long j, Bundle bundle, String str, long j2);

    /* synthetic */ void openGiftDialog(int i, long j, Bundle bundle, List<String> list, boolean z, String str);

    /* synthetic */ void openGiftDialog(int i, long j, String str, Bundle bundle, int i2, JSONObject jSONObject);

    /* synthetic */ void openGiftDialog(int i, long j, String str, Bundle bundle, int i2, JSONObject jSONObject, String str2);

    /* synthetic */ void openGiftDialog(int i, long j, String str, Bundle bundle, JSONObject jSONObject);

    /* synthetic */ void openGiftDialog(int i, IBaseUser iBaseUser);

    /* synthetic */ void openGiftDialog(IBaseUser iBaseUser);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void openGiftDialog(IBaseUser iBaseUser, Bundle bundle);

    /* synthetic */ void openGiftDialog(String str);

    /* synthetic */ void openGiftDialog(String str, IBaseUser iBaseUser);

    /* synthetic */ void openGiftDialog(String str, IBaseUser iBaseUser, Bundle bundle);

    /* synthetic */ void openGiftEffectConfigurationDialog(Context context, Boolean bool, Boolean bool2);

    /* synthetic */ void openGroupLiveDialog(String str);

    /* synthetic */ void openInteractGiftDialog(Context context, int i, Long l, String str, Function0<Unit> function0, DialogInterface.OnDismissListener onDismissListener);

    /* synthetic */ void playUsePropCardAnimation(IImageModel iImageModel, Pair<Integer, Integer> pair);

    /* synthetic */ void playUsePropCardAnimationOnLeftCount(IImageModel iImageModel, View view);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void processRevenueApiResponse(String str, JSONObject jSONObject);

    /* synthetic */ void receiveBattleDrawPropCardMessage(IBattleDrawPropCardMessage iBattleDrawPropCardMessage);

    void receiveStickGiftMSgEvent(IGiftMessage iGiftMessage);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void registerGiftPreviewDebugWidgetInstance(LiveRecyclableWidget liveRecyclableWidget);

    /* synthetic */ void registerInRoomService(InterfaceC1646030spK interfaceC1646030spK);

    /* synthetic */ void registerMonkeyGameEngine(InterfaceC1646220spd interfaceC1646220spd);

    /* synthetic */ void registerRecommendReceiver(long j, String str, Map<String, String> map, Map<String, String> map2);

    /* synthetic */ void registerRecommendReceiver(String str, String str2, Map<String, String> map, Map<String, String> map2);

    /* synthetic */ void removeAnimationEngine(GiftType giftType);

    /* synthetic */ void removeFastGiftFromMap(long j);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void removeGiftSendResultListener(InterfaceC1644990sne interfaceC1644990sne);

    /* synthetic */ void removeMonkeyGameEngine();

    /* synthetic */ void removeTemporaryFastGift(long j);

    void reportStickEffectRenderResult(HashMap<String, String> map);

    void reportStickResourceLoadResult(HashMap<String, String> map);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> sendGift(C1645340soD c1645340soD, int i);

    /* synthetic */ void sendPlayAlphaVideoEvent(C1639700sf7 c1639700sf7);

    /* synthetic */ Observable<ExtraResponse<IPropConsumeResult, Extra>> sendProp(C1645340soD c1645340soD, int i);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void setAllowSendToGuest(boolean z);

    /* synthetic */ void setDefaultUserToSendGift(IBaseUser iBaseUser);

    /* synthetic */ void setGiftAnimationEngine(GiftType giftType, C0QHB c0qhb);

    /* synthetic */ void setGiftTraySwitch(boolean z);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void setNeedShowGiftEffectSwitch(boolean z);

    /* synthetic */ void setTemporaryFastGift(long j);

    InterfaceC1645360soF startSendMultiGift(C1645340soD c1645340soD);

    void stickFirstFrameEvent(String str, String str2, JSONObject jSONObject, HashMap<String, String> map);

    Observable<Boolean> subscribeOnBanner();

    @Override // X.InterfaceC1636390sZm
    void syncAssetsList(String str, int i);

    /* synthetic */ void syncGiftList();

    @Override // X.InterfaceC1636390sZm
    void syncGiftList(int i);

    /* synthetic */ void syncGiftList(AbstractC1639400sed abstractC1639400sed, long j, int i, boolean z, String str);

    /* synthetic */ void syncGiftListById(AbstractC1639400sed abstractC1639400sed, long j, int i, boolean z, String str, Long l, boolean z2);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void syncGiftPanel();

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void syncMultiAnchorList();

    /* synthetic */ void toggleVideoGiftView(boolean z);

    @Override // X.InterfaceC1636390sZm
    /* synthetic */ void triggerGiftAsyncSort(JSONObject jSONObject);

    /* synthetic */ void unRegisterInRoomService();

    /* synthetic */ void unRegisterRecommendReceiver(String str, Map<String, String> map);

    @Override // X.InterfaceC1636390sZm
    void updateGiftTrayPosition(C1647850ssG c1647850ssG);

    /* synthetic */ void updateHotRoomInfo(float f, double d, double d2);
}
