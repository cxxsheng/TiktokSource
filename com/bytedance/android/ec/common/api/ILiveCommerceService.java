package com.bytedance.android.ec.common.api;

import X.C0OPG;
import X.InterfaceC624400OUh;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.ECPromotionCampaign;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.shopping.api.common.TickListener;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface ILiveCommerceService {
    void addCartMotionByPosition(Context context, float[] fArr, float[] fArr2, long j, String str, Function0<Unit> function0);

    void addExplainChangeListener(IExplainChangeListener iExplainChangeListener, String str);

    void attachWindow(Activity activity, String str, Window window, Function2<? super Boolean, ? super Integer, Unit> function2);

    boolean checkCampaign(ECPromotionCampaign eCPromotionCampaign, long j);

    void clearScreenUpon(int i, String str);

    ECUIPromotion convertPromotion(ECPromotion eCPromotion, Context context, long j, Boolean bool, long j2);

    ECUIPromotionV2 convertPromotionV2(C0OPG c0opg, String str);

    ILivePromotionCard createPromotionCard(ViewGroup viewGroup, LivePromotionCardArgument livePromotionCardArgument, boolean z);

    void destroyTickManager();

    void detachWindow(Activity activity, String str, Window window);

    void doPromotionListCartEntryIconMotion();

    <T> void executeLiveAtomicAbility(Context context, String str, String str2, T t2, Object obj, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2);

    String generateAddToCartEntranceInfo(HashMap<String, String> map);

    IBottomRightCardManager getBottomRightCardManager(Context context, ILiveRoomInfo iLiveRoomInfo, LiveRoomParams liveRoomParams, int i, IGetExplainPromotion iGetExplainPromotion, IBottomRightCardBtmInfo iBottomRightCardBtmInfo);

    IECLiveSchemaBuilder getECLiveSchemaBuilder();

    int getListCardImageHeight();

    int getListCardTitleStyle();

    int getListContentMargin();

    LiveRoomParams getLiveRoomParams(String str);

    <T> T getLiveSettingValue(String str, T t2);

    JSONObject getLiveShoppingData(int i);

    View getPromotionListCartEntryIconView();

    float[] getPromotionListCartLocalCartEntryLoc();

    String getPromotionListEntranceInfo();

    RoomInfo getRoomInfo();

    boolean hideListExplainingAnimForLowDevice();

    boolean isCartShow();

    boolean isEnterLiveRoom();

    void pauseReplayVideo();

    void registerLiveCommerceMessageListener(String str, InterfaceC624400OUh interfaceC624400OUh);

    void registerTickListener(TickListener tickListener);

    void removeExplainChangeListener(IExplainChangeListener iExplainChangeListener, String str);

    void resumeReplayVideo();

    boolean shouldUseClearScreenAbilityFromCard();

    void showCurrentInteractionUIOrExitRoom(String str);

    void showInteractionAndEnterRoom(String str);

    void showInteractionMask(String str);

    void showSystemToast(Context context, String str);

    void showToast(Context context, String str);

    void startShowFloatInNextLifecycle(Activity activity, String str);

    void startTickManager();

    void toFullScreen(Activity activity, String str, Window window);

    void toHalfScreen(Activity activity, String str, Window window);

    boolean tryPreloadGeckoChannels(List<String> list);

    void unRegisterTickListener(TickListener tickListener);

    void unregisterLiveCommerceMessageListener(String str, InterfaceC624400OUh interfaceC624400OUh);

    void updateProductDetailStatus(boolean z, int i);

    /* loaded from: classes53.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void addExplainChangeListener$default(ILiveCommerceService iLiveCommerceService, IExplainChangeListener iExplainChangeListener, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    str = null;
                }
                iLiveCommerceService.addExplainChangeListener(iExplainChangeListener, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addExplainChangeListener");
        }

        public static /* synthetic */ void removeExplainChangeListener$default(ILiveCommerceService iLiveCommerceService, IExplainChangeListener iExplainChangeListener, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    str = null;
                }
                iLiveCommerceService.removeExplainChangeListener(iExplainChangeListener, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeExplainChangeListener");
        }
    }
}
