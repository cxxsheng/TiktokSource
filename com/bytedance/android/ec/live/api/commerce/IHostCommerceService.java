package com.bytedance.android.ec.live.api.commerce;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.live.api.commerce.buynow.IECBuyNowService;
import com.bytedance.android.ec.live.api.commerce.drawer.ILiveDrawerCommonFragment;
import com.bytedance.android.ec.live.api.commerce.drawer.Router;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayService;
import com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams;
import com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment;
import com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLogAbility;
import com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowWidgetAbility;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface IHostCommerceService {
    void LIZ(String str);

    void callInjection();

    void chooseCategory(String str, String str2);

    boolean enableFullLiveCommerce();

    IECBuyNowService getBuyNowService();

    IECLiveReplayService getECLiveReplayService();

    IExplainPlaybackFragment getExplainPlaybackFragment(Bundle bundle);

    AbsLiveBizWindowLayoutAbility getLiveBizWindowLayoutAbility();

    AbsLiveBizWindowLogAbility getLiveBizWindowLogAbility();

    AbsLiveBizWindowWidgetAbility getLiveBizWindowWidgetAbility();

    JSONObject getLiveShoppingData(int i);

    void handleWebcastInRoomSchema(Map<String, Object> map);

    void hookECOMLiveParams(String str, Bundle bundle);

    boolean initPlayFragmentEnv(Object obj);

    void injectMessage();

    boolean isProductDetailPageExpanded();

    void notifyPromotionNum(int i);

    boolean onBackPressed();

    void roomEnter(String str, String str2, String str3, Map<String, String> map);

    ILiveDrawerCommonFragment routeToFragment(Router router);

    void sendMessage(JSONObject jSONObject, Function1<JSONObject, Unit> function1);

    void setAddress(String str, int i, String str2);

    void setEnterRoomInfo(Context context, String str, Bundle bundle);

    boolean showEnterRoomTicketExpandDialog(boolean z);

    boolean showExitRoomTicketExpandDialog(boolean z, Runnable runnable);

    DialogFragment showLiveFlashFragment(Context context, Bundle bundle);

    Fragment showLivePromotionListFragment(Context context, IOpenPromotionListParams iOpenPromotionListParams);

    void showSendCouponDialog(Context context, String str, Map<String, String> map, ISendCoupon iSendCoupon);

    void switchFlashConfig(boolean z);

    void tryShowLiveFlashFragment(Context context, Bundle bundle, Function1<DialogFragment, Unit> function1);

    void tryShowSaasCouponDialog(Context context, Bundle bundle, Function1<JSONObject, Unit> function1);

    void updatePromotionList();

    int videoReplayABValue();
}
