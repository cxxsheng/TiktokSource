package com.bytedance.android.livehostapi.business;

import X.C0B75;
import X.C15B2;
import X.C15B3;
import X.C15BF;
import X.C15BI;
import X.C15BJ;
import X.C15BP;
import X.C15BS;
import X.C15BU;
import X.C15BW;
import X.C20521815Bt;
import X.InterfaceC1259680imB;
import X.InterfaceC1585920rGN;
import X.InterfaceC701040RVb;
import X.InterfaceC950970akG;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livehostapi.business.depend.floatwindow.FloatWindowContext;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsClient;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsListener;
import com.bytedance.android.livesdkapi.model.SettingsExtraInfo;

/* loaded from: classes38.dex */
public interface IHostBusinessForSaas {

    /* renamed from: com.bytedance.android.livehostapi.business.IHostBusinessForSaas$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$addOnDesktopWidgetRemoveListener(IHostBusinessForSaas iHostBusinessForSaas, C15BI c15bi) {
        }

        public static void $default$addStickersWithModel(IHostBusinessForSaas iHostBusinessForSaas, AppCompatActivity appCompatActivity, Sticker sticker, FrameLayout frameLayout, boolean z, boolean z2) {
        }

        public static void $default$checkImportVideo(IHostBusinessForSaas iHostBusinessForSaas, Context context, C20521815Bt c20521815Bt, C15B2 c15b2) {
        }

        public static boolean $default$checkLynxPlugin(IHostBusinessForSaas iHostBusinessForSaas) {
            return false;
        }

        public static int $default$concatVideo(IHostBusinessForSaas iHostBusinessForSaas, String[] strArr, String str) {
            return 0;
        }

        public static ILiveWsClient $default$connectWebsocket(IHostBusinessForSaas iHostBusinessForSaas, Context context, String str, ILiveWsListener iLiveWsListener) {
            return null;
        }

        public static boolean $default$ecFloatWindowDefaultEnable(IHostBusinessForSaas iHostBusinessForSaas) {
            return false;
        }

        public static Object $default$getHostSettings(IHostBusinessForSaas iHostBusinessForSaas, String str, Object obj, SettingsExtraInfo settingsExtraInfo) {
            return null;
        }

        public static String $default$getLivePoiId(IHostBusinessForSaas iHostBusinessForSaas) {
            return null;
        }

        public static String $default$getLivePoiName(IHostBusinessForSaas iHostBusinessForSaas) {
            return null;
        }

        public static void $default$hideStickerView(IHostBusinessForSaas iHostBusinessForSaas) {
        }

        public static void $default$initAwemeOpenSdkFollowStatusListener(IHostBusinessForSaas iHostBusinessForSaas) {
        }

        public static boolean $default$isDesktopWidgetInstalled(IHostBusinessForSaas iHostBusinessForSaas) {
            return false;
        }

        public static boolean $default$isShowStickerView(IHostBusinessForSaas iHostBusinessForSaas) {
            return false;
        }

        public static boolean $default$isSupportAnchorLiveAnnouncement(IHostBusinessForSaas iHostBusinessForSaas) {
            return false;
        }

        public static boolean $default$isSupportAudienceLiveAnnouncement(IHostBusinessForSaas iHostBusinessForSaas) {
            return false;
        }

        public static boolean $default$isSupportRequestPin(IHostBusinessForSaas iHostBusinessForSaas) {
            return false;
        }

        public static void $default$loadTemplate(IHostBusinessForSaas iHostBusinessForSaas, String str, InterfaceC1259680imB interfaceC1259680imB) {
        }

        public static void $default$notifyFollowStatusChange(IHostBusinessForSaas iHostBusinessForSaas, String str, String str2, int i) {
        }

        public static void $default$onNewRoomRealtimeSignal(IHostBusinessForSaas iHostBusinessForSaas, InterfaceC1585920rGN interfaceC1585920rGN) {
        }

        public static void $default$openLiveCommonVerifyActivity(IHostBusinessForSaas iHostBusinessForSaas, Context context, Intent intent) {
        }

        public static void $default$openVideoDetailPage(IHostBusinessForSaas iHostBusinessForSaas, String str, String str2) {
        }

        public static void $default$publishVideo(IHostBusinessForSaas iHostBusinessForSaas, Context context, C20521815Bt c20521815Bt, C15B3 c15b3) {
        }

        public static void $default$releaseStickerView(IHostBusinessForSaas iHostBusinessForSaas) {
        }

        public static void $default$removeOnDesktopWidgetRemoveListener(IHostBusinessForSaas iHostBusinessForSaas, C15BI c15bi) {
        }

        public static void $default$requestForShoppingAccess(IHostBusinessForSaas iHostBusinessForSaas, Context context, String str) {
        }

        public static void $default$resetPoiMemoryPoiDetailData(IHostBusinessForSaas iHostBusinessForSaas) {
        }

        public static void $default$resumePreviewPlay(IHostBusinessForSaas iHostBusinessForSaas, long j) {
        }

        public static void $default$setStickerMobHelper(IHostBusinessForSaas iHostBusinessForSaas, C15BP c15bp) {
        }

        public static void $default$showDesktopWidgetGuideDialog(IHostBusinessForSaas iHostBusinessForSaas, C15BJ c15bj) {
        }

        public static Dialog $default$showDialog(IHostBusinessForSaas iHostBusinessForSaas, Context context, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, C15BS c15bs, CharSequence charSequence4, C15BS c15bs2, C15BU c15bu) {
            return null;
        }

        public static void $default$showManagePoiDialog(IHostBusinessForSaas iHostBusinessForSaas, Context context, boolean z, long j, DialogInterface.OnDismissListener onDismissListener) {
        }

        public static void $default$showPoiInfoDialogForAudience(IHostBusinessForSaas iHostBusinessForSaas, Context context, String str, String str2, String str3) {
        }

        public static void $default$showStickerView(IHostBusinessForSaas iHostBusinessForSaas, AppCompatActivity appCompatActivity, FragmentManager fragmentManager, String str, FrameLayout frameLayout, InterfaceC701040RVb interfaceC701040RVb) {
        }

        public static void $default$showToutiaoFloatWindow(IHostBusinessForSaas iHostBusinessForSaas, FloatWindowContext floatWindowContext, C15BW c15bw) {
        }

        public static DialogFragment $default$showVsTopicDialog(IHostBusinessForSaas iHostBusinessForSaas, Activity activity, String str, int i, boolean z, int i2, C0B75 c0b75) {
            return null;
        }

        public static void $default$startLightPublishActivity(IHostBusinessForSaas iHostBusinessForSaas, Context context, Intent intent, C15BF c15bf) {
        }

        public static void $default$startLivePublishActivity(IHostBusinessForSaas iHostBusinessForSaas, Context context, Intent intent, InterfaceC950970akG interfaceC950970akG) {
        }

        public static void $default$triggerAoSdkPluginInitialization(IHostBusinessForSaas iHostBusinessForSaas) {
        }

        public static boolean $default$tryOpenAdByOpenUrl(IHostBusinessForSaas iHostBusinessForSaas, Context context, long j, String str, String str2) {
            return false;
        }

        public static boolean $default$videoIsPublishable(IHostBusinessForSaas iHostBusinessForSaas) {
            return false;
        }
    }

    void addOnDesktopWidgetRemoveListener(C15BI c15bi);

    void addStickersWithModel(AppCompatActivity appCompatActivity, Sticker sticker, FrameLayout frameLayout, boolean z, boolean z2);

    void checkImportVideo(Context context, C20521815Bt c20521815Bt, C15B2 c15b2);

    boolean checkLynxPlugin();

    int concatVideo(String[] strArr, String str);

    ILiveWsClient connectWebsocket(Context context, String str, ILiveWsListener iLiveWsListener);

    boolean ecFloatWindowDefaultEnable();

    Object getHostSettings(String str, Object obj, SettingsExtraInfo settingsExtraInfo);

    String getLivePoiId();

    String getLivePoiName();

    void hideStickerView();

    void initAwemeOpenSdkFollowStatusListener();

    boolean isDesktopWidgetInstalled();

    boolean isShowStickerView();

    boolean isSupportAnchorLiveAnnouncement();

    boolean isSupportAudienceLiveAnnouncement();

    boolean isSupportRequestPin();

    void loadTemplate(String str, InterfaceC1259680imB interfaceC1259680imB);

    void notifyFollowStatusChange(String str, String str2, int i);

    void onNewRoomRealtimeSignal(InterfaceC1585920rGN interfaceC1585920rGN);

    void openLiveCommonVerifyActivity(Context context, Intent intent);

    void openVideoDetailPage(String str, String str2);

    void publishVideo(Context context, C20521815Bt c20521815Bt, C15B3 c15b3);

    void releaseStickerView();

    void removeOnDesktopWidgetRemoveListener(C15BI c15bi);

    void requestForShoppingAccess(Context context, String str);

    void resetPoiMemoryPoiDetailData();

    void resumePreviewPlay(long j);

    void setStickerMobHelper(C15BP c15bp);

    void showDesktopWidgetGuideDialog(C15BJ c15bj);

    Dialog showDialog(Context context, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, C15BS c15bs, CharSequence charSequence4, C15BS c15bs2, C15BU c15bu);

    void showManagePoiDialog(Context context, boolean z, long j, DialogInterface.OnDismissListener onDismissListener);

    void showPoiInfoDialogForAudience(Context context, String str, String str2, String str3);

    void showStickerView(AppCompatActivity appCompatActivity, FragmentManager fragmentManager, String str, FrameLayout frameLayout, InterfaceC701040RVb interfaceC701040RVb);

    void showToutiaoFloatWindow(FloatWindowContext floatWindowContext, C15BW c15bw);

    DialogFragment showVsTopicDialog(Activity activity, String str, int i, boolean z, int i2, C0B75 c0b75);

    void startLightPublishActivity(Context context, Intent intent, C15BF c15bf);

    void startLivePublishActivity(Context context, Intent intent, InterfaceC950970akG interfaceC950970akG);

    void triggerAoSdkPluginInitialization();

    boolean tryOpenAdByOpenUrl(Context context, long j, String str, String str2);

    boolean videoIsPublishable();
}
