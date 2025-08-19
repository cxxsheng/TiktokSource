package com.bytedance.android.live.revenue.service.gift;

import X.AbstractC1543305uG;
import X.AbstractC1639400sed;
import X.AbstractC281020At7;
import X.AbstractC955140aqz;
import X.C0QHB;
import X.C1593800rT5;
import X.C1621630sBy;
import X.C1638140scb;
import X.C1638650sdQ;
import X.C1639700sf7;
import X.C1642800sk7;
import X.C1645340soD;
import X.C1645650soi;
import X.C20896916jE;
import X.InterfaceC1313260kAb;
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
import X.InterfaceC647460PKz;
import X.InterfaceC955150ar0;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.gift.GiftType;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.service.base.RevenueExposedWrapperBase;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.model.Gift;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.IPropConsumeResult;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveGiftService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class GiftServiceWrapper extends RevenueExposedWrapperBase<IGiftService> implements IGiftCoreService, ILiveGiftService, IGiftServiceExternal, IService, InterfaceC1313260kAb {
    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void openGiftDialog(int i, long j, Bundle bundle, String refId, long j2) {
        Intrinsics.checkNotNullParameter(refId, "refId");
        getRealInstance().openGiftDialog(i, j, bundle, refId, j2);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService, com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    public void openGiftDialog(int i, long j, Bundle bundle, List<String> list, boolean z, String str) {
        getRealInstance().openGiftDialog(i, j, bundle, list, z, str);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService, com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    public void openGiftDialog(int i, long j, String toUserId, Bundle bundle, int i2, JSONObject jSONObject, String str) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        getRealInstance().openGiftDialog(i, j, toUserId, bundle, i2, jSONObject, str);
    }

    public GiftServiceWrapper() {
        super(IGiftService.class);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public boolean allowSendToGuest() {
        return getRealInstance().allowSendToGuest();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void cleanGiftDishCache() {
        getRealInstance().cleanGiftDishCache();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void clearGiftExposureCache() {
        getRealInstance().clearGiftExposureCache();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void clearMarkResource() {
        getRealInstance().clearMarkResource();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public Bundle clearOverdueResource() {
        Bundle bundleClearOverdueResource = getRealInstance().clearOverdueResource();
        Intrinsics.checkNotNullExpressionValue(bundleClearOverdueResource, "clearOverdueResource(...)");
        return bundleClearOverdueResource;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void clearSensitiveLRUAsset() {
        getRealInstance().clearSensitiveLRUAsset();
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void closeGiftDialog() {
        getRealInstance().closeGiftDialog();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public IAssetsManager getAssetsManager() {
        IAssetsManager iAssetsManagerMo306getAssetsManager = getRealInstance().mo306getAssetsManager();
        Intrinsics.checkNotNullExpressionValue(iAssetsManagerMo306getAssetsManager, "getAssetsManager(...)");
        return iAssetsManagerMo306getAssetsManager;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public InterfaceC2338711GZu getCommonPlayerControllerManager() {
        InterfaceC2338711GZu commonPlayerControllerManager = getRealInstance().getCommonPlayerControllerManager();
        Intrinsics.checkNotNullExpressionValue(commonPlayerControllerManager, "getCommonPlayerControllerManager(...)");
        return commonPlayerControllerManager;
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public IBaseUser getDefaultUserToSendGift() {
        return getRealInstance().getDefaultUserToSendGift();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public LiveRecyclableWidget getGestureGiftGuideWidget() {
        LiveRecyclableWidget gestureGiftGuideWidget = getRealInstance().getGestureGiftGuideWidget();
        Intrinsics.checkNotNullExpressionValue(gestureGiftGuideWidget, "getGestureGiftGuideWidget(...)");
        return gestureGiftGuideWidget;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public LiveRecyclableWidget getGiftEffectInfoLynxWidget() {
        LiveRecyclableWidget giftEffectInfoLynxWidget = getRealInstance().getGiftEffectInfoLynxWidget();
        Intrinsics.checkNotNullExpressionValue(giftEffectInfoLynxWidget, "getGiftEffectInfoLynxWidget(...)");
        return giftEffectInfoLynxWidget;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public LiveRecyclableWidget getGiftFrontSeatLayerEffectWidget() {
        LiveRecyclableWidget giftFrontSeatLayerEffectWidget = getRealInstance().getGiftFrontSeatLayerEffectWidget();
        Intrinsics.checkNotNullExpressionValue(giftFrontSeatLayerEffectWidget, "getGiftFrontSeatLayerEffectWidget(...)");
        return giftFrontSeatLayerEffectWidget;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveGiftService, com.bytedance.android.live.gift.IGiftServiceExternal
    public List<InterfaceC277280An5> getGiftNitaViewList() {
        List<InterfaceC277280An5> giftNitaViewList = getRealInstance().getGiftNitaViewList();
        Intrinsics.checkNotNullExpressionValue(giftNitaViewList, "getGiftNitaViewList(...)");
        return giftNitaViewList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveGiftService, com.bytedance.android.live.gift.IGiftServiceExternal
    public List<InterfaceC277280An5> getGiftPanelNitaViewList() {
        List<InterfaceC277280An5> giftPanelNitaViewList = getRealInstance().getGiftPanelNitaViewList();
        Intrinsics.checkNotNullExpressionValue(giftPanelNitaViewList, "getGiftPanelNitaViewList(...)");
        return giftPanelNitaViewList;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public Class<? extends LiveRecyclableWidget> getGiftPreviewDebugWidget() {
        Class<? extends LiveRecyclableWidget> giftPreviewDebugWidget = getRealInstance().getGiftPreviewDebugWidget();
        Intrinsics.checkNotNullExpressionValue(giftPreviewDebugWidget, "getGiftPreviewDebugWidget(...)");
        return giftPreviewDebugWidget;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public LiveRecyclableWidget getGiftTouchReceiveWidget() {
        LiveRecyclableWidget giftTouchReceiveWidget = getRealInstance().getGiftTouchReceiveWidget();
        Intrinsics.checkNotNullExpressionValue(giftTouchReceiveWidget, "getGiftTouchReceiveWidget(...)");
        return giftTouchReceiveWidget;
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public boolean getGiftTraySwitch() {
        return getRealInstance().getGiftTraySwitch();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public InterfaceC1646210spc getGiftUIStrategy() {
        InterfaceC1646210spc giftUIStrategy = getRealInstance().getGiftUIStrategy();
        Intrinsics.checkNotNullExpressionValue(giftUIStrategy, "getGiftUIStrategy(...)");
        return giftUIStrategy;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public int getGiftUseDiskCacheSize() {
        return getRealInstance().getGiftUseDiskCacheSize();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public Class<? extends Widget> getGiftWidgetClass() {
        Class<? extends Widget> giftWidgetClass = getRealInstance().getGiftWidgetClass();
        Intrinsics.checkNotNullExpressionValue(giftWidgetClass, "getGiftWidgetClass(...)");
        return giftWidgetClass;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public long getLastEnterRoomTime() {
        return getRealInstance().getLastEnterRoomTime();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public Widget getMatchRoomGiftTrayWidget() {
        Widget matchRoomGiftTrayWidget = getRealInstance().getMatchRoomGiftTrayWidget();
        Intrinsics.checkNotNullExpressionValue(matchRoomGiftTrayWidget, "getMatchRoomGiftTrayWidget(...)");
        return matchRoomGiftTrayWidget;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public Class<? extends Widget> getMultiPlayerClass() {
        return getRealInstance().getMultiPlayerClass();
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public boolean getNeedShowGiftEffectSwitch() {
        return getRealInstance().getNeedShowGiftEffectSwitch();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public LiveRecyclableWidget getPKBattlePropEffectWidget() {
        LiveRecyclableWidget pKBattlePropEffectWidget = getRealInstance().getPKBattlePropEffectWidget();
        Intrinsics.checkNotNullExpressionValue(pKBattlePropEffectWidget, "getPKBattlePropEffectWidget(...)");
        return pKBattlePropEffectWidget;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public LiveRecyclableWidget getPKTrayWidget() {
        LiveRecyclableWidget pKTrayWidget = getRealInstance().getPKTrayWidget();
        Intrinsics.checkNotNullExpressionValue(pKTrayWidget, "getPKTrayWidget(...)");
        return pKTrayWidget;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public long getSendGiftMoney() {
        return getRealInstance().getSendGiftMoney();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public long getSendGiftTime() {
        return getRealInstance().getSendGiftTime();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public long getSensitiveClearAssetSize() {
        return getRealInstance().getSensitiveClearAssetSize();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public LiveRecyclableWidget getTopAtmosphereEffectWidget() {
        LiveRecyclableWidget topAtmosphereEffectWidget = getRealInstance().getTopAtmosphereEffectWidget();
        Intrinsics.checkNotNullExpressionValue(topAtmosphereEffectWidget, "getTopAtmosphereEffectWidget(...)");
        return topAtmosphereEffectWidget;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public int getUserConsumeLevel() {
        return getRealInstance().getUserConsumeLevel();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public InterfaceC1640410sgG giftPlayControllerManager() {
        InterfaceC1640410sgG interfaceC1640410sgGGiftPlayControllerManager = getRealInstance().giftPlayControllerManager();
        Intrinsics.checkNotNullExpressionValue(interfaceC1640410sgGGiftPlayControllerManager, "giftPlayControllerManager(...)");
        return interfaceC1640410sgGGiftPlayControllerManager;
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void initGiftEffectDialog() {
        getRealInstance().initGiftEffectDialog();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void initGiftResourceCache() {
        getRealInstance().initGiftResourceCache();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public boolean isGiftListLoaded() {
        return getRealInstance().isGiftListLoaded();
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public boolean needFrequencyRoomNotifyMessage() {
        return getRealInstance().needFrequencyRoomNotifyMessage();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public Observable<JSONObject> observeGiftMsgContent() {
        return getRealInstance().observeGiftMsgContent();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void removeMonkeyGameEngine() {
        getRealInstance().removeMonkeyGameEngine();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void syncGiftPanel() {
        getRealInstance().syncGiftPanel();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void syncMultiAnchorList() {
        getRealInstance().syncMultiAnchorList();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void unRegisterInRoomService() {
        getRealInstance().unRegisterInRoomService();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public Gift getFastGift() {
        IGift fastGift = getRealInstance().getFastGift();
        if (fastGift instanceof Gift) {
            return (Gift) fastGift;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveGiftService, com.bytedance.android.live.gift.IGiftServiceExternal
    public void syncGiftList() {
        getRealInstance().syncGiftList();
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public C1593800rT5 getGiftTrayHeightInfo() {
        int i;
        int i2 = R.dimen.__res_0x7f070b9e;
        int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b9e);
        int iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070ba5);
        boolean zLIZ = ((C1638140scb) C1638650sdQ.LJIJI.getValue(null, C1638650sdQ.LIZ[18])).LIZ();
        if (zLIZ) {
            i = R.dimen.__res_0x7f070b95;
        } else {
            i = R.dimen.__res_0x7f070b93;
        }
        int iLJIIIIZZ3 = C1621630sBy.LJIIIIZZ(i) + iLJIIIIZZ;
        if (!zLIZ) {
            i2 = R.dimen.__res_0x7f070b9f;
        }
        return new C1593800rT5(iLJIIIIZZ, iLJIIIIZZ2, iLJIIIIZZ3, C1621630sBy.LJIIIIZZ(i2) + iLJIIIIZZ);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public List<Gift> getStickerGifts() {
        List<IGift> stickerGifts = getRealInstance().getStickerGifts();
        Intrinsics.checkNotNullExpressionValue(stickerGifts, "getStickerGifts(...)");
        ArrayList arrayList = new ArrayList();
        for (IGift iGift : stickerGifts) {
            if ((iGift instanceof Gift) && iGift != null) {
                arrayList.add(iGift);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void reportStickEffectRenderResult(HashMap<String, String> map) {
        if (map != null) {
            C1645650soi.LJJJJ(map);
        }
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void reportStickResourceLoadResult(HashMap<String, String> map) {
        if (map != null) {
            C1645650soi.LJJJIL(map);
        }
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public boolean checkGroupContainerType(int i) {
        return getRealInstance().checkGroupContainerType(i);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public /* bridge */ /* synthetic */ Long clearAppAssetDir(Boolean bool) {
        return clearAppAssetDir(bool.booleanValue());
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void clearAssets(String str) {
        getRealInstance().clearAssets(str);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public InterfaceC1413640mmV findGiftExtraInfo(long j) {
        return getRealInstance().findGiftExtraInfo(j);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService, com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    public ILiteGiftProtocol findLiteGiftById(long j) {
        return getRealInstance().findLiteGiftById(j);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public AbstractC281020At7 getCommentGiftGuideView(Context context) {
        return getRealInstance().getCommentGiftGuideView(context);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public AbstractC1543305uG getGiftGuidePresenter(DataCenter dataCenter) {
        AbstractC1543305uG giftGuidePresenter = getRealInstance().getGiftGuidePresenter(dataCenter);
        Intrinsics.checkNotNullExpressionValue(giftGuidePresenter, "getGiftGuidePresenter(...)");
        return giftGuidePresenter;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveGiftService, com.bytedance.android.live.gift.IGiftServiceExternal
    public void initGiftResourceManager(Context context) {
        getRealInstance().initGiftResourceManager(context);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public boolean isVSGiftIconShow(DataCenter dataCenter) {
        return getRealInstance().isVSGiftIconShow(dataCenter);
    }

    @Override // com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    public void openGiftDialog(IBaseUser iBaseUser) {
        getRealInstance().openGiftDialog(iBaseUser);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void openGroupLiveDialog(String str) {
        getRealInstance().openGroupLiveDialog(str);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void receiveStickGiftMSgEvent(IGiftMessage giftMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        C1642800sk7.LJJIIZI(giftMessage, true, false);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void registerInRoomService(InterfaceC1646030spK interfaceC1646030spK) {
        getRealInstance().registerInRoomService(interfaceC1646030spK);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void registerMonkeyGameEngine(InterfaceC1646220spd interfaceC1646220spd) {
        getRealInstance().registerMonkeyGameEngine(interfaceC1646220spd);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void removeAnimationEngine(GiftType giftType) {
        getRealInstance().removeAnimationEngine(giftType);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void removeFastGiftFromMap(long j) {
        getRealInstance().removeFastGiftFromMap(j);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void removeTemporaryFastGift(long j) {
        getRealInstance().removeTemporaryFastGift(j);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void sendPlayAlphaVideoEvent(C1639700sf7 c1639700sf7) {
        getRealInstance().sendPlayAlphaVideoEvent(c1639700sf7);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void setAllowSendToGuest(boolean z) {
        getRealInstance().setAllowSendToGuest(z);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void setDefaultUserToSendGift(User user) {
        getRealInstance().setDefaultUserToSendGift(user);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void setGiftTraySwitch(boolean z) {
        getRealInstance().setGiftTraySwitch(z);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void setNeedShowGiftEffectSwitch(boolean z) {
        getRealInstance().setNeedShowGiftEffectSwitch(z);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void setTemporaryFastGift(long j) {
        getRealInstance().setTemporaryFastGift(j);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void toggleVideoGiftView(boolean z) {
        getRealInstance().toggleVideoGiftView(z);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void triggerGiftAsyncSort(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        getRealInstance().triggerGiftAsyncSort(params);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void addGiftSendResultListener(InterfaceC647460PKz interfaceC647460PKz) {
        C20896916jE c20896916jE;
        IGiftService realInstance = getRealInstance();
        if (interfaceC647460PKz != null) {
            c20896916jE = new C20896916jE(interfaceC647460PKz);
        } else {
            c20896916jE = null;
        }
        realInstance.addGiftSendResultListener(c20896916jE);
    }

    public Long clearAppAssetDir(boolean z) {
        Long lClearAppAssetDir = getRealInstance().clearAppAssetDir(Boolean.valueOf(z));
        Intrinsics.checkNotNullExpressionValue(lClearAppAssetDir, "clearAppAssetDir(...)");
        return lClearAppAssetDir;
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService, com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    public Gift findGiftById(long j) {
        IGift iGiftFindGiftById = getRealInstance().findGiftById(j);
        if (iGiftFindGiftById instanceof Gift) {
            return (Gift) iGiftFindGiftById;
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void openGiftDialog(int i) {
        getRealInstance().openGiftDialog(i);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void removeGiftSendResultListener(InterfaceC647460PKz interfaceC647460PKz) {
        C20896916jE c20896916jE;
        IGiftService realInstance = getRealInstance();
        if (interfaceC647460PKz != null) {
            c20896916jE = new C20896916jE(interfaceC647460PKz);
        } else {
            c20896916jE = null;
        }
        realInstance.removeGiftSendResultListener(c20896916jE);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    @Deprecated(message = "Deprecated in Java")
    public void openGiftDialog(String str) {
        getRealInstance().openGiftDialog(str);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void syncGiftList(int i) {
        getRealInstance().syncGiftList(i);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService, com.bytedance.android.live.gift.IGiftServiceExternal
    public String getAssetsPath(String str, long j) {
        return getRealInstance().getAssetsPath(str, j);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public InterfaceC955150ar0 getGiftTrayPreviewView(Context context, AbstractC955140aqz abstractC955140aqz) {
        return getRealInstance().getGiftTrayPreviewView(context, abstractC955140aqz);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public boolean isAssetsDownloaded(String str, long j) {
        return getRealInstance().isAssetsDownloaded(str, j);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> sendGift(C1645340soD c1645340soD, int i) {
        return getRealInstance().sendGift(c1645340soD, i);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public Observable<ExtraResponse<IPropConsumeResult, Extra>> sendProp(C1645340soD c1645340soD, int i) {
        Observable<ExtraResponse<IPropConsumeResult, Extra>> observableSendProp = getRealInstance().sendProp(c1645340soD, i);
        Intrinsics.checkNotNullExpressionValue(observableSendProp, "sendProp(...)");
        return observableSendProp;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void setGiftAnimationEngine(GiftType giftType, C0QHB c0qhb) {
        getRealInstance().setGiftAnimationEngine(giftType, c0qhb);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveGiftService, com.bytedance.android.live.gift.IGiftServiceExternal
    public void syncAssetsList(String str, int i) {
        getRealInstance().syncAssetsList(str, i);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void unRegisterRecommendReceiver(String reason, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        getRealInstance().unRegisterRecommendReceiver(reason, map);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public AssetsModel getAssets(String str, long j) {
        IAssetsModel assets = getRealInstance().getAssets(str, j);
        if (assets instanceof AssetsModel) {
            return (AssetsModel) assets;
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    public void openGiftDialog(IBaseUser iBaseUser, Bundle bundle) {
        getRealInstance().openGiftDialog(iBaseUser, bundle);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void openGiftDialog(int i, User user) {
        getRealInstance().openGiftDialog(i, user);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    @Deprecated(message = "Deprecated in Java")
    public void openGiftDialog(String str, User user) {
        getRealInstance().openGiftDialog(str, user);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void autoPlayMP4(String str, Long l, String str2) {
        getRealInstance().autoPlayMP4(str, l, str2);
    }

    @Override // X.InterfaceC1313260kAb
    public View createView(String str, Context context, AttributeSet attributeSet) {
        return getRealInstance().createView(str, context, attributeSet);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void initGiftModule(Context context, LifecycleOwner lifecycleOwner, DataCenter dataCenter) {
        getRealInstance().initGiftModule(context, lifecycleOwner, dataCenter);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public /* bridge */ /* synthetic */ void openGiftEffectConfigurationDialog(Context context, Boolean bool, Boolean bool2) {
        openGiftEffectConfigurationDialog(context, bool.booleanValue(), bool2.booleanValue());
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void updateHotRoomInfo(float f, double d, double d2) {
        getRealInstance().updateHotRoomInfo(f, d, d2);
    }

    public void openGiftEffectConfigurationDialog(Context context, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        getRealInstance().openGiftEffectConfigurationDialog(context, Boolean.valueOf(z), Boolean.valueOf(z2));
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void downloadAssets(String str, long j, InterfaceC21212917t6 interfaceC21212917t6, int i) {
        getRealInstance().downloadAssets(str, j, interfaceC21212917t6, i);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public InterfaceC15960066p getGiftWidget(Context context, LifecycleOwner lifecycleOwner, DataCenter dataCenter, int i) {
        InterfaceC15960066p giftWidget = getRealInstance().getGiftWidget(context, lifecycleOwner, dataCenter, i);
        Intrinsics.checkNotNullExpressionValue(giftWidget, "getGiftWidget(...)");
        return giftWidget;
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void stickFirstFrameEvent(String str, String str2, JSONObject jSONObject, HashMap<String, String> param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1642800sk7.LIZ.onStickerGiftFirstFrameEvent(str, jSONObject, param);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void registerRecommendReceiver(long j, String reason, Map<String, String> map, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        getRealInstance().registerRecommendReceiver(j, reason, map, map2);
    }

    @Override // com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService
    public void registerRecommendReceiver(String targetUid, String reason, Map<String, String> map, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        Intrinsics.checkNotNullParameter(reason, "reason");
        getRealInstance().registerRecommendReceiver(targetUid, reason, map, map2);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void monitorEffectPlayEvent(EffectMessage message, String step, int i, String str, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(step, "step");
        C1642800sk7.LJIJI(message, step, i, str, jSONObject);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void syncGiftList(AbstractC1639400sed abstractC1639400sed, long j, int i, boolean z, String str) {
        getRealInstance().syncGiftList(abstractC1639400sed, j, i, z, str);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public void monitorEffectPlayEvent(IGiftMessage giftMessage, String step, int i, String str, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        Intrinsics.checkNotNullParameter(step, "step");
        C1642800sk7.LJIILLIIL(giftMessage, step, i, str, jSONObject);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void openGiftDialog(int i, long j, String toUserId, Bundle bundle, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        getRealInstance().openGiftDialog(i, j, toUserId, bundle, jSONObject);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void openInteractGiftDialog(Context context, int i, Long l, String clickFrom, Function0<Unit> function0, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        getRealInstance().openInteractGiftDialog(context, i, l, clickFrom, function0, onDismissListener);
    }

    @Override // com.bytedance.android.live.core.gift.IGiftCoreService
    public void openGiftDialog(int i, long j, String toUserId, Bundle bundle, int i2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        getRealInstance().openGiftDialog(i, j, toUserId, bundle, i2, jSONObject);
    }

    @Override // com.bytedance.android.live.gift.IGiftServiceExternal
    public Dialog getGiftGuideDialog(Context context, Room room, IUser iUser, InterfaceC1529905s6 interfaceC1529905s6, long j, String str, long j2, String str2, DataCenter dataCenter) {
        Dialog giftGuideDialog = getRealInstance().getGiftGuideDialog(context, room, iUser, interfaceC1529905s6, j, str, j2, str2, dataCenter);
        Intrinsics.checkNotNullExpressionValue(giftGuideDialog, "getGiftGuideDialog(...)");
        return giftGuideDialog;
    }
}
