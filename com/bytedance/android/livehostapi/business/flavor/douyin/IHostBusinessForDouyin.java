package com.bytedance.android.livehostapi.business.flavor.douyin;

import X.C0B75;
import X.C14NK;
import X.C15B2;
import X.C15B3;
import X.C15B6;
import X.C15BF;
import X.C15BK;
import X.C15BP;
import X.C15BQ;
import X.C15BR;
import X.C15BV;
import X.C15C1;
import X.C20521815Bt;
import X.C20538015Hz;
import X.C954330apg;
import X.InterfaceC1259680imB;
import X.InterfaceC1318170kIW;
import X.InterfaceC1448270ngM;
import X.InterfaceC1579120r5P;
import X.InterfaceC1780406rP;
import X.InterfaceC20454714u6;
import X.InterfaceC631680OjL;
import X.InterfaceC701040RVb;
import X.InterfaceC808780VhJ;
import X.InterfaceC950970akG;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsClient;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsListener;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes38.dex */
public interface IHostBusinessForDouyin extends IService, C15BR {
    boolean addPrivacyAgreeListener(C14NK c14nk);

    void addStickersWithModel(AppCompatActivity appCompatActivity, Sticker sticker, FrameLayout frameLayout, boolean z, boolean z2);

    void changeAntiAddictionStatus(Boolean bool, Boolean bool2);

    void checkImportVideo(Context context, C20521815Bt c20521815Bt, C15B2 c15b2);

    boolean checkLynxPlugin();

    Boolean checkStartInAvCallFloatWindow();

    Boolean checkWatchInAvCallFloatWindow();

    void commitPreloadLiveLayoutsWithoutActivity(int i, String str, int i2, Context context, int i3);

    int concatVideo(String[] strArr, String str);

    ILiveWsClient connectWebsocket(Context context, String str, ILiveWsListener iLiveWsListener);

    ILiveWsClient connectWebsocket(Context context, String str, ILiveWsListener iLiveWsListener, Long l);

    byte[] decompressWithZstd(byte[] bArr, byte[] bArr2);

    void fetchLivePkFansGroupList();

    void finishAllActivities();

    Observable<List<Sticker>> getCategoryStickerList(String str);

    InterfaceC1579120r5P getHostIMService();

    Dialog getHotSpotDialog(Activity activity, boolean z, String str, String str2, InterfaceC1780406rP interfaceC1780406rP);

    String getLivePoiId();

    String getLivePoiName();

    InterfaceC631680OjL getMsManager();

    String getNeedPersonalRecommend();

    DialogFragment getPoiSearchModalDialog(Context context, C954330apg c954330apg, InterfaceC1448270ngM interfaceC1448270ngM);

    List<BaseEmoji> getRecommendEmojiList();

    C15C1 getReminderStyle(C20538015Hz c20538015Hz);

    Observable<List<String>> getStickerCategoryList();

    void hideStickerView();

    void initLiveModuleIfNeeded(AppCompatActivity appCompatActivity, String str);

    boolean isDouyinPreInstall();

    boolean isEnablePersonalRecommend();

    boolean isLivePushOpen();

    boolean isShowStickerView();

    boolean isUserAgreePrivacyPolicy();

    void loadTemplate(String str, InterfaceC1259680imB interfaceC1259680imB);

    void markRemindEventShown(C20538015Hz c20538015Hz, C15C1 c15c1);

    void onDislikeRoom(long j);

    void onIMLiveRoomStatusChange(long j, int i);

    void onUpdateHostIMProxy(InterfaceC20454714u6 interfaceC20454714u6);

    void openHostFansList(User user);

    void openLiveCommonVerifyActivity(Context context, Intent intent);

    void openTaobaoApp(Context context, String str, C15BK c15bk);

    void publishVideo(Context context, C20521815Bt c20521815Bt, C15B3 c15b3);

    void registerAntiAddictionObserver(LifecycleOwner lifecycleOwner, InterfaceC1318170kIW interfaceC1318170kIW);

    void releaseStickerView();

    void removePrivacyAgreeListener(C14NK c14nk);

    void removeStickerFilter(C15B6 c15b6);

    void reportAntiAddictionStayTime(Long l, String str, int i);

    void requestForShoppingAccess(Context context, String str);

    void resetPoiMemoryPoiDetailData();

    void setOnStickerGameStateChangeListener(C15BQ c15bq);

    void setPixelLoopDataAndUpdateUI(List<Pair<String, Boolean>> list, int i);

    void setPixelLoopLiveStickerPresenterProcessor(C15BV c15bv);

    void setStickerFilter(C15B6 c15b6);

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

    View tryGetPreLoadLiveLayouts(int i, String str, Activity activity, ViewGroup viewGroup, Boolean bool);

    void updateLivePushOpen();

    boolean videoIsPublishable();
}
