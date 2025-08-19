package com.bytedance.android.livehostapi.business.castscreen.interfaces;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastDanmakuSetting;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveScreenMode;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastOptionResolutionStrategyInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface ILiveCastSourceUIDepend {
    void LIZ(String str);

    void accessibilityAddContent(View view, String str, boolean z);

    void appendLogExtra(JSONObject jSONObject);

    boolean canLandscapeExpandControlView();

    void changeLiveFlow();

    boolean customChangeEpisode();

    boolean customChangeResolution();

    boolean enableHalfControlViewGesture();

    boolean enableLandscapeControlViewGesture();

    String getAlbumId();

    Integer getControlViewParentHeight();

    Integer getControlViewParentWidth();

    LiveCastDanmakuSetting getDanmakuSetting();

    int getHalfControlStyle();

    ILiveCastLoadingView getHostLoadingView(Context context);

    LiveCastLiveScreenMode getLiveScreenMode();

    ILiveCastMatchRoomLandScapeAnimCallback getMatchRoomLandScapeAnimCallback();

    int getMaxRoomResolution();

    int getOnlySupportXsgConfig();

    Map<Integer, Object> getOptions();

    void getPlayInfo(ILiveCastGetPlayInfoCallback iLiveCastGetPlayInfoCallback);

    LiveCastOptionResolutionStrategyInfo getResolutionStrategyInfo();

    int getSceneId();

    Long getSearchTimeoutPeriodWifiXsg();

    Integer getSearchViewTargetHeight();

    String getUISettings();

    String getVideoId();

    boolean isMatchRoom();

    Boolean isPad();

    boolean isPaidRoom();

    boolean isReplayRoom();

    Boolean isXsgDeviceShowNotBDLink();

    boolean needControlClickEventPassThrough();

    void onChangeResolution(LiveCastResolutionInfo liveCastResolutionInfo);

    void onControlPageClose(Context context, boolean z, int i);

    void onDeviceSelected(boolean z, ILiveCastSourceUIDevice iLiveCastSourceUIDevice, ILiveCastSourceUIDevice iLiveCastSourceUIDevice2);

    void onExitCasting();

    boolean onKeyEvent(KeyEvent keyEvent);

    void onOpenWebPageClick(String str, boolean z, int i);

    void onPlayStatus(int i);

    boolean openWebPage(Context context, String str);

    String playerResolution();

    boolean searchNeedStartControl();

    void showCastControlView();

    boolean showHalfControlBackIcon();

    boolean showHalfPlayController();

    boolean showLandscapePlayController();

    boolean showLandscapeSearchMaskBg();

    boolean supportChangeResolution();

    boolean supportEpisode();

    boolean supportFoldMode();

    boolean useRouteOutCertIdToIntent(Context context, Intent intent);

    /* renamed from: com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend$-CC, reason: invalid class name */
    /* loaded from: classes34.dex */
    public final /* synthetic */ class CC {
        public static void $default$accessibilityAddContent(ILiveCastSourceUIDepend iLiveCastSourceUIDepend, View view, String str, boolean z) {
        }

        public static boolean $default$canLandscapeExpandControlView(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return false;
        }

        public static void $default$changeLiveFlow(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        }

        public static boolean $default$customChangeEpisode(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return false;
        }

        public static boolean $default$customChangeResolution(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return false;
        }

        public static boolean $default$enableHalfControlViewGesture(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return true;
        }

        public static boolean $default$enableLandscapeControlViewGesture(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return true;
        }

        public static Integer $default$getControlViewParentHeight(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return null;
        }

        public static Integer $default$getControlViewParentWidth(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return null;
        }

        public static LiveCastDanmakuSetting $default$getDanmakuSetting(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return null;
        }

        public static int $default$getHalfControlStyle(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return 0;
        }

        public static ILiveCastLoadingView $default$getHostLoadingView(ILiveCastSourceUIDepend iLiveCastSourceUIDepend, Context context) {
            return null;
        }

        public static int $default$getMaxRoomResolution(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return 0;
        }

        public static Long $default$getSearchTimeoutPeriodWifiXsg(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return null;
        }

        public static boolean $default$isPaidRoom(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return false;
        }

        public static boolean $default$isReplayRoom(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return false;
        }

        public static Boolean $default$isXsgDeviceShowNotBDLink(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return null;
        }

        public static boolean $default$needControlClickEventPassThrough(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return false;
        }

        public static void $default$onControlPageClose(ILiveCastSourceUIDepend iLiveCastSourceUIDepend, Context context, boolean z, int i) {
        }

        public static boolean $default$onKeyEvent(ILiveCastSourceUIDepend iLiveCastSourceUIDepend, KeyEvent keyEvent) {
            return false;
        }

        public static void $default$onPlayStatus(ILiveCastSourceUIDepend iLiveCastSourceUIDepend, int i) {
        }

        public static boolean $default$openWebPage(ILiveCastSourceUIDepend iLiveCastSourceUIDepend, Context context, String url) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            return false;
        }

        public static boolean $default$searchNeedStartControl(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return false;
        }

        public static void $default$showCastControlView(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        }

        public static boolean $default$showHalfControlBackIcon(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return true;
        }

        public static boolean $default$showHalfPlayController(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return true;
        }

        public static boolean $default$showLandscapePlayController(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return true;
        }

        public static boolean $default$showLandscapeSearchMaskBg(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return false;
        }

        public static boolean $default$supportChangeResolution(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return true;
        }

        public static boolean $default$supportEpisode(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return false;
        }

        public static boolean $default$supportFoldMode(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return false;
        }

        public static boolean $default$useRouteOutCertIdToIntent(ILiveCastSourceUIDepend iLiveCastSourceUIDepend, Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            return false;
        }
    }

    public static final class DefaultImpls {
        public static void changeLiveFlow(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            iLiveCastSourceUIDepend.changeLiveFlow();
        }

        public static void showCastControlView(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            iLiveCastSourceUIDepend.showCastControlView();
        }

        public static boolean canLandscapeExpandControlView(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.canLandscapeExpandControlView();
        }

        public static boolean customChangeEpisode(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.customChangeEpisode();
        }

        public static boolean customChangeResolution(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.customChangeResolution();
        }

        public static boolean enableHalfControlViewGesture(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.enableHalfControlViewGesture();
        }

        public static boolean enableLandscapeControlViewGesture(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.enableLandscapeControlViewGesture();
        }

        public static LiveCastDanmakuSetting getDanmakuSetting(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.getDanmakuSetting();
        }

        public static int getHalfControlStyle(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.getHalfControlStyle();
        }

        public static Long getSearchTimeoutPeriodWifiXsg(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.getSearchTimeoutPeriodWifiXsg();
        }

        public static boolean isReplayRoom(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.isReplayRoom();
        }

        public static Boolean isXsgDeviceShowNotBDLink(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.isXsgDeviceShowNotBDLink();
        }

        public static boolean needControlClickEventPassThrough(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.needControlClickEventPassThrough();
        }

        public static boolean searchNeedStartControl(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.searchNeedStartControl();
        }

        public static boolean showHalfControlBackIcon(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.showHalfControlBackIcon();
        }

        public static boolean showHalfPlayController(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.showHalfPlayController();
        }

        public static boolean showLandscapePlayController(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.showLandscapePlayController();
        }

        public static boolean showLandscapeSearchMaskBg(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.showLandscapeSearchMaskBg();
        }

        public static boolean supportChangeResolution(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.supportChangeResolution();
        }

        public static boolean supportEpisode(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.supportEpisode();
        }

        public static boolean supportFoldMode(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
            return iLiveCastSourceUIDepend.supportFoldMode();
        }

        public static void onPlayStatus(ILiveCastSourceUIDepend iLiveCastSourceUIDepend, int i) {
            iLiveCastSourceUIDepend.onPlayStatus(i);
        }

        public static boolean onKeyEvent(ILiveCastSourceUIDepend iLiveCastSourceUIDepend, KeyEvent keyEvent) {
            return iLiveCastSourceUIDepend.onKeyEvent(keyEvent);
        }

        public static void onControlPageClose(ILiveCastSourceUIDepend iLiveCastSourceUIDepend, Context context, boolean z, int i) {
            iLiveCastSourceUIDepend.onControlPageClose(context, z, i);
        }
    }
}
