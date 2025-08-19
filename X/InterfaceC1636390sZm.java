package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0sZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1636390sZm extends InterfaceC1610706Cg {
    void addGiftSendResultListener(InterfaceC1644990sne interfaceC1644990sne);

    void clearBattlePropCardMessageQueue();

    void convertHonorImageModel(IImageModel iImageModel);

    List<String> convertRichContentImageUrls(List<String> list);

    void downloadAssets(String str, long j, InterfaceC21212917t6 interfaceC21212917t6, int i, AssetDownloadPriority assetDownloadPriority);

    IGift findGiftById(long j);

    ILiteGiftProtocol findLiteGiftById(long j);

    /* renamed from: getAssetsManager */
    IAssetsManager mo306getAssetsManager();

    AbstractC281020At7 getCommentGiftGuideView(Context context);

    IGift getFastGift();

    C0QGH getGiftRenderFilterWrapper();

    BehaviorSubject<Long> getGiftSelectObservable();

    boolean getGiftTraySwitch();

    InterfaceC954680aqF getGiftWallPreRequestManager();

    List<IBaseUser> getGroupMemberList();

    int getGroupMemberNum();

    Widget getMatchRoomGiftTrayWidget();

    boolean getNeedShowGiftEffectSwitch();

    boolean hasPKPropCard();

    void notifyLowPriorityDownloadTask(Boolean bool);

    void openGiftDialog(IBaseUser iBaseUser, Bundle bundle);

    void processRevenueApiResponse(String str, JSONObject jSONObject);

    void registerGiftPreviewDebugWidgetInstance(LiveRecyclableWidget liveRecyclableWidget);

    void removeGiftSendResultListener(InterfaceC1644990sne interfaceC1644990sne);

    Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> sendGift(C1645340soD c1645340soD, int i);

    void setAllowSendToGuest(boolean z);

    void setNeedShowGiftEffectSwitch(boolean z);

    void syncAssetsList(String str, int i);

    void syncGiftList(int i);

    void syncGiftPanel();

    void syncMultiAnchorList();

    void triggerGiftAsyncSort(JSONObject jSONObject);

    void updateGiftTrayPosition(C1647850ssG c1647850ssG);
}
