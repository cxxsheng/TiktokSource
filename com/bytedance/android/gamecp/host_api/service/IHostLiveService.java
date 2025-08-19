package com.bytedance.android.gamecp.host_api.service;

import X.C0PKS;
import X.C11NP;
import X.C19609411h3;
import X.C19715511yA;
import X.InterfaceC19775612It;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveImService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveMonitorService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveRoomLandScapeService;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes35.dex */
public interface IHostLiveService extends IBaseHostService {
    boolean LIZIZ();

    Room LIZJ();

    C11NP LJIIIIZZ();

    Room LJJJJZ(long j, String str, String str2);

    void LJJZ(Activity activity, String str, String str2, boolean z, C19609411h3 c19609411h3);

    void LJLJI(InterfaceC19775612It interfaceC19775612It);

    Class LJLJLJ();

    void LJZ(Activity activity, String str, Bundle bundle, C19715511yA c19715511yA, Map map);

    Disposable LLILII(Runnable runnable);

    Object dataCenterOperate(boolean z, String str, Object obj, Object obj2);

    void fullDialogHoverStateChange(int i, int i2, int i3);

    void gamePrivacyMonitorEnsureRelease();

    ILiveCloudGameTraceMonitor getCloudGameTraceMonitor();

    int getCurrentScene();

    String getEventLiveType();

    String getGamePromoteSceneSub();

    ILiveGameTraceMonitor getGameTraceMonitor();

    String getIfClearModeValueWithClick();

    String getIfClearModeValueWithIntroCardShow();

    ILiveImService getImService();

    ILiveFloatViewService getLiveFloatViewService();

    Pair<Bitmap, String> getLiveGeckoImgSrc(String str);

    C0PKS getLiveMiniGamePlayService();

    ILiveMonitorService getLiveMonitorService();

    ILiveMultiLinkService getLiveMultiLinkService();

    ILiveRoomLandScapeService getLiveRoomLandScapeService();

    String getLiveSdkVersion();

    Map<String, Object> getLiveSettingMap();

    <T> T getLiveSettingValue(String str, Type type, T t2, T t3, Boolean bool);

    <T> T getLiveSettingsValue(String str, T t2);

    String getLiveTypeForH5();

    String getPreviewEventLiveType();

    Map<String, Object> getPreviewTrackParams(String str, String str2, String str3);

    long getStartRoomTime();

    long getTimeStamp(String str, String str2);

    boolean hasFullWatchRight();

    boolean hideToolbar(boolean z);

    boolean isAnchor();

    boolean isEqualOnVoice();

    boolean isLivePlayerClientMute();

    boolean isNewLandscape();

    boolean isPreviewMergeInteract();

    void muteLivePlayerClient();

    void onRoomExit(long j);

    void pauseLive();

    void putFunctionTypeToLogMap(Map<String, String> map, int i);

    void setLiveLogData(HashMap<String, String> map);

    void setOrientation(int i);

    void setPromoteInstanceId(String str);

    boolean shouldRegisterAnimationListener(String str, String str2);

    void showAnchorFloatBallGamePromoteNotice(Integer num, String str, String str2, String str3, String str4, long j, String str5);

    void showInteractionAndEnterRoom(String str);

    void showLiveAdLandingPage(Context context, Bundle bundle, FragmentManager fragmentManager);

    void toolbarMoveToFold(boolean z, int i);

    void unMuteLivePlayerClient();

    void updateAnchorFloatBallDownloadData(int i, boolean z, int i2, boolean z2, boolean z3);

    void updatePlayData(String str, int i);

    void updateTeamApplyMsg(String str, boolean z, long j);
}
