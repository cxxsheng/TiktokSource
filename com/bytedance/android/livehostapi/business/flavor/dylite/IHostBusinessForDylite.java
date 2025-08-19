package com.bytedance.android.livehostapi.business.flavor.dylite;

import X.C0B75;
import X.C15B2;
import X.C15B3;
import X.C15BF;
import X.C15BK;
import X.C15BP;
import X.C15BQ;
import X.C15BR;
import X.C20521815Bt;
import X.InterfaceC1259680imB;
import X.InterfaceC1780406rP;
import X.InterfaceC701040RVb;
import X.InterfaceC808780VhJ;
import X.InterfaceC950970akG;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsClient;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsListener;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes38.dex */
public interface IHostBusinessForDylite extends IService, C15BR {
    void addStickersWithModel(AppCompatActivity appCompatActivity, Sticker sticker, FrameLayout frameLayout, boolean z, boolean z2);

    void checkImportVideo(Context context, C20521815Bt c20521815Bt, C15B2 c15b2);

    boolean checkLynxPlugin();

    int concatVideo(String[] strArr, String str);

    ILiveWsClient connectWebsocket(Context context, String str, ILiveWsListener iLiveWsListener);

    Observable<List<Sticker>> getCategoryStickerList(String str);

    Dialog getHotSpotDialog(Activity activity, boolean z, String str, String str2, InterfaceC1780406rP interfaceC1780406rP);

    String getLivePoiId();

    String getLivePoiName();

    Observable<List<String>> getStickerCategoryList();

    void hideStickerView();

    void initLiveModuleIfNeeded(AppCompatActivity appCompatActivity, String str);

    boolean isEnablePersonalRecommend();

    boolean isShowStickerView();

    void loadTemplate(String str, InterfaceC1259680imB interfaceC1259680imB);

    void onDislikeRoom(long j);

    void onIMLiveRoomStatusChange(long j, int i);

    void openHostFansList(User user);

    void openLiveCommonVerifyActivity(Context context, Intent intent);

    void openTaobaoApp(Context context, String str, C15BK c15bk);

    void publishVideo(Context context, C20521815Bt c20521815Bt, C15B3 c15b3);

    void releaseStickerView();

    void requestForShoppingAccess(Context context, String str);

    void resetPoiMemoryPoiDetailData();

    void setOnStickerGameStateChangeListener(C15BQ c15bq);

    void setStickerMobHelper(C15BP c15bp);

    DialogFragment showHashTagDialog(Activity activity, String str, C0B75 c0b75);

    void showManagePoiDialog(Context context, boolean z, long j, DialogInterface.OnDismissListener onDismissListener);

    void showPoiInfoDialogForAudience(Context context, String str, String str2, String str3);

    DialogFragment showRewardDetainmentDialog(Activity activity, String str, HashMap<String, String> map, Runnable runnable);

    void showStickerView(AppCompatActivity appCompatActivity, FragmentManager fragmentManager, String str, FrameLayout frameLayout, InterfaceC701040RVb interfaceC701040RVb);

    void showVcdContentGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ);

    void showVcdRelationshipGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ);

    DialogFragment showVsTopicDialog(Activity activity, String str, int i, boolean z, int i2, C0B75 c0b75);

    void startLightPublishActivity(Context context, Intent intent, C15BF c15bf);

    void startLivePublishActivity(Context context, Intent intent, InterfaceC950970akG interfaceC950970akG);

    boolean videoIsPublishable();
}
