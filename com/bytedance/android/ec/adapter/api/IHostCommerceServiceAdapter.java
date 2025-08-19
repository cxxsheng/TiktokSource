package com.bytedance.android.ec.adapter.api;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.adapter.api.buynow.IECBuyNowService;
import com.bytedance.android.ec.adapter.api.drawer.IECLiveDrawerParentAction;
import com.bytedance.android.ec.adapter.api.drawer.ILiveDrawerCommonFragment;
import com.bytedance.android.ec.adapter.api.linkmic.IECLiveLinkmicService;
import com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayService;
import com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLogAbility;
import com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowWidgetAbility;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface IHostCommerceServiceAdapter {
    void callInjection();

    void chooseCategory(String str, String str2);

    boolean enableFullLiveCommerce();

    IECBuyNowService getBuyNowService();

    IECLiveLinkmicService getECLiveLinkmicService();

    IECLiveReplayService getECLiveReplayService();

    AbsLiveBizWindowLayoutAbility getLiveBizWindowLayoutAbility();

    AbsLiveBizWindowLogAbility getLiveBizWindowLogAbility();

    AbsLiveBizWindowWidgetAbility getLiveBizWindowWidgetAbility();

    ILiveDrawerCommonFragment getLiveDrawerCommonFragment(IECLiveDrawerParentAction iECLiveDrawerParentAction);

    JSONObject getLiveShoppingData(int i);

    void handleWebcastInRoomSchema(Map<String, Object> map);

    void hookECOMLiveParams(String str, Bundle bundle);

    boolean initPlayFragmentEnv(IECLivePlayFragmentCreatedEnv iECLivePlayFragmentCreatedEnv);

    boolean isProductDetailPageExpanded();

    void notifyPromotionNum(int i);

    boolean onBackPressed();

    void roomEnter(String str, String str2, String str3, Map<String, String> map);

    void sendMessage(JSONObject jSONObject, Function1<? super JSONObject, Unit> function1);

    void setAddress(String str, int i, String str2);

    void setEnterRoomInfo(Context context, String str, Bundle bundle);

    boolean showEnterRoomTicketExpandDialog(boolean z);

    boolean showExitRoomTicketExpandDialog(boolean z, Runnable runnable);

    DialogFragment showLiveFlashFragment(Context context, Bundle bundle);

    Fragment showLivePromotionListFragment(Context context, JSONObject jSONObject);

    void switchFlashConfig(boolean z);

    void tryShowLiveFlashFragment(Context context, Bundle bundle, Function1<? super DialogFragment, Unit> function1);

    void tryShowSaasCouponDialog(Context context, Bundle bundle, Function1<? super JSONObject, Unit> function1);

    void updatePromotionList();
}
