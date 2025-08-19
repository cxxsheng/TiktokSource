package com.bytedance.android.gamecp.business;

import X.C12CP;
import X.C1EWE;
import X.C646030PFm;
import X.C936210aMS;
import X.InterfaceC1125360fHX;
import X.InterfaceC1776940wET;
import X.InterfaceC19542811Rf;
import X.InterfaceC19606011gV;
import X.InterfaceC19641011m9;
import X.InterfaceC19660811pL;
import X.InterfaceC19692611uT;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IDownloadOuterService;
import com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.core.service.IGameCpGameService;
import com.bytedance.android.gamecp.base.core.service.IGameCpInstantPlayService;
import com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService;
import com.bytedance.android.gamecp.base.core.service.IGameCpVideoOuterService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.download.DownloadListManager;
import com.bytedance.android.gamecp.business.download.DownloadOuterService;
import com.bytedance.android.gamecp.business.download.pause.DownloadPauseManager;
import com.bytedance.android.gamecp.business.download.recovery.DisasterRecoveryManager;
import com.bytedance.android.gamecp.business.floatwindow.installguide.InstallGuideFloatWindowManager;
import com.bytedance.android.gamecp.business.instantplay.GameCpInstantPlayService;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.common.network.biz.impl.NetWorkService;
import com.bytedance.android.gamecp.common.track.GPCommonFilterName;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.PageCommonParamManager;
import com.bytedance.android.gamecp.common.track.TrackViewUtils;
import com.bytedance.android.gamecp.common.track.filter.GPViewFilter;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.track.model.GPTrackDataType;
import com.bytedance.android.gamecp.common.track.model.GPViewTrackData;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.common.whiteboxtest.GamecpWhiteBoxTester;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.gamecenter.base.GameCenterLog;
import com.bytedance.keva.Keva;
import com.bytedance.kmp.gamecp.api.GameCpInitializer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCPContext {
    public static final GameCPContext INSTANCE = new GameCPContext();

    public final void initService() {
        Object objCreateFailure;
        Object objCreateFailure2;
        C646030PFm.LIZIZ(IGameCPService.class, new GameCPService());
        C646030PFm.LIZIZ(InterfaceC19542811Rf.class, new InterfaceC19542811Rf() { // from class: X.11Rd
            public final AtomicBoolean a = new AtomicBoolean(false);

            @Override // X.InterfaceC19542811Rf
            public final void LJLIIIL(IHostService hostService) throws JSONException {
                List<C19547911Te> listLIZ;
                Intrinsics.checkNotNullParameter(hostService, "hostService");
                if (hostService.getHostContext().getAppId() == 0 || !this.a.compareAndSet(false, true)) {
                    return;
                }
                GameCPLogger.LIZJ("GamecpInnerService", "initContext");
                JavaCalls.callMethod(JavaCalls.newEmptyInstance(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.gamecp.gamecp_impl.service.ProtoDecoderInjectTask")), "inject", hostService.getHostNetwork());
                boolean zLJJIIJ = hostService.getHostSettingService().LJJIIJ();
                RunnableC19542711Re runnableC19542711Re = RunnableC19542711Re.a;
                if (!zLJJIIJ) {
                    runnableC19542711Re.run();
                } else {
                    hostService.getLiveService().LLILII(runnableC19542711Re);
                }
                C11T2 c11t2 = C11T2.LIZ;
                Context context = hostService.getHostContext().getAppContext();
                Intrinsics.checkNotNullParameter(context, "context");
                AppDownloader.getInstance().setInstallAppHandler(c11t2);
                TTDownloader.inst(context).addDownloadCompletedListener(c11t2);
                if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
                    C19550511Ue.LIZLLL(context).LIZ(new InterfaceC19539211Pv() { // from class: X.11RV
                        @Override // X.InterfaceC19539211Pv
                        public final void LIZ(C11UM downloadModel) {
                            Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                        }

                        @Override // X.InterfaceC19539211Pv
                        public final void LIZJ(DownloadInfo downloadInfo, BaseException baseException) {
                            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                        }

                        @Override // X.InterfaceC19539211Pv
                        public final void onCanceled(DownloadInfo downloadInfo) {
                            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                        }

                        @Override // X.InterfaceC19539211Pv
                        public final void onInstalled(DownloadInfo downloadInfo, String str) {
                        }

                        @Override // X.InterfaceC19539211Pv
                        public final void LIZIZ(DownloadInfo downloadInfo) {
                            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                            String url = downloadInfo.getUrl();
                            String name = downloadInfo.getName();
                            if (name == null) {
                                name = "";
                            }
                            C11T2.LIZLLL(url, name);
                        }
                    });
                }
                DisasterRecoveryManager disasterRecoveryManager = DisasterRecoveryManager.LIZ;
                Context context2 = hostService.getHostContext().getAppContext();
                Intrinsics.checkNotNullParameter(context2, "context");
                Lazy lazy = DisasterRecoveryManager.LJFF;
                if (((C0ISK) lazy.getValue()).LIZIZ() && (listLIZ = ((C0ISK) lazy.getValue()).LIZ()) != null && !listLIZ.isEmpty()) {
                    TTDownloader.inst(context2).addDownloadCompletedListener(disasterRecoveryManager);
                }
                InstallGuideFloatWindowManager.LIZ.LIZLLL();
                DownloadPauseManager.LIZJ();
                AppDownloader.getInstance().setAppInstallMonitorListener(C19547411Sz.LIZ);
                Runnable runnable = new Runnable() { // from class: X.11RD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
                        final Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
                        if (appContext != null && DownloadListManager.LIZ.compareAndSet(false, true)) {
                            C19540711Qk.LIZ.LJ(appContext, "", new C11N9() { // from class: X.11Ru
                                @Override // X.C11N9
                                public final void LIZ(JSONObject jSONObject) {
                                }

                                @Override // X.C11N9
                                public final void LIZIZ(List<C19545211Sd> downloadList) {
                                    Set<String> set;
                                    Set<String> set2;
                                    Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                                    DownloadListManager.LIZIZ.clear();
                                    for (C19545211Sd c19545211Sd : downloadList) {
                                        if (c19545211Sd.LJJZZIII == 6) {
                                            SharedPreferences sharedPreferencesLIZIZ = C826890WPc.LIZIZ();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("live.pref.PREF_INSTALL_UPLOAD_");
                                            sb.append(c19545211Sd.LJIIJ);
                                            if (sharedPreferencesLIZIZ.getInt(StringBuilderCache.release(sb), 0) == 1) {
                                                AtomicBoolean atomicBoolean2 = DownloadListManager.LIZ;
                                                DownloadListManager.LJFF(2, c19545211Sd);
                                                SharedPreferences.Editor editorLIZ = C826890WPc.LIZ();
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("live.pref.PREF_INSTALL_UPLOAD_");
                                                sb2.append(c19545211Sd.LJIIJ);
                                                editorLIZ.remove(StringBuilderCache.release(sb2)).apply();
                                            }
                                        }
                                        String str = c19545211Sd.LJIIJ;
                                        if (str != null) {
                                            AtomicBoolean atomicBoolean3 = DownloadListManager.LIZ;
                                            C19616311iA c19616311iALIZ = C19616311iA.h.LIZ();
                                            if (c19545211Sd.LJJZZIII == 1 && (set2 = c19616311iALIZ.b) != null && !set2.contains(str)) {
                                                c19616311iALIZ.b.add(str);
                                            }
                                            if (c19545211Sd.LJJZZIII == 3 && (set = c19616311iALIZ.b) != null && !set.contains(str)) {
                                                c19616311iALIZ.c.add(str);
                                            }
                                        }
                                        AtomicBoolean atomicBoolean4 = DownloadListManager.LIZ;
                                        DownloadListManager.LIZ(appContext, c19545211Sd, true);
                                        String str2 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        if (DownloadListManager.LIZJ(str2) == null) {
                                            DownloadListManager.LIZIZ.add(c19545211Sd);
                                        }
                                    }
                                }
                            });
                        }
                        getClass();
                        if (Intrinsics.areEqual(C11VE.LIZ.getValue().LJIIIZ(), Boolean.FALSE)) {
                            GameCPLogger.LIZ("GamecpInnerService", "初始化空压插件开关关闭 不初始化空压插件");
                        } else {
                            AirCompressManager airCompressManager = AirCompressManager.LIZ;
                            AirCompressManager.LJJ(1, null, null);
                        }
                        Keva keva = C11RE.LIZ;
                        if (!GameCpTargetUtils.isSaaS()) {
                            C11R8 c11r8 = C11R8.LIZ;
                            if (c11r8.getValue().LIZJ()) {
                                boolean zLIZLLL = c11r8.getValue().LIZLLL();
                                if (C11RE.LIZ.getBoolean("task_has_done", false) && !zLIZLLL) {
                                    GameCPLogger.LIZJ("ReserveDataMigrateHandler", "===== 已完成数据迁移任务，不再触发 =====");
                                    return;
                                }
                                if (C11RE.LIZIZ) {
                                    GameCPLogger.LIZJ("ReserveDataMigrateHandler", "===== 任务已经开始，不要重复开启 =====");
                                    return;
                                }
                                C11RE.LIZIZ = true;
                                GameCenterLog.LIZ = c11r8.getValue().LIZIZ();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("===== 游戏站预约数据迁移任务开始 debug=");
                                sb.append(GameCenterLog.LIZ);
                                sb.append("=====");
                                GameCPLogger.LIZJ("ReserveDataMigrateHandler", StringBuilderCache.release(sb));
                                ThreadMethodProxy.start(new TransmitThread() { // from class: X.11RC
                                    public CallbackRunnable _d_p;

                                    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                                    public final void run() {
                                        try {
                                            StackCarrier.replay((IContextGetter) this);
                                            LIZLLL();
                                        } finally {
                                            StackCarrier.restore((IContextGetter) this);
                                        }
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:45:0x01f3  */
                                    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public static void LIZLLL() throws org.json.JSONException {
                                        /*
                                            Method dump skipped, instructions count: 727
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C11RC.LIZLLL():void");
                                    }
                                });
                            }
                        }
                    }
                };
                if (zLJJIIJ) {
                    ThreadPoolHelper.getDefaultExecutor().submit(runnable);
                } else {
                    runnable.run();
                }
            }
        });
        C646030PFm.LIZIZ(C12CP.class, new NetWorkService());
        C646030PFm.LIZIZ(InterfaceC1776940wET.class, new InterfaceC1776940wET() { // from class: X.0w9g
            @Override // X.InterfaceC1776940wET
            public final boolean isDownloaded(Uri uri) {
                if (uri == null) {
                    return false;
                }
                return ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
            }

            @Override // X.InterfaceC1776940wET
            public final String getImageFilePath(String str) {
                File file;
                if (str == null || str.isEmpty()) {
                    return "";
                }
                Uri uri = Uri.parse(str);
                if (!isDownloaded(uri)) {
                    return "";
                }
                BinaryResource resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
                if (resource == null || (file = ((FileBinaryResource) resource).getFile()) == null) {
                    return "";
                }
                return file.getAbsolutePath();
            }
        });
        C646030PFm.LIZIZ(ITrackService.class, new ITrackService() { // from class: X.11uu
            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final Map<String, String> LJJIIZI() {
                return LJJJJZI(null, null);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJIJJLI(Map<String, String> logMap) {
                Intrinsics.checkNotNullParameter(logMap, "logMap");
                GamePromoteTrack.LIZIZ(logMap);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJJLIIIJL(Object page) {
                Intrinsics.checkNotNullParameter(page, "page");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJIILL(page);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LLFF(Object page) {
                Intrinsics.checkNotNullParameter(page, "page");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJIILJJIL(page);
            }

            public static GPTrackAction LIZ(int i) {
                GPTrackAction gPTrackAction = GPTrackAction.CLICK;
                if (i != gPTrackAction.getIntValue()) {
                    GPTrackAction gPTrackAction2 = GPTrackAction.DURATION;
                    if (i != gPTrackAction2.getIntValue()) {
                        GPTrackAction gPTrackAction3 = GPTrackAction.SHOW;
                        if (i != gPTrackAction3.getIntValue()) {
                            return GPTrackAction.UNKNOWN;
                        }
                        return gPTrackAction3;
                    }
                    return gPTrackAction2;
                }
                return gPTrackAction;
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final Map<String, Object> getViewTrackData(View trackView) {
                Map<String, Object> attrs;
                Intrinsics.checkNotNullParameter(trackView, "trackView");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GPViewTrackData gPViewTrackDataLJIIJJI = GamecpTracker.LJIIJJI(trackView);
                if (gPViewTrackDataLJIIJJI == null || (attrs = gPViewTrackDataLJIIJJI.getAttrs()) == null) {
                    return MapsKt__MapsKt.emptyMap();
                }
                return attrs;
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final boolean LJJJZ(C19718911yi moduleView) {
                C19697811vJ c19697811vJ;
                View view;
                Intrinsics.checkNotNullParameter(moduleView, "moduleView");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                C19695411uv c19695411uv = GamecpTracker.LJFF;
                c19695411uv.getClass();
                WeakReference<C19697811vJ> weakReference = c19695411uv.LIZ.get(String.valueOf(moduleView.hashCode()));
                if (weakReference != null && (c19697811vJ = weakReference.get()) != null) {
                    WeakReference<View> weakReference2 = c19697811vJ.h;
                    if (weakReference2 != null) {
                        view = weakReference2.get();
                    } else {
                        view = null;
                    }
                    return C19696311v4.LIZIZ(view);
                }
                return false;
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJLLI(View pageRootView) {
                Intrinsics.checkNotNullParameter(pageRootView, "pageRootView");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LIZ();
                PageCommonParamManager pageCommonParamManager = GamecpTracker.LJII;
                pageCommonParamManager.getClass();
                TrackViewUtils.LIZ.getClass();
                int iLJ = pageCommonParamManager.LJ(TrackViewUtils.LIZ(pageRootView));
                if (iLJ >= 0 && iLJ < pageCommonParamManager.e.size()) {
                    pageCommonParamManager.e.remove(iLJ);
                }
                PageCommonParamManager.LJI(pageRootView, null);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final Map<String, String> LJJJJZI(View view, String str) {
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                return GamecpTracker.LJIIJ(view, str);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJJJ(View view, Map<String, ? extends Object> attrs) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(attrs, "attrs");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJJIIZI(view, attrs);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJJJJLI(View trackView, HashMap<String, Object> routeParams) {
                Intrinsics.checkNotNullParameter(trackView, "trackView");
                Intrinsics.checkNotNullParameter(routeParams, "routeParams");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJFF(trackView, routeParams);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LLI(View pageRootView, Map<String, ? extends Map<String, String>> paramsMap) {
                Intrinsics.checkNotNullParameter(pageRootView, "pageRootView");
                Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJJIJIL(pageRootView, paramsMap);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void sendLog(String eventName, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(extra, "extra");
                LJIIL(null, eventName, extra);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJJLL(View moduleView, Map attrs) {
                Intrinsics.checkNotNullParameter(moduleView, "moduleView");
                Intrinsics.checkNotNullParameter(attrs, "attrs");
                GamecpTracker.LJIIZILJ(moduleView, "tab_game_comment", attrs, null, false, 56);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJJJJL(View pageRootView, Map paramsMap) {
                Intrinsics.checkNotNullParameter(pageRootView, "pageRootView");
                Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GPCommonFilterName.Companion.getClass();
                GamecpTracker.LJJ(null, pageRootView, new C19694311uk(C19613311hg.LIZJ(paramsMap), new C19605711gS(true), false));
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJIIL(View view, String eventName, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(extra, "extra");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJJIFFI(view, eventName, extra);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final String LJJLIIIJILLIZJL(int i, View trackView, boolean z) {
                Intrinsics.checkNotNullParameter(trackView, "trackView");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GPTrackAction trackAction = LIZ(i);
                Intrinsics.checkNotNullParameter(trackAction, "trackAction");
                return GamecpTracker.LJ(trackAction, GamecpTracker.LJIIJJI(trackView), z);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final C19697811vJ LJJI(long j, float f, boolean z, boolean z2) {
                return new C19697811vJ(j, z, f, z2, null, 48);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJJIZ(View trackView, HashMap<String, Object> viewParams, Map<String, ? extends Object> attrs, boolean z) {
                Intrinsics.checkNotNullParameter(trackView, "trackView");
                Intrinsics.checkNotNullParameter(viewParams, "viewParams");
                Intrinsics.checkNotNullParameter(attrs, "attrs");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                C0IQF c0iqfLJIIIIZZ = GamecpTracker.LJIIIIZZ(GPViewTrackData.class);
                Intrinsics.checkNotNull(c0iqfLJIIIIZZ, "null cannot be cast to non-null type com.bytedance.android.gamecp.common.track.filter.GPViewFilter");
                GPViewFilter gPViewFilter = (GPViewFilter) c0iqfLJIIIIZZ;
                gPViewFilter.getClass();
                gPViewFilter.LIZJ(trackView, null, viewParams, attrs, z, "");
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJJIJIL(C19718911yi moduleView, float f, boolean z, boolean z2, Rect rect, C1759480vmJ observer) {
                Intrinsics.checkNotNullParameter(moduleView, "moduleView");
                Intrinsics.checkNotNullParameter(observer, "observer");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJFF.LIZIZ(moduleView, f, z, z2, rect, observer);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJLLLLLL(View trackView, int i, boolean z, Map<String, ? extends Object> attrs, Map<String, ? extends Object> tempAttrs, float f) {
                Intrinsics.checkNotNullParameter(trackView, "trackView");
                Intrinsics.checkNotNullParameter(attrs, "attrs");
                Intrinsics.checkNotNullParameter(tempAttrs, "tempAttrs");
                GamecpTracker.LIZ.LJIIL(trackView, LIZ(i), attrs, tempAttrs, z, f);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LJJJJIZL(View trackView, String name, int i, Map<String, ? extends Object> attrs, Map<String, ? extends Object> routeData, boolean z) {
                Intrinsics.checkNotNullParameter(trackView, "trackView");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(attrs, "attrs");
                Intrinsics.checkNotNullParameter(routeData, "routeData");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GPTrackDataType gPTrackDataType = GPTrackDataType.PAGE;
                if (i != gPTrackDataType.getIntValue()) {
                    gPTrackDataType = GPTrackDataType.MODULE;
                }
                GamecpTracker.LJJIJIIJI(trackView, name, gPTrackDataType, attrs, routeData, z);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.ITrackService
            public final void LLIIJI(Object page, View pageRootView, String pageName, Map attrs, Map routeData, boolean z, String str) {
                JsonElement jsonElement;
                JsonObject asJsonObject;
                Intrinsics.checkNotNullParameter(page, "page");
                Intrinsics.checkNotNullParameter(pageRootView, "pageRootView");
                Intrinsics.checkNotNullParameter(pageName, "pageName");
                Intrinsics.checkNotNullParameter(attrs, "attrs");
                Intrinsics.checkNotNullParameter(routeData, "routeData");
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                C19694311uk c19694311uk = null;
                try {
                    if (UtilsKt.LIZIZ(str) && (jsonElement = C19776212Iz.LIZLLL.parse(str)) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (!asJsonObject.isJsonNull())) {
                        HashMap map = new HashMap();
                        GamecpTracker.LIZJ(asJsonObject, map);
                        GPCommonFilterName.Companion.getClass();
                        c19694311uk = new C19694311uk(C19613311hg.LIZIZ(map), new C19605711gS(false), true);
                    } else {
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.com.tr.gam81", "cpagparnod", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                GamecpTracker.LJIJ(page, pageRootView, pageName, attrs, routeData, c19694311uk, z);
            }
        });
        C646030PFm.LIZIZ(IDownloadOuterService.class, new DownloadOuterService());
        C646030PFm.LIZIZ(InterfaceC19692611uT.class, new InterfaceC19692611uT() { // from class: X.11fg
            @Override // X.InterfaceC19692611uT
            public final void LJJIJIIJI() {
                Lazy<GamecpWhiteBoxTester> lazy = GamecpWhiteBoxTester.LIZIZ;
                C19601211fj.LIZ().getClass();
            }

            @Override // X.InterfaceC19692611uT
            public final void LJJIJIIJIL() {
                Lazy<GamecpWhiteBoxTester> lazy = GamecpWhiteBoxTester.LIZIZ;
                C19601211fj.LIZ().getClass();
            }

            @Override // X.InterfaceC19692611uT
            public final void LJLJJL() {
                Lazy<GamecpWhiteBoxTester> lazy = GamecpWhiteBoxTester.LIZIZ;
                C19601211fj.LIZ().getClass();
            }

            @Override // X.InterfaceC19692611uT
            public final void LLFII() {
                Lazy<GamecpWhiteBoxTester> lazy = GamecpWhiteBoxTester.LIZIZ;
                C19601211fj.LIZ().getClass();
            }

            @Override // X.InterfaceC19692611uT
            public final void LJJJJ(Map<String, String> map) {
                Intrinsics.checkNotNullParameter(map, "map");
                Lazy<GamecpWhiteBoxTester> lazy = GamecpWhiteBoxTester.LIZIZ;
                C19601211fj.LIZ().getClass();
            }
        });
        C646030PFm.LIZIZ(IGameCpInstantPlayService.class, new GameCpInstantPlayService());
        C646030PFm.LIZIZ(IGameCpGameService.class, new GameCpGameService());
        C646030PFm.LIZIZ(IGameCPFmpMonitorService.class, new IGameCPFmpMonitorService() { // from class: X.11mw
            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void startComponentFmp(String trackId, String str) {
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                FMPMonitorTracker.LJIILJJIL(trackId, str);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void stopFmpTrack(String trackId, String str) {
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                if (str == null) {
                    str = "exit_early";
                }
                fMPMonitorTracker.LJIILLIIL(trackId, str);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void markActionEnd(String trackId, String action) {
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                Intrinsics.checkNotNullParameter(action, "action");
                FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), trackId, action);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void startFmpTrack(String trackEvent, String str) {
                Intrinsics.checkNotNullParameter(trackEvent, "trackEvent");
                FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                if (str == null) {
                    str = "";
                }
                FMPMonitorTracker.LJIILL(trackEvent, str, 0L, 4);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void endComponentFmp(String trackId, String str, long j) {
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                FMPMonitorTracker.LJIILIIL(j, trackId, str, "Normal");
            }

            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void addTrackExtra(String trackId, String field, String str) {
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                Intrinsics.checkNotNullParameter(field, "field");
                FMPMonitorTracker.LIZ(FMPMonitorTracker.LIZ, trackId, field, str, true, 16);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void addTrackField(String trackId, String field, String str) {
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                Intrinsics.checkNotNullParameter(field, "field");
                FMPMonitorTracker.LIZ(FMPMonitorTracker.LIZ, trackId, field, str, false, 24);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void markEventActionEnd(String trackId, String eventName, String action) {
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(action, "action");
                FMPMonitorTracker.LJIIJJI(trackId, eventName, action);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void addEventExtra(String trackId, String event, String field, String str) {
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(field, "field");
                FMPMonitorTracker.LIZIZ(trackId, event, field, str, true, 32);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void addEventField(String trackId, String event, String field, String str) {
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(field, "field");
                FMPMonitorTracker.LIZIZ(trackId, event, field, str, false, 48);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void markActionStart(String trackId, String action, String durationKey, boolean z) {
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(durationKey, "durationKey");
                FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), trackId, action, durationKey, z);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService
            public final void markEventActionStart(String trackId, String eventName, String action, String durationKey) {
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(durationKey, "durationKey");
                FMPMonitorTracker.LJIIL(trackId, eventName, action, durationKey);
            }
        });
        C646030PFm.LIZIZ(InterfaceC1125360fHX.class, new InterfaceC1125360fHX() { // from class: X.11Mr
            @Override // X.InterfaceC1125360fHX
            public final String LJIIJ(String str) {
                return HostProxy.getHostService().getHostRouteOutCertDataService().LJIIJ(str);
            }

            @Override // X.InterfaceC1125360fHX
            public final void LJIJ(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                HostProxy.getHostService().getHostRouteOutCertDataService().LJIJ(map, null);
            }

            @Override // X.InterfaceC1125360fHX
            public final Map<String, Object> LJIJI(String str, String str2) {
                return HostProxy.getHostService().getHostRouteOutCertDataService().LJIJI(str, "install_apk");
            }

            @Override // X.InterfaceC1125360fHX
            public final Map<String, Object> LJIILIIL(String str, String jumpReason) {
                Intrinsics.checkNotNullParameter(jumpReason, "jumpReason");
                return HostProxy.getHostService().getHostRouteOutCertDataService().LJIILIIL(str, jumpReason);
            }
        });
        try {
            Object objNewInstance = JavaCalls.newInstance("com.bytedance.android.gamecp.gamecpstrategy_impl.GameStrategyService", new Object[0]);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.gamecp.gamecpstrategy_api.IGameStrategyService");
            C646030PFm.LIZIZ(InterfaceC19660811pL.class, (InterfaceC19660811pL) objNewInstance);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam36", "inser", "java/lang/Exception", ProfileManager.VERSION);
        }
        C646030PFm.LIZIZ(IGameCpVideoOuterService.class, new GameCpVideoOuterService());
        try {
            Object objNewInstance2 = JavaCalls.newInstance("com.bytedance.gamecp.cloudgame_impl.GameCpCloudGameService", new Object[0]);
            if (objNewInstance2 == null) {
                C1EWE.LIZIZ(4, "GameCPContext", "register cloudgame service error ");
            }
            Intrinsics.checkNotNull(objNewInstance2, "null cannot be cast to non-null type com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService");
            C646030PFm.LIZIZ(IGameCpCloudGameService.class, (IGameCpCloudGameService) objNewInstance2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam36", "inser", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        try {
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) JavaCalls.newEmptyInstance(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.gamecp.live_impl.GameCpLiveServiceImpl"));
            if (interfaceC19606011gV == null) {
                C1EWE.LIZIZ(4, "GameCPContext", "register gamecplive service error ");
            }
            Intrinsics.checkNotNull(interfaceC19606011gV, "null cannot be cast to non-null type com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService");
            C646030PFm.LIZIZ(IGameCpLiveOuterService.class, interfaceC19606011gV);
            C646030PFm.LIZIZ(InterfaceC19606011gV.class, interfaceC19606011gV);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.gam36", "inser", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1EWE.LIZIZ(4, "GameCPContext", "register IGameCpLiveService service error," + thM1869exceptionOrNullimpl + ' ');
        }
        try {
            InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) JavaCalls.newEmptyInstance(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.gamecp.hybrid_impl.GameCpHybridServiceImpl"));
            if (interfaceC19641011m9 == null) {
                C1EWE.LIZIZ(4, "GameCPContext", "register gamecphybrid service error ");
            }
            Intrinsics.checkNotNull(interfaceC19641011m9, "null cannot be cast to non-null type com.bytedance.android.gamecp.hybrid_api.IGameCpHybridService");
            C646030PFm.LIZIZ(InterfaceC19641011m9.class, interfaceC19641011m9);
            objCreateFailure2 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.g.bu.gam36", "inser", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            C1EWE.LIZIZ(4, "GameCPContext", "register gamecphybrid service error," + thM1869exceptionOrNullimpl2 + ' ');
        }
        GameCpInitializer.INSTANCE.init();
    }

    @JvmStatic
    public static final boolean initContext(IHostService hostService) {
        Intrinsics.checkNotNullParameter(hostService, "hostService");
        C936210aMS.LIZ = hostService.getHostContext().getApplication();
        INSTANCE.initService();
        HostProxy.LIZ.getClass();
        HostProxy.LIZIZ = hostService;
        InterfaceC19542811Rf interfaceC19542811Rf = (InterfaceC19542811Rf) C646030PFm.LIZ(InterfaceC19542811Rf.class);
        if (interfaceC19542811Rf != null) {
            interfaceC19542811Rf.LJLIIIL(hostService);
            return true;
        }
        return true;
    }
}
