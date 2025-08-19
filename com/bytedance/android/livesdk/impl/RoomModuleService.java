package com.bytedance.android.livesdk.impl;

import X.AbstractC272200Aet;
import X.AbstractC904960ZVj;
import X.AbstractC919760Zvv;
import X.C04SL;
import X.C04YF;
import X.C0BJA;
import X.C0PMJ;
import X.C183P;
import X.C183Q;
import X.C287760B9n;
import X.C916350ZqQ;
import X.C919460ZvR;
import X.C919500ZvV;
import X.C919520ZvX;
import X.C919600Zvf;
import X.C919790Zvy;
import X.C921260ZyL;
import X.C921350ZyU;
import X.C921370ZyW;
import X.C921520Zyl;
import X.C921550Zyo;
import X.C923240a1X;
import X.C928260a9d;
import X.C947000adr;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveWidgetMonitorSwitch;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.room.IRoomManager;
import com.bytedance.android.live.room.IRoomUtils;
import com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService;
import com.bytedance.android.live.room.apm.IBlackScreenMonitor;
import com.bytedance.android.live.room.apm.ILiveMkMetricHelper;
import com.bytedance.android.live.room.apm.ILiveMkStallManager;
import com.bytedance.android.live.room.apm.ILiveRoomAPMMonitor;
import com.bytedance.android.live.room.apm.ILiveRoomAPMTraceMonitor;
import com.bytedance.android.live.room.apm.ILiveRoomFpsMonitor;
import com.bytedance.android.live.room.apm.ILiveRoomMonitorHelper;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.live.room.apm.IRoomExitExtensionMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_ARCHITECTURE_OPTIMIZE_ENDBALED;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_CARD_WIDGET_ENTER_BACKEND_OPT;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.ViewPagerDelegate;
import com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.detail.ILivePingController;
import com.bytedance.android.livesdk.chatroom.detail.RoomPreloadFetcher;
import com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment;
import com.bytedance.android.livesdk.chatroom.end.LiveAudienceEndFragment;
import com.bytedance.android.livesdk.chatroom.end.relax.LiveAudienceEndRtsFragment;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo;
import com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi;
import com.bytedance.android.livesdk.chatroom.room.apm.BlackScreenMonitor;
import com.bytedance.android.livesdk.chatroom.room.apm.LiveMkStallManager;
import com.bytedance.android.livesdk.chatroom.room.apm.LiveMkStallManagerForAnchor;
import com.bytedance.android.livesdk.chatroom.room.apm.LiveRoomFpsMonitor;
import com.bytedance.android.livesdk.chatroom.room.apm.RoomEnterExtensionMonitor;
import com.bytedance.android.livesdk.chatroom.room.apm.RoomExitExtensionMonitor;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.chatroom.room.backend.LiveRoomBackendUtils;
import com.bytedance.android.livesdk.chatroom.room.business.interact.IRoomEnterDegradeHelper;
import com.bytedance.android.livesdk.chatroom.room.business.interact.RoomEnterDegradeHelper;
import com.bytedance.android.livesdk.chatroom.room.business.permission.IRoomForceLoginHelper;
import com.bytedance.android.livesdk.chatroom.room.business.permission.RoomForceLoginHelper;
import com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager;
import com.bytedance.android.livesdk.chatroom.room.core.task.EnterRoomTaskV1;
import com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager;
import com.bytedance.android.livesdk.chatroom.room.engine.RoomEngine;
import com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager;
import com.bytedance.android.livesdk.chatroom.room.log.IRoomALogHelper;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelInfoData;
import com.bytedance.android.livesdk.config.LIVE_BYTE_CAST_XSG_DANMAKU;
import com.bytedance.android.livesdk.config.LIVE_PS_USE_BACKEND_TOP_MESSAGE;
import com.bytedance.android.livesdk.config.LIVE_ROOM_PARAMS_TRANSFER;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.utils.PSTopMessagePayload;
import com.bytedance.android.livesdk.linkvideo.ILinkVideoManager;
import com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog;
import com.bytedance.android.livesdk.linkvideo.IUILinkVideoManager;
import com.bytedance.android.livesdk.linkvideo.ui.LinkVideoDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.android.livesdk.paramtransfer.IRoomParamsConsumeManager;
import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallManager;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomEngineHookService;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.InjectedService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.MetricTrackerData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.room.dsl.BackendDsls;
import com.bytedance.android.livesdkapi.enterparam.CommonEnterParamsData;
import com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseNew;
import com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseV2;
import com.bytedance.android.livesdkapi.model.LiveRoomAPMConfig;
import com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer;
import com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumeObserver;
import com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer;
import com.bytedance.android.livesdkapi.paramtransfer.model.RoomBundleParams;
import com.bytedance.android.livesdkapi.paramtransfer.utils.RoomParamTransferUtils;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class RoomModuleService implements IRoomModuleService {
    public final List<IBackendHandler> backendHandlers;

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IAppBehaviorLogManager getAppBehaviorLogManager() {
        return C916350ZqQ.LIZ;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public List<IBackendHandler> getBackendHandlers() {
        return this.backendHandlers;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILinkVideoManager getLinkVideoManager() {
        return new ILinkVideoManager() { // from class: X.0ZyS
            public static long LIZIZ;
            public static ILinkVideoManager.LinkVideoListener LIZJ;

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoManager
            public final void removeLinkVideoListener() {
                LIZJ = null;
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoManager
            public final long getLinkedVideoId() {
                return LIZIZ;
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoManager
            public final boolean clearLinkedVideoId() {
                linkVideo(0L);
                return true;
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoManager
            public final boolean isVideoLinked() {
                if (LIZIZ > 0) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoManager
            public final void addLinkVideoListener(ILinkVideoManager.LinkVideoListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                LIZJ = listener;
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoManager
            public final void linkVideo(long j) {
                LIZIZ = j;
                ILinkVideoManager.LinkVideoListener linkVideoListener = LIZJ;
                if (linkVideoListener != null) {
                    linkVideoListener.onLinkVideo(j);
                }
            }
        };
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILinkVideoTeaLog getLinkVideoTea() {
        return new ILinkVideoTeaLog() { // from class: X.0AtL
            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void clickAgainLinkVideoBtn(String str) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("anchor_id", str);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_reselect", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void clickCancelLinkVideoBtn(String str) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("anchor_id", str);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_cancel", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void clickIntroductionIcon(String str) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("anchor_id", str);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_introduction_button_click", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void showIntroduceButtonClick(String str) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("anchor_id", str);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_introduction_button_click", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void showIntroduceButtonShow(String str) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("anchor_id", str);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_introduction_button_show", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void showIntroductionIcon(String str) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("anchor_id", str);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_introduction_button_show", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void showIntroduceBack(String str, String str2) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", str);
                linkedHashMap.put("anchor_id", str2);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_introduction_return", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void showIntroduceShow(String str, String str2) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", str);
                linkedHashMap.put("anchor_id", str2);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_introduction_show", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void showIntroduceShowBottom(String str, String str2) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", str);
                linkedHashMap.put("anchor_id", str2);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_introduction_show_bottom", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void showLinkVideoBtn(String str, String str2) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", str);
                linkedHashMap.put("anchor_id", str2);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_confirm_live_related_video_button_show", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void showLinkVideoBubbleShow(String str, String str2) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", str);
                linkedHashMap.put("anchor_id", str2);
                middlewareLiveLoggerInst.sendLog("livesdk_live_take_relation_video_bubble_show", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void showLinkVideoEmpty(boolean z, String str) {
                String str2;
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (z) {
                    str2 = "live_related_video_reselect";
                } else {
                    str2 = "livesdk_takepage_second_page";
                }
                linkedHashMap.put("enter_from", str2);
                linkedHashMap.put("anchor_id", str);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_show_empty", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void clickLinkVideoBtn(String str, String str2, String str3) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", str);
                linkedHashMap.put("anchor_id", str2);
                linkedHashMap.put("video_id", str3);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_confirm_live_related_video_button_click", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void linkVideoClick(boolean z, String str, String str2) {
                String str3;
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (z) {
                    str3 = "live_related_video_reselect";
                } else {
                    str3 = "livesdk_takepage_second_page";
                }
                linkedHashMap.put("enter_from", str3);
                linkedHashMap.put("anchor_id", str);
                linkedHashMap.put("video_id", str2);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_click", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void playLinkVideo(String str, String str2, String str3) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", str);
                linkedHashMap.put("anchor_id", str2);
                linkedHashMap.put("video_id", str3);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_play", linkedHashMap, null);
            }

            @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog
            public final void showLinkVideo(boolean z, String str, String str2) {
                String str3;
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (z) {
                    str3 = "live_related_video_reselect";
                } else {
                    str3 = "livesdk_takepage_second_page";
                }
                linkedHashMap.put("enter_from", str3);
                linkedHashMap.put("anchor_id", str);
                linkedHashMap.put("video_id", str2);
                middlewareLiveLoggerInst.sendLog("livesdk_takepag_live_related_video_show", linkedHashMap, null);
            }
        };
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILiveMkMetricHelper getLiveMkMetricHelper() {
        return new ILiveMkMetricHelper() { // from class: X.0ntH
            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final String getType(Bundle bundle) {
                String string;
                if (bundle == null || (string = bundle.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "")) == null) {
                    return "";
                }
                return string;
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final String getDuration(Bundle bundle) {
                if (bundle != null) {
                    long j = bundle.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", 0L);
                    if (j != 0) {
                        return String.valueOf(System.currentTimeMillis() - j);
                    }
                    return "";
                }
                return "";
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onContinueShowStart(long j, Bundle bundle) {
                IPerformanceManager iPerformanceManager;
                if (bundle != null && LiveWidgetMonitorSwitch.LIZIZ() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.onContinueShowStart(j, getDuration(bundle));
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onDirectShowStart(long j, Bundle bundle) {
                IPerformanceManager iPerformanceManager;
                if (bundle != null && LiveWidgetMonitorSwitch.LIZIZ() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.onDirectShowStart(j, getDuration(bundle));
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onOtherWidgetLoadStart(long j, Bundle bundle) {
                IPerformanceManager iPerformanceManager;
                if (bundle != null && LiveWidgetMonitorSwitch.LIZIZ() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.onOtherWidgetLoadStart(j, getDuration(bundle));
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onP1WidgetLoadStart(long j, Bundle bundle) {
                IPerformanceManager iPerformanceManager;
                if (bundle != null && LiveWidgetMonitorSwitch.LIZIZ() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.onP1WidgetLoadStart(j, getDuration(bundle));
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onP1WidgetLoaded(long j, Bundle bundle) {
                IPerformanceManager iPerformanceManager;
                if (bundle != null && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.onP1WidgetLoaded(j, getDuration(bundle));
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onP2WidgetLoadStart(long j, Bundle bundle) {
                IPerformanceManager iPerformanceManager;
                if (bundle != null && LiveWidgetMonitorSwitch.LIZIZ() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.onP2WidgetLoadStart(j, getDuration(bundle));
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onP2WidgetLoaded(long j, Bundle bundle) {
                IPerformanceManager iPerformanceManager;
                if (bundle != null && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.onP2WidgetLoaded(j, getDuration(bundle));
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onPartShowStart(long j, Bundle bundle) {
                IPerformanceManager iPerformanceManager;
                if (bundle != null && LiveWidgetMonitorSwitch.LIZIZ() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.onPartShowStart(j, getDuration(bundle));
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onWidgetLoaded(long j, Bundle bundle) {
                IPerformanceManager iPerformanceManager;
                if (bundle != null && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.onWidgetLoaded(j, getDuration(bundle));
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void sendLog(long j, String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    iPerformanceManager.sendLog(j, from);
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onP0WidgetLoadStart(long j, Bundle bundle) {
                if (bundle != null && LiveWidgetMonitorSwitch.LIZIZ()) {
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null) {
                        iPerformanceManager.onP0WidgetLoadStart(j, getDuration(bundle));
                    }
                    if (!C06UT.LIZIZ()) {
                        boolean z = C06UP.LIZ;
                        C06UP.LIZJ(j, getDuration(bundle));
                    }
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onP0WidgetLoaded(long j, Bundle bundle) throws NumberFormatException {
                IPerformanceManager iPerformanceManager;
                if (bundle == null) {
                    return;
                }
                if (!C06UT.LIZIZ()) {
                    boolean z = C06UP.LIZ;
                    C06UP.LIZLLL(j, getDuration(bundle));
                }
                if (AnchorPerformanceConfig.open() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.onP0WidgetLoaded(j, getDuration(bundle));
                }
                IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager2 != null) {
                    iPerformanceManager2.stopMkStallMonitor(j, getDuration(bundle), getType(bundle), true, null);
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void stopAnchorTrace(long j, String from, Bundle bundle) {
                IPerformanceManager iPerformanceManager;
                Intrinsics.checkNotNullParameter(from, "from");
                if (bundle != null && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                    iPerformanceManager.stopMkStallMonitorAnchor(j, getDuration(bundle), getType(bundle), from);
                }
            }

            @Override // com.bytedance.android.live.room.apm.ILiveMkMetricHelper
            public final void onToolbarButtonVisible(String str, long j, Bundle bundle) {
                IPerformanceManager iPerformanceManager;
                if (bundle == null || (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) == null) {
                    return;
                }
                String duration = getDuration(bundle);
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1506073805) {
                        if (iHashCode != 2187568) {
                            if (iHashCode == 180214491 && str.equals("COMMERCE")) {
                                iPerformanceManager.onCommerceLoaded(j, duration);
                                return;
                            }
                            return;
                        }
                        if (!str.equals("GIFT")) {
                            return;
                        }
                        iPerformanceManager.onGiftLoaded(j, duration);
                        return;
                    }
                    if (!str.equals("FAST_GIFT") || ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getFastGift() == null) {
                        return;
                    }
                    iPerformanceManager.onFastGiftLoaded(j, duration);
                }
            }
        };
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public C923240a1X getLiveRoomBackendMonitor() {
        return C923240a1X.LIZ;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILiveRoomBackendUtils getLiveRoomBackendUtils() {
        return LiveRoomBackendUtils.LIZ;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILiveRoomFpsMonitor getLiveRoomFpsMonitor() {
        return LiveRoomFpsMonitor.LIZ;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILiveRoomMonitorHelper getLiveRoomMonitorHelper() {
        return C04SL.LIZ;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILiveSplitEnterRoomUtils getLiveSplitEnterRoomUtils() {
        return LiveSplitEnterRoomUtils.LIZ;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IRoomALogHelper getRoomALogHelper() {
        return C919790Zvy.LIZ;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IRoomEngineHookService getRoomEngineHookService() {
        return C919520ZvX.a;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IRoomForceLoginHelper getRoomForceLoginHelper() {
        return RoomForceLoginHelper.LIZ;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IRoomParamsConsumeManager getRoomParamsConsumeManager() {
        return new IRoomParamsConsumeManager() { // from class: X.0AlC
            public static final List<Object> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new C276120AlD() { // from class: X.0AlG
                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getBundleKey() {
                    return "ad_data_params";
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getClickParam(RoomBundleParams roomBundleParams) {
                    String adClick;
                    if (roomBundleParams == null || (adClick = roomBundleParams.getAdClick()) == null) {
                        return "";
                    }
                    return adClick;
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getCommonParam(RoomBundleParams roomBundleParams) {
                    String adCommon;
                    if (roomBundleParams == null || (adCommon = roomBundleParams.getAdCommon()) == null) {
                        return "";
                    }
                    return adCommon;
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getFirstShowParam(RoomBundleParams roomBundleParams) {
                    String adFirstShow;
                    if (roomBundleParams == null || (adFirstShow = roomBundleParams.getAdFirstShow()) == null) {
                        return "";
                    }
                    return adFirstShow;
                }
            }, new C276120AlD() { // from class: X.0AlE
                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getBundleKey() {
                    return "live_community_params";
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getClickParam(RoomBundleParams roomBundleParams) {
                    String communityClick;
                    if (roomBundleParams == null || (communityClick = roomBundleParams.getCommunityClick()) == null) {
                        return "";
                    }
                    return communityClick;
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getCommonParam(RoomBundleParams roomBundleParams) {
                    String communityCommon;
                    if (roomBundleParams == null || (communityCommon = roomBundleParams.getCommunityCommon()) == null) {
                        return "";
                    }
                    return communityCommon;
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getFirstShowParam(RoomBundleParams roomBundleParams) {
                    String communityFirstShow;
                    if (roomBundleParams == null || (communityFirstShow = roomBundleParams.getCommunityFirstShow()) == null) {
                        return "";
                    }
                    return communityFirstShow;
                }

                @Override // X.C276120AlD, com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final void consume(RoomBundleParams roomBundleParams, RoomParamsConsumeStage stage, Bundle bundle, Map<String, String> map) throws JSONException {
                    HashMap<String, String> map2;
                    String str;
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    super.consume(roomBundleParams, stage, bundle, map);
                    if (roomBundleParams != null && (map2 = roomBundleParams.k) != null && (str = map2.get("live_chat_mention_msg")) != null && bundle != null) {
                        bundle.putString("live_chat_mention_msg", str);
                    }
                }
            }, new C276120AlD() { // from class: X.0AlF
                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getBundleKey() {
                    return "ecom_live_params";
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getClickParam(RoomBundleParams roomBundleParams) {
                    String ecomClick;
                    if (roomBundleParams == null || (ecomClick = roomBundleParams.getEcomClick()) == null) {
                        return "";
                    }
                    return ecomClick;
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getCommonParam(RoomBundleParams roomBundleParams) {
                    String ecomCommon;
                    if (roomBundleParams == null || (ecomCommon = roomBundleParams.getEcomCommon()) == null) {
                        return "";
                    }
                    return ecomCommon;
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getFirstShowParam(RoomBundleParams roomBundleParams) {
                    String ecomFirstShow;
                    if (roomBundleParams == null || (ecomFirstShow = roomBundleParams.getEcomFirstShow()) == null) {
                        return "";
                    }
                    return ecomFirstShow;
                }

                @Override // X.C276120AlD, com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final void consume(RoomBundleParams roomBundleParams, RoomParamsConsumeStage stage, Bundle bundle, Map<String, String> map) throws JSONException {
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    super.consume(roomBundleParams, stage, bundle, map);
                }
            }, new BaseRoomParamsConsumer() { // from class: X.0AlA
                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final void consume(RoomBundleParams roomBundleParams, RoomParamsConsumeStage stage, Bundle bundle, Map<String, String> map) {
                    HashMap<String, String> enterRoom;
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    if (roomBundleParams != null && C276080Al9.LIZ[stage.ordinal()] == 1) {
                        HashMap<String, String> enterClick = roomBundleParams.getEnterClick();
                        if (enterClick != null && (!enterClick.isEmpty()) && map != null) {
                            map.putAll(enterClick);
                        }
                        HashMap<String, String> enterCommon = roomBundleParams.getEnterCommon();
                        if (enterCommon != null && (!enterCommon.isEmpty()) && map != null) {
                            map.putAll(enterCommon);
                        }
                        CommonEnterParamsData commonEnterParams = roomBundleParams.getCommonEnterParams();
                        if (commonEnterParams != null && (enterRoom = commonEnterParams.getEnterRoom()) != null && (!enterRoom.isEmpty())) {
                            if (map != null) {
                                map.putAll(enterRoom);
                            }
                            enterRoom.clear();
                        }
                    }
                }
            }, new BaseRoomParamsConsumer() { // from class: X.0Al6
                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getBundleKey() {
                    return "live.intent.extra.ENTER_LIVE_EXTRA";
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final void consume(RoomBundleParams roomBundleParams, RoomParamsConsumeStage stage, Bundle bundle, Map<String, String> map) {
                    Bundle enterLiveExtra;
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    if (roomBundleParams != null && bundle != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) != null) {
                        long j = bundle.getLong("live.intent.extra.ROOM_ID");
                        Bundle bundle2 = enterLiveExtra.getBundle("live.intent.extra.live_common_param");
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        Bundle bundle3 = enterLiveExtra.getBundle("live.intent.extra.live_common_first_room");
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        Bundle bundle4 = enterLiveExtra.getBundle("live.intent.extra.live_common_first_show_room");
                        if (bundle4 == null) {
                            bundle4 = new Bundle();
                        }
                        int i = C276040Al5.LIZ[stage.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4) {
                                        CommonEnterParamsData commonEnterParams = roomBundleParams.getCommonEnterParams();
                                        if (commonEnterParams != null) {
                                            bundle3.putAll(commonEnterParams.LIZIZ());
                                        }
                                        dispatchConsumeObserver(2, bundle3, j);
                                    }
                                } else {
                                    dispatchConsumeObserver(1, bundle2, j);
                                }
                            } else {
                                CommonEnterParamsData commonEnterParams2 = roomBundleParams.getCommonEnterParams();
                                if (commonEnterParams2 != null) {
                                    bundle3.putAll(commonEnterParams2.LIZIZ());
                                }
                                CommonEnterParamsData commonEnterParams3 = roomBundleParams.getCommonEnterParams();
                                if (commonEnterParams3 != null) {
                                    bundle4.putAll(CommonEnterParamsData.LJ(commonEnterParams3.f));
                                }
                                dispatchConsumeObserver(1, bundle2, j);
                                dispatchConsumeObserver(2, bundle3, j);
                                dispatchConsumeObserver(3, bundle4, j);
                            }
                        } else {
                            CommonEnterParamsData commonEnterParams4 = roomBundleParams.getCommonEnterParams();
                            if (commonEnterParams4 != null) {
                                bundle2.putAll(CommonEnterParamsData.LJ(commonEnterParams4.c));
                            }
                        }
                        enterLiveExtra.putBundle("live.intent.extra.live_common_param", bundle2);
                        enterLiveExtra.putBundle("live.intent.extra.live_common_first_room", bundle3);
                        enterLiveExtra.putBundle("live.intent.extra.live_common_first_show_room", bundle4);
                    }
                }
            }, new BaseRoomParamsConsumer() { // from class: X.0AlJ
                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final void consume(RoomBundleParams roomBundleParams, RoomParamsConsumeStage stage, Bundle bundle, Map<String, String> map) {
                    IMiddlewarePageFilter iMiddlewarePageFilter;
                    HashMap<String, String> map2;
                    IMiddlewarePageFilter iMiddlewarePageFilter2;
                    HashMap<String, String> map3;
                    IMiddlewarePageFilter iMiddlewarePageFilter3;
                    IMiddlewarePageFilter iMiddlewarePageFilter4;
                    IMiddlewarePageFilter iMiddlewarePageFilter5;
                    HashMap<String, String> map4;
                    IMiddlewarePageFilter iMiddlewarePageFilter6;
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    if (roomBundleParams == null) {
                        return;
                    }
                    int i = C276030Al4.LIZ[stage.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        RoomParamTransferUtils.INSTANCE.setTrackerDataList(null);
                                        MiddlewareLiveLogger.inst().removeSendLogFilter(C276190AlK.class);
                                        return;
                                    }
                                    return;
                                }
                                CommonEnterParamsData commonEnterParams = roomBundleParams.getCommonEnterParams();
                                if (commonEnterParams != null && (map4 = commonEnterParams.e) != null && (!map4.isEmpty())) {
                                    ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                                    if ((filter instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter6 = (IMiddlewarePageFilter) filter) != null) {
                                        iMiddlewarePageFilter6.putMapIntoFirstRoomMap(map4, false);
                                    }
                                }
                                RoomParamTransferUtils.INSTANCE.updateOuterTracker(bundle, true, false);
                                return;
                            }
                            ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                            if ((filter2 instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter5 = (IMiddlewarePageFilter) filter2) != null) {
                                iMiddlewarePageFilter5.clearFirstRoomMap(true);
                            }
                            RoomParamTransferUtils.INSTANCE.updateOuterTracker(bundle, false, false);
                            return;
                        }
                        HashMap<String, String> eventFirstShow = roomBundleParams.getEventFirstShow();
                        if (eventFirstShow != null && (!eventFirstShow.isEmpty())) {
                            ILiveLogFilter filter3 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                            if ((filter3 instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter4 = (IMiddlewarePageFilter) filter3) != null) {
                                iMiddlewarePageFilter4.putMapIntoFirstRoomMap(eventFirstShow, true);
                            }
                        }
                        CommonEnterParamsData commonEnterParams2 = roomBundleParams.getCommonEnterParams();
                        if (commonEnterParams2 != null && (map3 = commonEnterParams2.b) != null && (!map3.isEmpty())) {
                            ILiveLogFilter filter4 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                            if ((filter4 instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter3 = (IMiddlewarePageFilter) filter4) != null) {
                                iMiddlewarePageFilter3.putMapIntoCommonParams(map3);
                            }
                        }
                        CommonEnterParamsData commonEnterParams3 = roomBundleParams.getCommonEnterParams();
                        if (commonEnterParams3 == null || (map2 = commonEnterParams3.e) == null || !(!map2.isEmpty())) {
                            return;
                        }
                        ILiveLogFilter filter5 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                        if (!(filter5 instanceof IMiddlewarePageFilter) || (iMiddlewarePageFilter2 = (IMiddlewarePageFilter) filter5) == null) {
                            return;
                        }
                        iMiddlewarePageFilter2.putMapIntoFirstRoomMap(map2, false);
                        return;
                    }
                    ILiveLogFilter filter6 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                    if ((filter6 instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter = (IMiddlewarePageFilter) filter6) != null) {
                        iMiddlewarePageFilter.clearFirstRoomMap(true);
                    }
                    MiddlewareLiveLogger.inst().addSendLogFilter(C276190AlK.class, new InterfaceC2359281HGx() { // from class: X.0AlK
                        @Override // X.InterfaceC2359281HGx
                        public final void A1() {
                        }

                        @Override // X.InterfaceC2359281HGx
                        public final void LJJJLIIL() {
                        }

                        @Override // X.InterfaceC2359281HGx
                        public final void f9(String eventName, Map<String, String> params) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            Intrinsics.checkNotNullParameter(params, "params");
                            LinkedList<MetricTrackerData> trackerDataList = RoomParamTransferUtils.INSTANCE.getTrackerDataList();
                            if (trackerDataList != null) {
                                ArrayList arrayList = new ArrayList();
                                Iterator<MetricTrackerData> it = trackerDataList.iterator();
                                while (it.hasNext()) {
                                    MetricTrackerData next = it.next();
                                    MetricTrackerData metricTrackerData = next;
                                    if (Intrinsics.areEqual(metricTrackerData.getEventName(), eventName) || metricTrackerData.isCommonMetric()) {
                                        arrayList.add(next);
                                    }
                                }
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    Map<String, String> finalUseTracker = ((MetricTrackerData) it2.next()).getFinalUseTracker();
                                    if (finalUseTracker != null) {
                                        params.putAll(finalUseTracker);
                                    }
                                }
                            }
                        }
                    });
                    RoomParamTransferUtils.INSTANCE.updateOuterTracker(bundle, true, true);
                }
            }, new C276120AlD() { // from class: X.0AlB
                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getBundleKey() {
                    return "locallife_live_params";
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getClickParam(RoomBundleParams roomBundleParams) {
                    String lifeClick;
                    if (roomBundleParams == null || (lifeClick = roomBundleParams.getLifeClick()) == null) {
                        return "";
                    }
                    return lifeClick;
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getCommonParam(RoomBundleParams roomBundleParams) {
                    String lifeCommon;
                    if (roomBundleParams == null || (lifeCommon = roomBundleParams.getLifeCommon()) == null) {
                        return "";
                    }
                    return lifeCommon;
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getFirstShowParam(RoomBundleParams roomBundleParams) {
                    String lifeFirstShow;
                    if (roomBundleParams == null || (lifeFirstShow = roomBundleParams.getLifeFirstShow()) == null) {
                        return "";
                    }
                    return lifeFirstShow;
                }

                @Override // X.C276120AlD, com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final void consume(RoomBundleParams roomBundleParams, RoomParamsConsumeStage stage, Bundle bundle, Map<String, String> map) {
                    Bundle enterLiveExtra;
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    if (roomBundleParams != null && bundle != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) != null) {
                        Bundle bundle2 = enterLiveExtra.getBundle("live.intent.extra.live_life_param");
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        String lifeCommon = roomBundleParams.getLifeCommon();
                        String lifeClick = roomBundleParams.getLifeClick();
                        String lifeFirstShow = roomBundleParams.getLifeFirstShow();
                        int i = C276060Al7.LIZ[stage.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4) {
                                        bundle2.remove("life_click_param");
                                        bundle2.remove("life_first_show_param");
                                    }
                                } else {
                                    bundle2.putString("life_click_param", lifeClick);
                                }
                            } else {
                                bundle2.putString("life_common_param", lifeCommon);
                            }
                        } else {
                            bundle2.putString("life_common_param", lifeCommon);
                            bundle2.putString("life_click_param", lifeClick);
                            bundle2.putString("life_first_show_param", lifeFirstShow);
                        }
                        enterLiveExtra.putBundle("live.intent.extra.live_life_param", bundle2);
                    }
                }
            }, new C276120AlD() { // from class: X.0AlH
                public final Gson LIZIZ = new Gson();

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getBundleKey() {
                    return "live_gamecp_params";
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getClickParam(RoomBundleParams roomBundleParams) {
                    String str;
                    if (roomBundleParams == null || (str = roomBundleParams.f6988t) == null) {
                        return "";
                    }
                    return str;
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getCommonParam(RoomBundleParams roomBundleParams) {
                    String str;
                    if (roomBundleParams == null || (str = roomBundleParams.s) == null) {
                        return "";
                    }
                    return str;
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final String getFirstShowParam(RoomBundleParams roomBundleParams) {
                    String str;
                    if (roomBundleParams == null || (str = roomBundleParams.u) == null) {
                        return "";
                    }
                    return str;
                }

                @Override // X.C276120AlD, com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
                public final void consume(RoomBundleParams roomBundleParams, RoomParamsConsumeStage stage, Bundle bundle, Map<String, String> map) throws JSONException {
                    String json;
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    super.consume(roomBundleParams, stage, bundle, map);
                    Object objCreateFailure = null;
                    if (roomBundleParams != null) {
                        try {
                            String str = roomBundleParams.u;
                            if (str != null && str.length() > 0) {
                                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("game_promote_enter_room");
                                if (jSONObjectOptJSONObject == null) {
                                    return;
                                }
                                if (bundle != null) {
                                    Bundle bundle2 = new Bundle();
                                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        try {
                                            json = this.LIZIZ.toJson(jSONObjectOptJSONObject.opt(next));
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.li.par16.GameCPLiveParamsConsumer", "tj", "java/lang/Exception", ProfileManager.VERSION);
                                            json = GsonProtectorUtils.toJson(this.LIZIZ, (JsonElement) JsonNull.INSTANCE);
                                        }
                                        bundle2.putString(next, json);
                                    }
                                    bundle.putBundle("game_promote_enter_room", bundle2);
                                    objCreateFailure = Unit.INSTANCE;
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.par16.GameCPLiveParamsConsumer", "con15", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                }
            });

            @Override // com.bytedance.android.livesdk.paramtransfer.IRoomParamsConsumeManager
            public final List<Object> getRoomParamsConsumers() {
                return LIZIZ;
            }

            @Override // com.bytedance.android.livesdk.paramtransfer.IRoomParamsConsumeManager
            public final void clearExtraConsumeObservers() {
                List<IRoomParamsConsumeObserver> roomParamsConsumeObservers;
                BaseRoomParamsConsumer baseRoomParamsConsumerLIZ = LIZ();
                if (baseRoomParamsConsumerLIZ != null && (roomParamsConsumeObservers = baseRoomParamsConsumerLIZ.getRoomParamsConsumeObservers()) != null) {
                    roomParamsConsumeObservers.clear();
                }
            }

            public static BaseRoomParamsConsumer LIZ() {
                String bundleKey;
                BaseRoomParamsConsumer baseRoomParamsConsumer;
                List<Object> list = LIZIZ;
                if (list != null) {
                    for (Object obj : list) {
                        if ((obj instanceof BaseRoomParamsConsumer) && (baseRoomParamsConsumer = (BaseRoomParamsConsumer) obj) != null) {
                            bundleKey = baseRoomParamsConsumer.getBundleKey();
                        } else {
                            bundleKey = null;
                        }
                        if (Intrinsics.areEqual(bundleKey, "live.intent.extra.ENTER_LIVE_EXTRA")) {
                            return (BaseRoomParamsConsumer) obj;
                        }
                    }
                }
                return null;
            }

            @Override // com.bytedance.android.livesdk.paramtransfer.IRoomParamsConsumeManager
            public final void addRoomParamsConsumer(Object obj) {
                List<Object> list;
                if ((obj instanceof IRoomParamsConsumer) && (list = LIZIZ) != null) {
                    list.add(obj);
                }
            }

            @Override // com.bytedance.android.livesdk.paramtransfer.IRoomParamsConsumeManager
            public final void addExtraConsumeObservers(Object obj) {
                BaseRoomParamsConsumer baseRoomParamsConsumerLIZ;
                List<IRoomParamsConsumeObserver> roomParamsConsumeObservers;
                if ((obj instanceof IRoomParamsConsumeObserver) && (baseRoomParamsConsumerLIZ = LIZ()) != null && (roomParamsConsumeObservers = baseRoomParamsConsumerLIZ.getRoomParamsConsumeObservers()) != null) {
                    roomParamsConsumeObservers.add(obj);
                }
            }

            @Override // com.bytedance.android.livesdk.paramtransfer.IRoomParamsConsumeManager
            public final void removeExtraConsumeObservers(Object obj) {
                BaseRoomParamsConsumer baseRoomParamsConsumerLIZ;
                List<IRoomParamsConsumeObserver> roomParamsConsumeObservers;
                if ((obj instanceof IRoomParamsConsumeObserver) && (baseRoomParamsConsumerLIZ = LIZ()) != null && (roomParamsConsumeObservers = baseRoomParamsConsumerLIZ.getRoomParamsConsumeObservers()) != null) {
                    roomParamsConsumeObservers.remove(obj);
                }
            }

            @Override // com.bytedance.android.livesdk.paramtransfer.IRoomParamsConsumeManager
            public final void notifyConsumeParams(Bundle bundle, RoomParamsConsumeStage stage, Map<String, String> map) {
                RoomBundleParams roomBundleParamsData;
                IRoomParamsConsumer iRoomParamsConsumer;
                Intrinsics.checkNotNullParameter(stage, "stage");
                if (!LIVE_ROOM_PARAMS_TRANSFER.INSTANCE.getValue().booleanValue() || bundle == null || (roomBundleParamsData = RoomParamTransferUtils.getRoomBundleParamsData(bundle)) == null) {
                    return;
                }
                for (Object obj : LIZIZ) {
                    if ((obj instanceof IRoomParamsConsumer) && (iRoomParamsConsumer = (IRoomParamsConsumer) obj) != null) {
                        iRoomParamsConsumer.consume(roomBundleParamsData, stage, bundle, map);
                    }
                }
            }
        };
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IRoomUtils getRoomUtils() {
        return C0PMJ.LIZ;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IUILinkVideoManager getUILinkVideoManager() {
        return C287760B9n.LIZ;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IPreEnterRoomManager getPreEnterRoomManager() {
        Lazy<PreEnterRoomManager> lazy = PreEnterRoomManager.LJII;
        return C919500ZvV.LIZ();
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IRoomManager getRoomManager() {
        C921520Zyl c921520Zyl = C921520Zyl.a;
        Intrinsics.checkNotNullExpressionValue(c921520Zyl, "getInstance(...)");
        return c921520Zyl;
    }

    private final void injectFunctions() {
        InjectedService.INSTANCE.setLiveRoomEnterLogSetting(AFLambdaS320S0000000_22.get$arr$(497));
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILiveAudienceEndFragment newLiveAudienceEndFragment() {
        C947000adr c947000adr = new C947000adr();
        c947000adr.LIZ = System.currentTimeMillis();
        if (new SettingKey<Boolean>() { // from class: X.0816
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return new LiveAudienceEndRtsFragment(c947000adr);
        }
        return new LiveAudienceEndFragment(c947000adr);
    }

    public RoomModuleService() {
        ServiceManager.registerService(IRoomModuleService.class, this);
        injectFunctions();
        this.backendHandlers = CollectionsKt__CollectionsKt.mutableListOf(new IBackendHandler() { // from class: X.0aBy
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "shortTouchWrapperData";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "backend_short_touch_request";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean returnOriginalResponse() {
                return IBackendHandler.CC.$default$returnOriginalResponse(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return C0AKG.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
                if (value == null || !value.getShortTouch()) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final org.json.JSONObject LIZ(android.os.Bundle r9) throws org.json.JSONException {
                /*
                    r8 = this;
                    java.lang.String r7 = ""
                    r3 = 0
                    if (r9 == 0) goto Ld
                    java.lang.String r0 = "live.intent.extra.ENTER_ROOM_DRAW"
                    java.lang.String r5 = r9.getString(r0, r7)
                    if (r5 != 0) goto L11
                Ld:
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
                L11:
                    if (r9 == 0) goto L1c
                    java.lang.String r0 = "extra_short_touch_params"
                    java.lang.String r0 = r9.getString(r0, r7)
                    if (r0 == 0) goto L1c
                    r7 = r0
                L1c:
                    java.lang.String r2 = "extra_room_business_extra"
                    r6 = 1
                    if (r9 == 0) goto L69
                    java.lang.String r0 = r9.getString(r2)
                    if (r0 == 0) goto L69
                    int r0 = r0.length()
                    if (r0 <= 0) goto L67
                    r0 = 1
                L2e:
                    if (r0 != r6) goto L69
                    r0 = 1
                L31:
                    if (r0 == 0) goto L54
                    com.bytedance.ies.sdk.widgets.DataCenter r1 = new com.bytedance.ies.sdk.widgets.DataCenter
                    r1.<init>()
                    if (r9 == 0) goto L65
                    java.lang.String r0 = r9.getString(r2)
                L3e:
                    com.bytedance.android.livesdk.utils.RoomParamsUtils.setBusinessExtra(r1, r0)
                    java.lang.String r1 = com.bytedance.android.livesdk.utils.RoomParamsUtils.getLiveActivityParams(r1)
                    if (r1 == 0) goto L51
                    int r0 = r1.length()
                    if (r0 <= 0) goto L63
                    r0 = 1
                L4e:
                    if (r0 != r6) goto L51
                    r3 = 1
                L51:
                    if (r3 == 0) goto L54
                    r7 = r1
                L54:
                    com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r0 = com.bytedance.android.live.core.setting.LiveInfraSettingKeys.LIVE_ADD_ADDRESS_INFO_IN_SHORT_TOUCH_REQUEST_ENABLE
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L81
                    goto L6b
                L63:
                    r0 = 0
                    goto L4e
                L65:
                    r0 = 0
                    goto L3e
                L67:
                    r0 = 0
                    goto L2e
                L69:
                    r0 = 0
                    goto L31
                L6b:
                    java.lang.String r7 = LJ(r9, r7)     // Catch: java.lang.Exception -> L70
                    goto L81
                L70:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.li.ch.r.bac5.sho76"
                    java.lang.String r2 = "cbizpar"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.String r0 = "backend short touch obtain address error"
                    com.bytedance.android.live.core.monitor.SafetyGuard.ensureNotReachHere(r4, r0)
                L81:
                    org.json.JSONObject r2 = new org.json.JSONObject
                    r2.<init>()
                    java.lang.String r0 = "enter_schema_params"
                    com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r2, r0, r7)
                    java.lang.String r0 = "biz_data_type"
                    com.bytedance.android.live.core.monitor.BaseMonitor.LJIIL(r2, r0, r6)
                    java.lang.String r0 = "draw"
                    boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                    java.lang.String r0 = "action_source"
                    com.bytedance.android.live.core.monitor.BaseMonitor.LJIIL(r2, r0, r1)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C929710aBy.LIZ(android.os.Bundle):org.json.JSONObject");
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x00be A[SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static java.lang.String LJ(android.os.Bundle r16, java.lang.String r17) throws org.json.JSONException {
                /*
                    r6 = r17
                    java.lang.Class<com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness> r0 = com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.class
                    com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness r2 = (com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness) r2
                    r11 = 0
                    if (r2 == 0) goto Lc8
                    android.app.Application r0 = X.C442650HHg.LIZ()
                    android.content.Context r1 = r0.getApplicationContext()
                    r0 = -1
                    java.lang.String r0 = r2.getCurrentUserAddress(r1, r11, r0)
                L1a:
                    java.lang.String r10 = ""
                    if (r0 == 0) goto Lf7
                    org.json.JSONObject r1 = new org.json.JSONObject
                    r1.<init>(r0)
                    java.lang.String r0 = "address_list"
                    org.json.JSONArray r9 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONArray(r1, r0)
                    r8 = 0
                    if (r9 == 0) goto Le5
                    int r7 = r9.length()
                    r5 = r11
                L31:
                    if (r8 >= r7) goto Lcb
                    if (r9 == 0) goto Lc4
                    org.json.JSONObject r2 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r9, r8)
                    if (r2 == 0) goto Lc5
                    java.lang.String r0 = "biz_code"
                    java.lang.String r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r2, r0)
                L41:
                    java.lang.String r0 = "xiaodian.supermarket_pop"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Lbe
                    org.json.JSONObject r5 = new org.json.JSONObject
                    r5.<init>()
                    java.lang.String r12 = "address"
                    if (r2 == 0) goto Lc2
                    org.json.JSONObject r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r2, r12)
                L56:
                    r5.put(r12, r0)
                    r1 = r16
                    if (r1 == 0) goto Lbe
                    java.lang.String r0 = "live_recommend_info"
                    java.lang.String r0 = r1.getString(r0)
                    if (r0 == 0) goto Lbe
                    org.json.JSONObject r1 = new org.json.JSONObject
                    r1.<init>(r0)
                    java.lang.String r0 = "hourly_arrived_live_info"
                    java.lang.String r1 = r1.optString(r0, r11)
                    if (r1 == 0) goto Lbe
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r10)
                    if (r0 != 0) goto Lbe
                    org.json.JSONObject r15 = new org.json.JSONObject
                    r15.<init>(r1)
                    java.lang.String r14 = "receive_address_id"
                    java.lang.String r4 = r15.optString(r14)
                    java.lang.String r3 = "address_type"
                    int r2 = r15.optInt(r3)
                    java.lang.String r13 = "store_id"
                    java.lang.String r1 = r15.optString(r13)
                    boolean r0 = r15.has(r13)
                    if (r0 == 0) goto L9e
                    boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r1)
                    if (r0 == 0) goto L9e
                    r5.put(r13, r1)
                L9e:
                    boolean r0 = r15.has(r14)
                    if (r0 == 0) goto Lbe
                    boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r4)
                    if (r0 == 0) goto Lbe
                    org.json.JSONObject r1 = r5.optJSONObject(r12)
                    if (r1 == 0) goto Lb5
                    java.lang.String r0 = "id"
                    r1.put(r0, r4)
                Lb5:
                    org.json.JSONObject r0 = r5.optJSONObject(r12)
                    if (r0 == 0) goto Lbe
                    r0.put(r3, r2)
                Lbe:
                    int r8 = r8 + 1
                    goto L31
                Lc2:
                    r0 = r11
                    goto L56
                Lc4:
                    r2 = r11
                Lc5:
                    r1 = r11
                    goto L41
                Lc8:
                    r0 = r11
                    goto L1a
                Lcb:
                    if (r5 == 0) goto Le5
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r10)
                    java.lang.String r1 = "hourly_arrived_address_info"
                    if (r0 != 0) goto Le6
                    org.json.JSONObject r0 = new org.json.JSONObject
                    r0.<init>(r6)
                    org.json.JSONObject r0 = r0.put(r1, r5)
                    java.lang.String r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                Le5:
                    return r6
                Le6:
                    org.json.JSONObject r0 = new org.json.JSONObject
                    r0.<init>()
                    org.json.JSONObject r0 = r0.put(r1, r5)
                    java.lang.String r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                    return r6
                Lf7:
                    java.lang.String r1 = "ShoutTouch"
                    java.lang.String r0 = "address is empty"
                    com.bytedance.android.live.core.log.ALogger.e(r1, r0)
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C929710aBy.LJ(android.os.Bundle, java.lang.String):java.lang.String");
            }
        }, new IBackendHandler() { // from class: X.0aC6
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "backend_room_strategy_request";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LIZJ() {
                return false;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "backend_room_strategy_request";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean returnOriginalResponse() {
                return IBackendHandler.CC.$default$returnOriginalResponse(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return C1619730s8u.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                return LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue().getRoomStrategy();
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                return jSONObject;
            }
        }, new IBackendHandler() { // from class: X.0aBz
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "bannerInRoomCollection";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "backend_get_in_room_banner_request";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean returnOriginalResponse() {
                return IBackendHandler.CC.$default$returnOriginalResponse(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return BannerInRoomCollection.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
                if (value == null || !value.getBanner()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIIL(jSONObject, "user_type", 1);
                BaseMonitor.LJIIL(jSONObject, "biz_data_type", 2);
                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                if (bundle == null) {
                    return jSONObject;
                }
                DataCenter dataCenter = new DataCenter();
                if (((IMiddlewareLiveService) ServiceManager.LJIIJ(IMiddlewareLiveService.class)).getLiveOntologyRecord().LJIIJ(bundle.getLong("live.intent.extra.ROOM_ID"), bundle)) {
                    DouPlusUtil.LJIIJJI(bundle, dataCenter);
                    DouPlusUtil.LJIIL(bundle, dataCenter);
                }
                BaseMonitor.LJIIL(jSONObject, "live_ad_type", DouPlusUtil.LJIIIIZZ(dataCenter));
                return jSONObject;
            }
        }, new IBackendHandler() { // from class: X.0aC8
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "backend_dsls";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean returnOriginalResponse() {
                return IBackendHandler.CC.$default$returnOriginalResponse(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return BackendDsls.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) {
                return new JSONObject();
            }
        }, new IBackendHandler() { // from class: X.0aC3
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "screencastData";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "backend_screencast_setting_request";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean returnOriginalResponse() {
                return IBackendHandler.CC.$default$returnOriginalResponse(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return String.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                BackendSwitchConfig value;
                SettingKey<BackendSwitchConfig> settingKey = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH;
                if (settingKey == null || (value = settingKey.getValue()) == null || !value.getScreencast()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                Boolean value = LIVE_BYTE_CAST_XSG_DANMAKU.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                BaseMonitor.LJIILLIIL(jSONObject, "support_barrage", value.booleanValue());
                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                BaseMonitor.LJIIL(jSONObject, "biz_data_type", 1);
                return jSONObject;
            }
        }, new IBackendHandler() { // from class: X.0aCC
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "GamePromoteBackendHandlerV2";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "webcast_gamecp_introduce_card";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean returnOriginalResponse() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return GameIntroduceCardResponseV2.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                if (LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_CARD_WIDGET_ENTER_BACKEND_OPT.INSTANCE.getValue().booleanValue() && LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_ARCHITECTURE_OPTIMIZE_ENDBALED.INSTANCE.getValue().booleanValue()) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILLIIL(jSONObject, "open", enable());
                BaseMonitor.LJIIL(jSONObject, "biz_data_type", 1);
                return jSONObject;
            }
        }, new IBackendHandler() { // from class: X.0aC0
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "MorePanelBackendData";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "backend_more_panel_request";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean returnOriginalResponse() {
                return IBackendHandler.CC.$default$returnOriginalResponse(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return MorePanelInfoData.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
                if (value == null || !value.getMorePanel()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                String string;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("permission", false);
                jSONObject2.put("union_live", jSONObject3);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("permission", false);
                jSONObject2.put("linkmic_game", jSONObject4);
                if (bundle != null && (string = bundle.getString("live_distribution_scene")) != null && (!StringsKt__StringsKt.isBlank(string))) {
                    jSONObject2.put("live_distribution_scene", string);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                BaseMonitor.LJIILJJIL(jSONObject, "common_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                BaseMonitor.LJIIL(jSONObject, "biz_data_type", 1);
                BaseMonitor.LJIIL(jSONObject, "occasion", 1);
                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                return jSONObject;
            }
        }, new IBackendHandler() { // from class: X.0aC1
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "commonCardBackendData";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "backend_cardinfo_request";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean returnOriginalResponse() {
                return IBackendHandler.CC.$default$returnOriginalResponse(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return ((IMiddlewareMsgWindowService) ServiceManager.LJIIJ(IMiddlewareMsgWindowService.class)).getBackendModelClass();
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
                if (value == null || !value.getCommonCard()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                String string;
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                BaseMonitor.LJIIL(jSONObject, "biz_data_type", 1);
                BaseMonitor.LJIIL(jSONObject, "action_source", 1);
                JSONObject jSONObject2 = new JSONObject();
                if (bundle != null && (string = bundle.getString("live.intent.extra.REQUEST_ID")) != null) {
                    jSONObject2.put("request_id", string);
                }
                BaseMonitor.LJIILJJIL(jSONObject, "enter_schema_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                return jSONObject;
            }
        }, new IBackendHandler() { // from class: X.0aC9
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "interactionInfoBackendData";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "webcast_room_interaction_info";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean returnOriginalResponse() {
                return IBackendHandler.CC.$default$returnOriginalResponse(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return ((IInteractivityInjectService) ServiceManager.LJIIJ(IInteractivityInjectService.class)).getBackendModelClass();
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
                if (value == null || !value.getInteractionInfo()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                BaseMonitor.LJIIL(jSONObject, "biz_data_type", 1);
                BaseMonitor.LJIILJJIL(jSONObject, Scene.SCENE_SERVICE, "enter");
                BaseMonitor.LJIILJJIL(jSONObject, "emoji_group", C929830aCA.LIZ(C1423605ax.LIZIZ().getCurrentUser()));
                return jSONObject;
            }
        }, new IBackendHandler() { // from class: X.0aCB
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "GameIntroCardWrapperDataV2";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "webcast_gamecp_user_enter_introduce";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean returnOriginalResponse() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return GameIntroduceCardResponseNew.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                if (LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_CARD_WIDGET_ENTER_BACKEND_OPT.INSTANCE.getValue().booleanValue() && Intrinsics.areEqual(LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_ARCHITECTURE_OPTIMIZE_ENDBALED.INSTANCE.getValue(), Boolean.FALSE)) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                BaseMonitor.LJIILLIIL(jSONObject, "biz_data_type", enable());
                return jSONObject;
            }
        }, new IBackendHandler() { // from class: X.0aC5
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "rankBackendData";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "backend_room_rank";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean isPBWithoutBody() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean returnOriginalResponse() {
                return IBackendHandler.CC.$default$returnOriginalResponse(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return RoomRankMessage.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
                if (value == null || !value.getRank()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                BaseMonitor.LJIIL(jSONObject, "biz_data_type", 2);
                return jSONObject;
            }
        }, new IBackendHandler() { // from class: X.0aC7
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "webcast_linkmic_audience_list_v2";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "webcast_linkmic_audience_list_v2";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean returnOriginalResponse() {
                return IBackendHandler.CC.$default$returnOriginalResponse(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return NewPlayerInfoListData.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                return C0Q4F.LIZ();
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                BaseMonitor.LJIIL(jSONObject, "biz_data_type", 2);
                return jSONObject;
            }
        }, new IBackendHandler() { // from class: X.0aC2
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "backend_top_message";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "backend_top_message";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean returnOriginalResponse() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return PSTopMessagePayload.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                Boolean value = LIVE_PS_USE_BACKEND_TOP_MESSAGE.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.booleanValue();
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                long j;
                if (bundle != null) {
                    j = bundle.getLong("live_backend_roomid");
                } else {
                    j = 0;
                }
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILIIL(jSONObject, "room_id", j);
                BaseMonitor.LJIIL(jSONObject, "biz_data_type", 2);
                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                return jSONObject;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IRoomEnterExtensionMonitor newRoomEnterExtensionMonitor(String str) {
        return new RoomEnterExtensionMonitor(str);
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IRoomEngine newRoomEngine(AbstractC904960ZVj abstractC904960ZVj) {
        if (abstractC904960ZVj == null) {
            return null;
        }
        return new RoomEngine(abstractC904960ZVj);
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IRoomExitExtensionMonitor newRoomExitExtensionMonitor(String str) {
        if (str == null) {
            str = "";
        }
        return new RoomExitExtensionMonitor(str);
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public Class<? extends AbstractC919760Zvv> getRoomTaskClass(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return C919460ZvR.class;
            }
            return EnterRoomTaskV1.class;
        }
        return C919600Zvf.class;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IBlackScreenMonitor newBlackScreenMonitor(LifecycleOwner lifecycleOwner, long j) {
        return new BlackScreenMonitor(lifecycleOwner, j);
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILiveMkStallManager newLiveMkStallManager(IPerformanceManager livePerformanceManager, LivePlayerStallManager livePlayerStallManager) {
        Intrinsics.checkNotNullParameter(livePerformanceManager, "livePerformanceManager");
        Intrinsics.checkNotNullParameter(livePlayerStallManager, "livePlayerStallManager");
        return new LiveMkStallManager(livePerformanceManager, livePlayerStallManager);
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILiveRoomAPMMonitor newLiveRoomAPMMonitor(Object obj, Object obj2) {
        if ((obj instanceof AbstractC904960ZVj) && (obj2 instanceof LiveRoomAPMConfig)) {
            return new C928260a9d((AbstractC904960ZVj) obj, (LiveRoomAPMConfig) obj2);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IRoomEnterDegradeHelper newRoomEnterDegradeHelper(DataCenter dataCenter, long j) {
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(j, dataCenter);
        if (middlewareRoomContextLIZ == null) {
            return null;
        }
        return new RoomEnterDegradeHelper(middlewareRoomContextLIZ);
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IAutoPageChangeManager createAutoPageChangeManager(LifecycleOwner lifecycleOwner, ViewPagerDelegate viewPagerDelegate, PagerAdapter pagerAdapter) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return new C921260ZyL(lifecycleOwner, viewPagerDelegate, pagerAdapter);
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILiveMkStallManager newAnchorMkStallManager(IPerformanceManager livePerformanceManager, LivePlayerStallManager livePlayerStallManager, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(livePerformanceManager, "livePerformanceManager");
        Intrinsics.checkNotNullParameter(livePlayerStallManager, "livePlayerStallManager");
        LiveMkStallManagerForAnchor liveMkStallManagerForAnchor = new LiveMkStallManagerForAnchor(livePerformanceManager, livePlayerStallManager);
        if (z) {
            str = "single_page";
        } else {
            str = "take_page";
        }
        liveMkStallManagerForAnchor.LJIILJJIL = str;
        return liveMkStallManagerForAnchor;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public void newLiveEndTabGuideManager(Bundle arguments, Fragment fragment, AbstractC272200Aet abstractC272200Aet) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String string = arguments.getString("enter_from_merge");
        if (string == null) {
            string = "";
        }
        if (!Intrinsics.areEqual(string, "homepage_tablive")) {
            C0BJA c0bja = (C0BJA) C183P.LIZIZ(fragment, null).LIZ(C0BJA.class);
            c0bja.c = abstractC272200Aet;
            C183Q.LIZ("LiveEndTabGuideManager", c0bja);
        }
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILiveRoomAPMTraceMonitor newLiveRoomAPMTraceMonitor(LifecycleOwner lifecycleOwner, Object obj, Object obj2, IBlackScreenMonitor iBlackScreenMonitor) {
        if ((obj instanceof LiveZygoteEventHub) && (obj2 instanceof ILivePlayerClient)) {
            return new C921350ZyU(lifecycleOwner, (LiveZygoteEventHub) obj, (ILivePlayerClient) obj2, iBlackScreenMonitor);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public BaseRoomFetcher newRoomFetcher(int i, final BaseRoomFetcher.FetchListener fetchListener, final long j, final String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new RoomPreloadFetcher(fetchListener, j);
                }
                if (fetchListener == null) {
                    fetchListener = new BaseRoomFetcher.FetchListener() { // from class: X.0ZyR
                        @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
                        public final void LIZ(IRoom room) {
                            Intrinsics.checkNotNullParameter(room, "room");
                        }

                        @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
                        public final void onFetchFailed(int i2, String str, String str2) {
                        }
                    };
                }
                return new BaseRoomFetcher(fetchListener, userId) { // from class: X.0ZwU
                    public final String LJ;

                    @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher
                    public final Observable<C941030aUE<Room>> fetchRoom() {
                        return ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).fetchUserRoom(C918490Zts.LJFF(this.LJ), this.LJ, C1423605ax.LIZIZ().getSecUserId(this.LJ));
                    }

                    {
                        this.LJ = userId;
                    }
                };
            }
            if (fetchListener == null) {
                fetchListener = new BaseRoomFetcher.FetchListener() { // from class: X.0ZyQ
                    @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
                    public final void LIZ(IRoom room) {
                        Intrinsics.checkNotNullParameter(room, "room");
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
                    public final void onFetchFailed(int i2, String str, String str2) {
                    }
                };
            }
            return new BaseRoomFetcher(fetchListener, j) { // from class: X.0ZwT
                public final long LJ;
                public boolean LJFF;

                @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher
                public final boolean isRetried() {
                    return this.LJFF;
                }

                @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher
                public final void retry() {
                    this.LJFF = true;
                    start();
                }

                @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher
                public final Observable<C941030aUE<Room>> fetchRoom() {
                    RoomManagementRetrofitApi roomManagementRetrofitApi = (RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class);
                    HashMap<String, String> map = new HashMap<>();
                    map.put("room_id", String.valueOf(this.LJ));
                    map.put("pack_level", String.valueOf(4));
                    if (this.isVSEndType) {
                        map.put("from_type", "2");
                    }
                    String str = this.LIZLLL;
                    if (str != null) {
                        map.put("live_distribution_scene", str);
                    }
                    return roomManagementRetrofitApi.fetchRoom(map);
                }

                {
                    this.LJ = j;
                }
            };
        }
        return new RoomPreloadFetcher(fetchListener, j);
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public DialogFragment showLinkVideoDialog(FragmentManager manager, int i, String str, long j) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        LinkVideoDialog.Companion.getClass();
        LinkVideoDialog linkVideoDialog = new LinkVideoDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("key_state", i);
        if (str == null) {
            str = "";
        }
        bundle.putString("key_extra", str);
        bundle.putLong("key_preview_id", j);
        linkVideoDialog.setArguments(bundle);
        linkVideoDialog.show(manager, "LinkVideoDialog");
        return linkVideoDialog;
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public IEnterRoomController newEnterRoomController(IEnterRoomController.EnterListener listener, long j, String str, Object obj, IRoom iRoom) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!(obj instanceof RoomEnterInfo)) {
            return null;
        }
        return new C921370ZyW(listener, j, str, (RoomEnterInfo) obj, (Room) ModelXCastToKt.toModel(iRoom));
    }

    @Override // com.bytedance.android.livesdk.api.IRoomModuleService
    public ILivePingController newLivePingController(long j, long j2, String str, boolean z, ILivePingController.PingListener pingListener, DataCenter dataCenter, long j3) {
        return new C921550Zyo(j, j2, z, pingListener, dataCenter, j3);
    }
}
