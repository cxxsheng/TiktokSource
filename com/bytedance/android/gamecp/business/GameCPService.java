package com.bytedance.android.gamecp.business;

import O.O;
import X.AbstractC19599511fS;
import X.AbstractC19782212Lh;
import X.AbstractC2323601Fqd;
import X.AnonymousClass1208;
import X.C07R4;
import X.C0AED;
import X.C0PE2;
import X.C0PLD;
import X.C0UXD;
import X.C0WPB;
import X.C0WPI;
import X.C0WVV;
import X.C1034600cv9;
import X.C11KA;
import X.C11N9;
import X.C11NB;
import X.C11PJ;
import X.C11PL;
import X.C11PN;
import X.C11R0;
import X.C11R2;
import X.C11R4;
import X.C11R5;
import X.C11RP;
import X.C11S4;
import X.C11SZ;
import X.C11TE;
import X.C11U6;
import X.C120X;
import X.C12EC;
import X.C12JU;
import X.C12ZJ;
import X.C1478570oTE;
import X.C1627510sLS;
import X.C1753206n1;
import X.C183P;
import X.C1884310z1e;
import X.C1921370zzQ;
import X.C1921430zzW;
import X.C19529611Md;
import X.C19540211Qf;
import X.C19540611Qj;
import X.C19540711Qk;
import X.C19543711Ro;
import X.C19545011Sb;
import X.C19545211Sd;
import X.C19548611Tl;
import X.C19550511Ue;
import X.C19552811Vb;
import X.C19597111f4;
import X.C19597611f9;
import X.C19598111fE;
import X.C19598511fI;
import X.C19598611fJ;
import X.C19598811fL;
import X.C19598911fM;
import X.C19599311fQ;
import X.C19599911fW;
import X.C19600011fX;
import X.C19600411fb;
import X.C19605811gT;
import X.C19606711gc;
import X.C19611311hM;
import X.C19612511hY;
import X.C19615311i0;
import X.C19616311iA;
import X.C19617511iM;
import X.C19626811jr;
import X.C19644811ml;
import X.C19686511tU;
import X.C19717611yV;
import X.C197308121n;
import X.C1EWE;
import X.C1HDT;
import X.C2507309lM;
import X.C646030PFm;
import X.C646050PFo;
import X.C647000PJf;
import X.C647080PJn;
import X.C647140PJt;
import X.C826890WPc;
import X.C828200WUd;
import X.C828650WVw;
import X.C835770Wjk;
import X.C929920aCJ;
import X.C936210aMS;
import X.InterfaceC1125360fHX;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1674890tZs;
import X.InterfaceC1935207bH;
import X.InterfaceC19532011Nb;
import X.InterfaceC19539211Pv;
import X.InterfaceC19544011Rr;
import X.InterfaceC19548511Tk;
import X.InterfaceC19599011fN;
import X.InterfaceC19599411fR;
import X.InterfaceC19606011gV;
import X.InterfaceC19612711ha;
import X.InterfaceC19633611kx;
import X.InterfaceC19641011m9;
import X.InterfaceC19692611uT;
import X.InterfaceC2273531Ds4;
import X.InterfaceC2358371HDk;
import X.InterfaceC647180PJx;
import X.InterfaceC647190PJy;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.gamecp.base.core.service.IDownloadOuterService;
import com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.core.service.IGameCpGameService;
import com.bytedance.android.gamecp.base.core.service.IGameCpInstantPlayService;
import com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService;
import com.bytedance.android.gamecp.base.core.service.IGameCpVideoOuterService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.base.core.service.depend.GameCPConnectionState;
import com.bytedance.android.gamecp.base.core.service.depend.GameCPWsMessage;
import com.bytedance.android.gamecp.base.core.service.depend.GameRelatePackageSource;
import com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameOrderResultCallback;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GameCPService;
import com.bytedance.android.gamecp.business.GamePromoteManager;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.card.GamePromoteCardV2;
import com.bytedance.android.gamecp.business.comment.edit.help.CommentRouterHelper;
import com.bytedance.android.gamecp.business.comment.edit.upload.CommentImgUploadCenter;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.datachannelmonitorlink.DataChannelMonitorLinkHandler;
import com.bytedance.android.gamecp.business.download.DownloadActionHelper;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.gamecp.business.download.FlowTipsDialog;
import com.bytedance.android.gamecp.business.download.GameResDownloader;
import com.bytedance.android.gamecp.business.download.GameStatusCacheHelper;
import com.bytedance.android.gamecp.business.download.ai.AiDownloadPredictor;
import com.bytedance.android.gamecp.business.download.ai.AiDownloadPreviewPredictor;
import com.bytedance.android.gamecp.business.download.ai.AiUserPortraitUtils;
import com.bytedance.android.gamecp.business.download.pause.DownloadPauseManager;
import com.bytedance.android.gamecp.business.download.recovery.DisasterRecoveryManager;
import com.bytedance.android.gamecp.business.download.util.GameRelatedPkgInfoUtils;
import com.bytedance.android.gamecp.business.downloadview.DownloadUIView;
import com.bytedance.android.gamecp.business.floatwindow.installguide.InstallGuideFloatWindowManager;
import com.bytedance.android.gamecp.business.gamebind.TencentGameBindManager;
import com.bytedance.android.gamecp.business.gamebind.api.GameRoleBindApi;
import com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager;
import com.bytedance.android.gamecp.business.gamedetail.PageVideoAndLiveProcessor;
import com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLauncher;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool;
import com.bytedance.android.gamecp.business.imagechoose.ImageChooseDialog;
import com.bytedance.android.gamecp.business.introduce.GamePromoteIntroDialog;
import com.bytedance.android.gamecp.business.micro.MicroGameManager;
import com.bytedance.android.gamecp.business.monitorlink.GamePromoteMonitorLinkHandler;
import com.bytedance.android.gamecp.business.orderdownload.GameOrderDownloadManager;
import com.bytedance.android.gamecp.business.orderdownload.api.entity.GameOrderDownloadLaunchType;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.business.playrank.PlayerRankSettingDialog;
import com.bytedance.android.gamecp.business.playrank.PlayerRankSettingDyDialog;
import com.bytedance.android.gamecp.business.props.PropUsageDialog;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.service.FmpCalculator;
import com.bytedance.android.gamecp.host_api.service.IGameBindPanelActionListener;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import com.bytedance.android.gamecp.host_api.service.IHostOpenAuthListener;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.kmp.gamecp.base.GameCpGlobalScope;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS124S0101000_20;
import kotlin.jvm.internal.ALambdaS14S1000100_39;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCPService implements IGameCPService {
    public AiDownloadPredictor a;
    public C19599311fQ c;
    public CompositeDisposable e;
    public final C19616311iA b = C19616311iA.h.LIZ();
    public final Map<Long, CompositeDisposable> d = new LinkedHashMap();
    public CompositeDisposable f = new CompositeDisposable();

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void clearLivePromoteIconShowStatus() {
        Lazy lazy = DataChannelMonitorLinkHandler.LIZ;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final int E() {
        DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
        return DownloadInfoFactory.LJFF();
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final boolean R() {
        if (C19600411fb.LIZ > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final C19548611Tl Y() {
        return C11U6.LIZIZ();
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final DownloadUIView g() {
        return new DownloadUIView();
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final Map<String, Object> getLiveSettings() {
        GameCPLiveSettingsMap.Companion.getClass();
        return GameCPLiveSettingsMap.instance;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final InterfaceC19692611uT L() {
        return (InterfaceC19692611uT) C646030PFm.LIZ(InterfaceC19692611uT.class);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final ITrackService LLLILZ() {
        return (ITrackService) C646030PFm.LIZ(ITrackService.class);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final InterfaceC1674890tZs LLLLLLJ() {
        return HostProxy.getHostService().getHostPlayCardService().LIZ();
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final InterfaceC1125360fHX LLZLLIL() {
        return (InterfaceC1125360fHX) C646030PFm.LIZ(InterfaceC1125360fHX.class);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final Set<String> M() {
        C19616311iA c19616311iA = this.b;
        if (c19616311iA != null) {
            return c19616311iA.b;
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void N() {
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZIZ(true);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void checkInstallFailPushTips() {
        GameCPLogger.LIZJ("GameCPService", "checkInstallFailPushTips ");
        GamePromoteManager.LIZIZ(2);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final IGameCpCloudGameService getCloudGameService() {
        return (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final IGameCPFmpMonitorService getGameCPFmpMonitorService() {
        return (IGameCPFmpMonitorService) C646030PFm.LIZ(IGameCPFmpMonitorService.class);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final IGameCpLiveOuterService getGameCpLiveService() {
        return (IGameCpLiveOuterService) C646030PFm.LIZ(IGameCpLiveOuterService.class);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final IGameCpVideoOuterService getGameCpVideoService() {
        return (IGameCpVideoOuterService) C646030PFm.LIZ(IGameCpVideoOuterService.class);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final IGameCpGameService getGameService() {
        return (IGameCpGameService) C646030PFm.LIZ(IGameCpGameService.class);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final IGameCpInstantPlayService getInstantPlayService() {
        return (IGameCpInstantPlayService) C646030PFm.LIZ(IGameCpInstantPlayService.class);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final IDownloadOuterService p() {
        return (IDownloadOuterService) C646030PFm.LIZ(IDownloadOuterService.class);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void preloadCloudGamePlugin() {
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService != null) {
            iGameCpCloudGameService.preloadCloudGamePlugin();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void u() {
        C1EWE.LIZIZ(4, "game-promote", "端智能停止预测");
        AiDownloadPredictor aiDownloadPredictor = this.a;
        if (aiDownloadPredictor != null) {
            aiDownloadPredictor.LJII();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final JSONObject C() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        if (!(c1627510sLSLJFF instanceof C19617511iM)) {
            c1627510sLSLJFF = null;
        }
        C19617511iM c19617511iM = (C19617511iM) c1627510sLSLJFF;
        if (c19617511iM == null) {
            return null;
        }
        return c19617511iM.s;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final boolean LLZLI() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C19616311iA c19616311iA = this.b;
        if (c19616311iA == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c19616311iA.f.LIZ(c19616311iA, C19616311iA.i[0])) == null) {
            return false;
        }
        return ((Boolean) interfaceC1162304Zu.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLZLL() {
        GameOrderDownloadLaunchType launchType = GameOrderDownloadLaunchType.COLD;
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        ((InterfaceC19532011Nb) GameOrderDownloadManager.LIZIZ.getValue()).LIZ(launchType, null);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final String b0() {
        InterfaceC1162204Zt<String> interfaceC1162204ZtZk1;
        C19616311iA c19616311iA = this.b;
        if (c19616311iA != null && (interfaceC1162204ZtZk1 = c19616311iA.Zk1()) != null) {
            return interfaceC1162204ZtZk1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final List<Object> getBehaviorList() {
        InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
        if (interfaceC19641011m9 != null) {
            return interfaceC19641011m9.getBehaviorList();
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final long j() {
        C19599311fQ c19599311fQ = this.c;
        long j = 0;
        if (c19599311fQ != null) {
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - c19599311fQ.LIZ) / 1000;
            if (jElapsedRealtime >= 0) {
                j = 86400;
                if (jElapsedRealtime <= 86400) {
                    return jElapsedRealtime;
                }
            }
        }
        return j;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final boolean LLLLLLL() {
        InstallGuideFloatWindowManager.LIZ.LIZLLL();
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ != null && roomLIZJ.isGameCPRoom() && InstallGuideFloatWindowManager.LIZ()) {
            AbstractC19599511fS abstractC19599511fSLIZ = C19615311i0.LIZ();
            if (abstractC19599511fSLIZ != null && abstractC19599511fSLIZ.LIZIZ()) {
                return true;
            }
            return InstallGuideFloatWindowManager.LIZIZ;
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void Z() throws JSONException {
        Lazy lazy = GameApkMd5Manager.LIZ;
        GameCPLogger.LIZ("game_apk_md5_GameApkMd5Manager", "calculateGameApkMd5SyncForDownloadList() start");
        if (!Intrinsics.areEqual(C1921370zzQ.LIZ.getValue().LIZLLL(), Boolean.TRUE)) {
            GameCPLogger.LIZ("game_apk_md5_GameApkMd5Manager", "calculateGameApkMd5SyncForDownloadList()  calculateMd5FromAppLaunchEnable is false, return");
        } else {
            C19540711Qk.LIZ.LJ(HostProxy.getHostService().getHostContext().getAppContext(), "", new C11N9() { // from class: X.11SU
                @Override // X.C11N9
                public final void LIZ(JSONObject jSONObject) {
                }

                @Override // X.C11N9
                public final void LIZIZ(List<C19545211Sd> downloadList) {
                    Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                    if (downloadList.isEmpty()) {
                        GameCPLogger.LIZ("game_apk_md5_GameApkMd5Manager", "calculateGameApkMd5SyncForDownloadList() downloadList is empty");
                        return;
                    }
                    int i = 0;
                    for (C19545211Sd c19545211Sd : downloadList) {
                        int i2 = i + 1;
                        if (i2 > 10) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("calculateGameApkMd5SyncForDownloadList() downloadList.size(): ");
                            sb.append(downloadList.size());
                            sb.append(", index: ");
                            sb.append(i);
                            sb.append(", index + 1 > MAX_CALCULATE_SIZE(10) return ");
                            GameCPLogger.LIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb));
                            return;
                        }
                        if (UtilsKt.LIZIZ(c19545211Sd.LJJLIIIJJIZ) && C19545111Sc.LIZIZ(c19545211Sd.LJJLIIIJJIZ)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("calculateGameApkMd5SyncForDownloadList() downloadInfo.packageName: ");
                            sb2.append(c19545211Sd.LJJLIIIJJIZ);
                            sb2.append(" isInstalled, start calculateGameApkMd5Async()");
                            GameCPLogger.LIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb2));
                            Lazy lazy2 = GameApkMd5Manager.LIZ;
                            GameApkMd5Manager.LIZIZ(c19545211Sd.LJIIJ, c19545211Sd.LJJLIIIJJIZ, "app_launch_download_list", null);
                        }
                        i = i2;
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final String h() {
        C19626811jr c19626811jr;
        String strLIZ = null;
        try {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
            if (!(c1627510sLSLJFF instanceof C19617511iM)) {
                c1627510sLSLJFF = null;
            }
            C19617511iM c19617511iM = (C19617511iM) c1627510sLSLJFF;
            if (c19617511iM == null || (c19626811jr = c19617511iM.q) == null) {
                return null;
            }
            strLIZ = C1753206n1.LIZ(c19626811jr);
            return strLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam12", "ggadetcomp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return strLIZ;
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLZIL() {
        GameCPLogger.LIZJ("GameCPService", "anchor exit room");
        Iterator it = ((LinkedHashMap) GamePromoteManager.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ((InterfaceC19599411fR) entry.getValue()).LIZ();
            ((InterfaceC19599411fR) entry.getValue()).cancel();
            it.remove();
        }
        Disposable disposable = GamePromoteManager.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        CompositeDisposable compositeDisposable = this.e;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLZZLLIL() {
        Lazy lazy = GameApkMd5Manager.LIZ;
        GameCPLogger.LIZ("game_apk_md5_GameApkMd5Manager", "initInstalledListenerForMd5() called");
        Context context = HostProxy.getHostService().getHostContext().getAppContext();
        TTDownloader.inst(context).addDownloadCompletedListener(new DownloadCompletedListener() { // from class: X.11Mg
            @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            }

            @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
            public final void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str) {
                Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            }

            @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
            public final void onDownloadFinished(DownloadInfo downloadInfo, String str) {
                Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            }

            @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
            public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
            }

            @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
            public final void onInstalled(DownloadInfo downloadInfo, String str) {
                C19529811Mf.LIZ(downloadInfo, "InstalledListener", str);
            }
        });
        if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
            Intrinsics.checkNotNullParameter(context, "context");
            C19550511Ue.LIZLLL(context).LIZ(new InterfaceC19539211Pv() { // from class: X.11Mh
                @Override // X.InterfaceC19539211Pv
                public final void LIZ(C11UM downloadModel) {
                    Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                }

                @Override // X.InterfaceC19539211Pv
                public final void LIZIZ(DownloadInfo downloadInfo) {
                    Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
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
                    C19529811Mf.LIZ(downloadInfo, "InstalledListener2", str);
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void prepareGameCenterBridge(Context context) {
        C19529611Md.LIZ(context);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void q(boolean z) {
        Lazy lazy = DataChannelMonitorLinkHandler.LIZ;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void unregisterAirCompressListener(String str) {
        AirCompressManager.LJJJIL(str);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final boolean T(String str) {
        return MicroGameManager.LIZIZ(str);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final boolean isRestoreFailed(String str) {
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        return AirCompressManager.LJJIIZ(str);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final boolean isSupportAirCompress(String str) {
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        return AirCompressManager.LJJIIJ(null, str);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final boolean G(String str) {
        if (str == null) {
            return true;
        }
        return C1034600cv9.LIZ.contains(C1034600cv9.LIZ(str));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final List<PlatformSupportPkg> J(String supportPkgJsonString) {
        Intrinsics.checkNotNullParameter(supportPkgJsonString, "supportPkgJsonString");
        return C19543711Ro.LJIIIZ(supportPkgJsonString);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final String getLynxCacheKey(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return C0UXD.LIZ.get(taskId);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void inDegradeScene(boolean z) {
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.inDegradeScene(z);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void postEvent(Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1478570oTE.LIZ().LIZIZ(event);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final NestedChildRecyclerView z(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NestedChildRecyclerView(context, null, 6, 0);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final Object LLLL(InterfaceC1935207bH liveRoomInstance) {
        Intrinsics.checkNotNullParameter(liveRoomInstance, "liveRoomInstance");
        ScopeManager scopeManager = ScopeManager.LIZ;
        GameCpGlobalScope.Companion companion = GameCpGlobalScope.Companion;
        scopeManager.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC19599011fN.class);
        Intrinsics.checkNotNull(objLJFF);
        return ((InterfaceC19599011fN) ((C12JU) objLJFF)).LLLL(liveRoomInstance);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final C120X a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
            return new C19540611Qj(context);
        }
        return new C19540211Qf(context);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void b(final C0PE2 c0pe2) throws JSONException {
        C19540711Qk.LIZ.LJ(HostProxy.getHostService().getHostContext().getAppContext(), "", new C11N9() { // from class: X.11fG
            @Override // X.C11N9
            public final void LIZIZ(List<C19545211Sd> downloadList) {
                Intrinsics.checkNotNullParameter(downloadList, "downloadList");
            }

            @Override // X.C11N9
            public final void LIZ(JSONObject jSONObject) {
                C0PE4 c0pe4 = c0pe2;
                if (c0pe4 != null) {
                    c0pe4.onResult(jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void f(Context context) {
        ILiveFloatViewService liveFloatViewService;
        if (!PageVideoAndLiveProcessor.LJIILL && (liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService()) != null) {
            liveFloatViewService.showFloatViewNow(context, null, true, false, null, C19686511tU.LIZ());
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void openGameCPPlayerRankInstruction(Context context) {
        if (context == null) {
            return;
        }
        HostProxy.getHostService().getActionHandleService().handle(context, "sslocal://webcast_lynxview?type=popup&gravity=bottom&rate_height=450&load_taro=0&horizontal_width=375&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_douyin%2Fpages%2Faudiencelist%2Frule%2Ftemplate.js%3Fsource%3Daudience%26source_type%3D3%26types%3D%257B%2522types%2522%253A%255B3%255D%257D");
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void A(GameCPConnectionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWsConnectStateChanged state: ");
        sb.append(state);
        GameCPLogger.LIZJ("GameCPService", StringBuilderCache.release(sb));
        Lambda lambda = GamePromoteManager.LIZ;
        if (C11KA.LIZ[state.ordinal()] == 1) {
            Completable.fromAction(new Action() { // from class: X.11fO
                @Override // io.reactivex.functions.Action
                public final void run() {
                    GamePromoteManager.LIZIZ(1);
                }
            }).subscribeOn(Schedulers.io()).subscribe();
        }
    }

    public final String LIZJ(JsonElement jsonElement) {
        Object asString;
        Object obj = null;
        if (jsonElement == null) {
            asString = null;
        } else {
            try {
                asString = jsonElement.getAsString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam12", "optstr", "java/lang/Throwable", ProfileManager.VERSION);
                asString = ResultKt.createFailure(th);
                Result.m1866constructorimpl(asString);
            }
        }
        Result.m1866constructorimpl(asString);
        if (!Result.m1872isFailureimpl(asString)) {
            obj = asString;
        }
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLLLZLLLI(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnloadAiPredictor, roomid:");
        sb.append(j);
        GameCPLogger.LIZJ("GameCPService", StringBuilderCache.release(sb));
        AiDownloadPredictor aiDownloadPredictor = this.a;
        if (aiDownloadPredictor != null) {
            if (aiDownloadPredictor.f != null) {
                aiDownloadPredictor.f = null;
            }
            aiDownloadPredictor.LJII();
            ((ArrayList) aiDownloadPredictor.o).clear();
            aiDownloadPredictor.h = false;
            aiDownloadPredictor.e.clear();
        }
        this.a = null;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void d0(JsonObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Context context = HostProxy.getHostService().getHostContext().getAppContext();
        JSONObject params2 = GameResDownloader.LIZ(null, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params2, "params");
        ((C11PN) GameResDownloader.LIZ.getValue()).LIZ(context, params2);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final Number getGameReserveStatus(String str) {
        Number number;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        String str2 = null;
        if (!(c1627510sLSLJFF instanceof C19617511iM)) {
            c1627510sLSLJFF = null;
        }
        C19617511iM c19617511iM = (C19617511iM) c1627510sLSLJFF;
        if (c19617511iM != null && c19617511iM.f3986t != null && ((LinkedHashMap) c19617511iM.f3986t).get(str) != null) {
            number = (Number) ((LinkedHashMap) c19617511iM.f3986t).get(str);
        } else {
            number = -2;
        }
        if (str != null) {
            if (c19617511iM != null) {
                str2 = c19617511iM.f;
            }
            if (Intrinsics.areEqual(str, str2)) {
                return number;
            }
        }
        return -1;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void l(String str) {
        GameCPLogger.LIZJ("GameCPService", "updateAiPredictList");
        AiDownloadPredictor aiDownloadPredictor = this.a;
        if (aiDownloadPredictor != null && !C19606711gc.LIZ(false)) {
            TypeIntrinsics.asMutableCollection(aiDownloadPredictor.p).remove(str);
            if (((ArrayList) aiDownloadPredictor.p).isEmpty()) {
                aiDownloadPredictor.LJII();
            }
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void handleWsMessage(GameCPWsMessage wsMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(wsMessage, "wsMessage");
        GameCPLogger.LIZ("WebSocket", "GameCPService handleWsMessage");
        Lambda lambda = GamePromoteManager.LIZ;
        if (wsMessage.getServiceId() == 16778218 && wsMessage.getMethodId() == 1) {
            GameCPLogger.LIZ("WebSocket", "GamePromoteManager handleWsMessage");
            if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
                GameOrderDownloadLaunchType launchType = GameOrderDownloadLaunchType.WEB_SOCKET;
                JSONObject jsonObject = wsMessage.toJsonObject();
                Intrinsics.checkNotNullParameter(launchType, "launchType");
                ((InterfaceC19532011Nb) GameOrderDownloadManager.LIZIZ.getValue()).LIZ(launchType, jsonObject);
                return;
            }
            GameCenterBase.LJIIIIZZ().handleWsMessage(wsMessage.toJsonObject());
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final String K(String gameId) throws JSONException {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        HashMap map = (HashMap) GamecpTracker.LJIIJ(null, null);
        String str = (String) map.get("promote_scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_gamecp_audience_detail?game_id=");
        sb.append(gameId);
        sb.append("&enter_from=micro_game");
        Uri.Builder builderAppendQueryParameter = Uri.parse(StringBuilderCache.release(sb)).buildUpon().appendQueryParameter("promote_scene", str);
        if (Intrinsics.areEqual(str, "live")) {
            CharSequence charSequence = (CharSequence) map.get("content_id");
            if (charSequence == null || charSequence.length() == 0) {
                return null;
            }
            builderAppendQueryParameter.appendQueryParameter("room_id", (String) map.get("content_id"));
        } else if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((HashMap) GamecpTracker.LJIIJ(null, null)).entrySet()) {
            jSONObject.putOpt((String) entry.getKey(), entry.getValue());
        }
        JSONObject jSONObjectPutOpt = new JSONObject().putOpt("dygame_track_context", jSONObject);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPutOpt, "putOpt(...)");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("previous_module", "game_detail_icon");
        jSONObjectPutOpt.putOpt("route", jSONObject2);
        return builderAppendQueryParameter.appendQueryParameter("report_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPutOpt)).build().toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(final long r4) {
        /*
            r3 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "create room success, roomid:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "GameCPService"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZJ(r0, r1)
            kotlin.jvm.internal.Lambda r0 = com.bytedance.android.gamecp.business.GamePromoteManager.LIZ
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r0 = r0.getLiveService()
            com.bytedance.android.gamecp.host_api.model.Room r2 = r0.LIZJ()
            if (r2 == 0) goto L68
            boolean r1 = r2.isGameCPRoom()
            r0 = 1
            if (r1 != r0) goto L68
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r0 = r0.getLiveService()
            java.lang.String r1 = r0.getEventLiveType()
            if (r1 == 0) goto L41
            int r0 = r1.hashCode()
            switch(r0) {
                case -1618089424: goto L6b;
                case -1515096103: goto L76;
                case 3165170: goto L81;
                case 103772132: goto L8c;
                case 439491086: goto L97;
                default: goto L41;
            }
        L41:
            com.bytedance.android.gamecp.common.model.live.LiveMode r1 = com.bytedance.android.gamecp.common.model.live.LiveMode.VIDEO
        L43:
            com.bytedance.android.gamecp.common.model.live.LiveMode r0 = com.bytedance.android.gamecp.common.model.live.LiveMode.SCREEN_RECORD
            if (r1 != r0) goto L68
            X.11gn r0 = X.C19607811gn.LIZ
            java.lang.Object r0 = r0.getValue()
            X.11hJ r0 = (X.C19611011hJ) r0
            boolean r0 = r0.LJIIJJI()
            if (r0 == 0) goto La2
            java.util.List r0 = r2.getGameInfoList()
            if (r0 == 0) goto L69
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarGameInfo r0 = (com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarGameInfo) r0
            if (r0 == 0) goto L69
            java.lang.String r0 = r0.gameId
        L65:
            com.bytedance.android.gamecp.business.GamePromoteManager.LIZJ(r4, r0)
        L68:
            return
        L69:
            r0 = 0
            goto L65
        L6b:
            java.lang.String r0 = "video_live"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L41
            com.bytedance.android.gamecp.common.model.live.LiveMode r1 = com.bytedance.android.gamecp.common.model.live.LiveMode.VIDEO
            goto L43
        L76:
            java.lang.String r0 = "voice_live"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L41
            com.bytedance.android.gamecp.common.model.live.LiveMode r1 = com.bytedance.android.gamecp.common.model.live.LiveMode.AUDIO
            goto L43
        L81:
            java.lang.String r0 = "game"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L41
            com.bytedance.android.gamecp.common.model.live.LiveMode r1 = com.bytedance.android.gamecp.common.model.live.LiveMode.SCREEN_RECORD
            goto L43
        L8c:
            java.lang.String r0 = "media"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L41
            com.bytedance.android.gamecp.common.model.live.LiveMode r1 = com.bytedance.android.gamecp.common.model.live.LiveMode.MEDIA
            goto L43
        L97:
            java.lang.String r0 = "third_party"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L41
            com.bytedance.android.gamecp.common.model.live.LiveMode r1 = com.bytedance.android.gamecp.common.model.live.LiveMode.THIRD_PARTY
            goto L43
        La2:
            X.11Sa r0 = new X.11Sa
            r0.<init>()
            com.bytedance.android.gamecp.business.GamePromoteManager.LIZLLL(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.GameCPService.e(long):void");
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLZZ(String str, String str2) {
        C11TE.LIZ(str, str2, "");
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final List<PlatformSupportPkg> F(Context context, List<PlatformSupportPkg> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C19543711Ro.LJ(context, list, false);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLLLLILLIL(String eventName, Map<String, String> params) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        DataChannelMonitorLinkHandler.LJI(eventName, params);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLLLLLIL(Context context, Map<String, String> map) {
        if (context == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new GamePromoteIntroDialog(context, map));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void preLoadGameDetailImage(JSONObject jSONObject, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1884310z1e.LIZLLL(jSONObject, scene);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void y(Context context, Bundle arguments) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        CommentRouterHelper.LIZ(context, arguments, null);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLLZL(Context context, JsonObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C19540711Qk.LIZ.LIZIZ(context, DownloadInfoFactory.LIZ.LIZ(params, null));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void onAnchorRoomContextCreated(long j, String str) {
        this.e = new CompositeDisposable();
        Disposable disposable = (Disposable) C183P.LIZ(new ALambdaS14S1000100_39(j, str, 0)).getSecond();
        CompositeDisposable compositeDisposable = this.e;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void preLoadDetailLynxCard(Context context, Map<String, String> map) {
        if (context == null) {
            context = C936210aMS.LIZ;
        }
        if (map == null) {
            map = new LinkedHashMap<>();
        }
        if (context != null) {
            GameDetailHybridCardPool.LJFF(context, map);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLLLZLLIL(Context context, JsonObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
        C19545211Sd c19545211SdLIZ = DownloadInfoFactory.LIZ.LIZ(params, null);
        C19540711Qk.LIZ.LJIIJ(appContext, c19545211SdLIZ);
        DownloadActionHelper downloadActionHelperRemove = DownloadActionHelper.LJI.remove(String.valueOf(c19545211SdLIZ.LJIJI));
        if (downloadActionHelperRemove != null && !downloadActionHelperRemove.LIZ.isDisposed()) {
            downloadActionHelperRemove.LIZ.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.11R3] */
    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final int LLZZJLIL(JsonObject params, final C11R5 listener) {
        int iLJFF;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Context context = HostProxy.getHostService().getHostContext().getAppContext();
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(LIZJ(params.get("token")));
        if (intOrNull != null) {
            iLJFF = intOrNull.intValue();
        } else {
            DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
            iLJFF = DownloadInfoFactory.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribeDownloadGameRes ");
            sb.append(params);
            sb.append(" ,newToken = ");
            sb.append(iLJFF);
            C1EWE.LIZIZ(6, "RESOURCE_DOWNLOAD_REGISTER", StringBuilderCache.release(sb));
            params.addProperty("token", String.valueOf(iLJFF));
        }
        JSONObject params2 = GameResDownloader.LIZ(null, params);
        ?? r1 = new C11R4() { // from class: X.11R3
            @Override // X.C11R4
            public final void onCancel() {
                listener.onCancel();
            }

            @Override // X.C11R4
            public final void onReady() {
                listener.onReady();
            }

            @Override // X.C11R4
            public final void LJIJJ(int i) {
                listener.LJIJJ(i);
            }

            @Override // X.C11R4
            public final void LJJI(String str) {
                listener.LJJI(str);
            }

            @Override // X.C11R4
            public final void LJJLIIIIJ(ProgressData progressData) {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                listener.LJJLIIIIJ(progressData);
            }

            @Override // X.C11R4
            public final void LJJLIIIJJI(ProgressData progressData) {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                listener.LJJLIIIJJI(progressData);
            }

            @Override // X.C11R4
            public final void onError(int i, int i2) {
                listener.onError(i, i2);
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params2, "params");
        ((C11PN) GameResDownloader.LIZ.getValue()).LIZIZ(context, params2, r1);
        return iLJFF;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLZZZZ(String from, C0WPI c0wpi) {
        Observable<AbstractC19782212Lh<C2507309lM>> propPlayerRankStatus;
        Observable<AbstractC19782212Lh<C2507309lM>> observableObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(from, "from");
        if ((TextUtils.equals("live_prop", from) || TextUtils.equals("privacy_settings_prop", from)) && Intrinsics.areEqual(C1921430zzW.LIZ.getValue(), Boolean.FALSE)) {
            c0wpi.LIZ(false);
            return;
        }
        c0wpi.LIZ(true);
        if (!Intrinsics.areEqual(from, "live_prop") && !Intrinsics.areEqual(from, "privacy_settings_prop")) {
            Lazy lazy = LiveBroadcastBaseClient.LIZ;
            propPlayerRankStatus = ((GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class)).getDownloadPlayerRankStatus();
        } else {
            Lazy lazy2 = LiveBroadcastBaseClient.LIZ;
            propPlayerRankStatus = ((GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class)).getPropPlayerRankStatus();
        }
        if (propPlayerRankStatus != null && (observableObserveOn = propPlayerRankStatus.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(c0wpi, 4), 3), new AConsumerS126S0100000_39((Function1) new ALambdaS88S1000000_37(from, 7), 3))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, new CompositeDisposable());
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void buildExtraEventMap(String str, HashMap<String, String> extra) throws JSONException {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (Intrinsics.areEqual(str, "dygame_module_show") || Intrinsics.areEqual(str, "dygame_module_click")) {
            String str2 = extra.get("module_name");
            String str3 = extra.get("game_id");
            GameCPLogger.LIZ("GameCPService", "buildExtraEventMap " + str2 + ' ' + str3);
            if (UtilsKt.LIZIZ(str2) && UtilsKt.LIZIZ(str3) && UtilsKt.LIZIZ(extra.get("attr")) && Intrinsics.areEqual(str2, "download")) {
                try {
                    String str4 = extra.get("attr");
                    Intrinsics.checkNotNull(str4);
                    JSONObject jSONObject = new JSONObject(str4);
                    Map mapLJFF = C19543711Ro.LJFF(str3);
                    if (mapLJFF != null) {
                        for (Map.Entry entry : mapLJFF.entrySet()) {
                            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    extra.put("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam12", "buexema", "java/lang/Exception", ProfileManager.VERSION);
                    GameCPLogger.e("GameCPService", "buildExtraEventMap exception", e);
                }
            }
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void openGameCommentEditPage(Context context, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        String value = new SettingKey<String>() { // from class: X.0zzG
        }.getValue();
        try {
            Uri.Builder builderBuildUpon = Uri.parse(Uri.parse(value).getQueryParameter("url")).buildUpon();
            String str = (String) params.get("game_id");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("game_id", str);
            String str3 = (String) params.get("display_rating");
            if (str3 == null) {
                str3 = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("display_rating", str3);
            String str4 = (String) params.get(Scene.SCENE_SERVICE);
            if (str4 == null) {
                str4 = "";
            }
            String string = builderAppendQueryParameter2.appendQueryParameter(Scene.SCENE_SERVICE, str4).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Uri uri = Uri.parse(value);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Uri.Builder builderAppendQueryParameter3 = SchemaUtilsKt.removeQueryParameterSafely(uri, "url").buildUpon().appendQueryParameter("url", string);
            String str5 = (String) params.get("custom_track_context");
            if (str5 == null) {
                str5 = "";
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("custom_track_context", str5);
            String str6 = (String) params.get("route_params");
            if (str6 != null) {
                str2 = str6;
            }
            HostProxy.getHostService().getHostAction().handleSchema(context, builderAppendQueryParameter4.appendQueryParameter("route_params", str2).build().toString(), new Bundle());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.hy.gam23", "enwrcom1di", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("GamePromoteHybrid", e.toString());
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final boolean o(String str, String str2) {
        String str3;
        Object obj;
        Object obj2;
        Lazy lazy = MicroGameManager.LIZ;
        if (str != null && str.length() != 0) {
            try {
                str3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(C11NB.LIZ().getPackageManager(), str, 0).versionName;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.mic6.mic7", "gmicpkve", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            str3 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUpdate remoteVersion = ");
        sb.append(str2);
        sb.append(", localVersion = ");
        sb.append(str3);
        GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listSplit$default2.iterator();
            while (it2.hasNext()) {
                Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull((String) it2.next());
                if (intOrNull2 != null) {
                    arrayList2.add(intOrNull2);
                }
            }
            int iMax = Math.max(arrayList.size(), arrayList2.size());
            for (int i = 0; i < iMax; i++) {
                if (i >= 0 && i < arrayList.size()) {
                    obj = arrayList.get(i);
                } else {
                    obj = 0;
                }
                int iIntValue = ((Number) obj).intValue();
                if (i >= 0 && i < arrayList2.size()) {
                    obj2 = arrayList2.get(i);
                } else {
                    obj2 = 0;
                }
                if (iIntValue > ((Number) obj2).intValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final int w(JsonObject params, final IGameDownloadListener listener) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
        final C19545211Sd c19545211SdLIZ = DownloadInfoFactory.LIZ.LIZ(params, null);
        C11S4.LIZ(c19545211SdLIZ.LJIJI);
        String str = c19545211SdLIZ.LJJJLL;
        String str2 = c19545211SdLIZ.LJJLIIIJLLLLLLLZ;
        if (str2 == null) {
            str2 = "";
        }
        int i = c19545211SdLIZ.LJJLIIIJILLIZJL;
        String str3 = c19545211SdLIZ.LJJLIIIJJIZ;
        C11R2 c11r2LIZ = C11R0.LIZ(i, c19545211SdLIZ.LJJJIL, str, str2, str3, c19545211SdLIZ.LJIJ, c19545211SdLIZ.LIZ);
        if (c11r2LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch by getState ");
            sb.append(c11r2LIZ.LIZ);
            GameCPLogger.LIZJ("download_status", StringBuilderCache.release(sb));
            Integer num = c11r2LIZ.LIZ;
            if (num != null) {
                if (num.intValue() == 0) {
                    listener.onReady();
                } else if (num.intValue() == 2) {
                    Integer num2 = c11r2LIZ.LIZIZ;
                    if (num2 != null) {
                        iIntValue3 = num2.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    listener.LJJLIIIIJ(new ProgressData(iIntValue3, "0Kb/s", 0, "0Kb/s", iIntValue3, 0L, 0L, 0.0f, "", "0", false));
                } else if (num.intValue() == 1) {
                    Integer num3 = c11r2LIZ.LIZIZ;
                    if (num3 != null) {
                        iIntValue2 = num3.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    listener.LJJLIIIJJI(new ProgressData(iIntValue2, "0Kb/s", 0, "0Kb/s", iIntValue2, 0L, 0L, 0.0f, "", "0", false));
                } else if (num.intValue() == 5) {
                    Integer num4 = c11r2LIZ.LIZJ;
                    if (num4 != null) {
                        iIntValue = num4.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    listener.onError(iIntValue);
                } else if (num.intValue() == 4) {
                    listener.onCancel();
                } else if (num != null) {
                    if (num.intValue() == 3) {
                        listener.LJJI("");
                    } else if (num.intValue() != -2) {
                        if (num.intValue() == 6) {
                            listener.onInstalled(new InstalledFinishData(false, null));
                        } else if (num.intValue() == 7) {
                            listener.onUpdate();
                        }
                    }
                }
            }
        }
        C19540711Qk.LIZ.LJIIIZ(appContext, c19545211SdLIZ, new IGameDownloadListener() { // from class: X.11S8
            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LLJJ(int i2) {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void R(int i2) {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onCancel() {
                listener.onCancel();
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onReady() {
                listener.onReady();
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onUpdate() {
                listener.onUpdate();
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJIJJ(int i2) {
                listener.LJIJJ(i2);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJI(String str4) {
                listener.LJJI(str4);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onError(int i2) {
                listener.onError(i2);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIJJI(ProgressData progressData) {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                listener.LJJLIIIJJI(progressData);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onInstalled(InstalledFinishData installedFinishData) {
                Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
                listener.onInstalled(installedFinishData);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIIJ(ProgressData progressData) {
                boolean z;
                boolean z2;
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                C19545211Sd c19545211Sd = c19545211SdLIZ;
                IGameDownloadListener iGameDownloadListener = listener;
                try {
                    C11S9 value = C11S6.LIZ.getValue();
                    if (UtilsKt.LIZIZ(c19545211Sd.LJJLIIIJLLLLLLLZ) && ((value.LIZIZ() == 1 || value.LIZIZ() == 2) && System.currentTimeMillis() - DownloadPauseManager.LIZJ <= value.LJ() && Intrinsics.areEqual(DownloadPauseManager.LIZLLL, "game_ad"))) {
                        String strC = O.C("gamecp.key.DOWNLOAD_PAUSE_TEXT_SHOW_", c19545211Sd.LJJLIIIJLLLLLLLZ);
                        if (C826890WPc.LIZIZ().getInt(strC, 0) == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        GameCPLogger.LIZJ("download_pause_dialog", O.C("game_cp_service key =", strC, ", needShow=", Boolean.valueOf(z), ", from = ", c19545211Sd.LJFF, ",clickFromPage=", DownloadPauseManager.LIZLLL));
                        if (HostProxy.getHostService().getHostContext().isLocalTest() && value.LJI()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z || z2) {
                            String strLIZIZ = DownloadPauseManager.LIZIZ(Long.valueOf(c19545211Sd.LJLJJLL.LJIILIIL), progressData, false);
                            if (strLIZIZ.length() == 0) {
                                strLIZIZ = C826900WPd.LJIIJ(R.string.__res_0x7f113524);
                                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
                            }
                            progressData.setDownloadRedeemText(strLIZIZ);
                            C826890WPc.LIZ().putInt(strC, 1).apply();
                        }
                        iGameDownloadListener.LJJLIIIIJ(progressData);
                    } else {
                        iGameDownloadListener.LJJLIIIIJ(progressData);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.GameCPService$subscribeDownloadGame$1", "opau", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }, false);
        Integer num5 = c19545211SdLIZ.LJIJI;
        if (num5 != null) {
            return num5.intValue();
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0241 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0273 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02f6 A[Catch: all -> 0x048f, PHI: r4
      0x02f6: PHI (r4v6 java.lang.String) = (r4v4 java.lang.String), (r4v7 java.lang.String) binds: [B:154:0x02f2, B:152:0x02ee] A[DONT_GENERATE, DONT_INLINE], TryCatch #6 {all -> 0x048f, blocks: (B:147:0x02de, B:151:0x02e8, B:156:0x02f6, B:157:0x0309, B:158:0x0327), top: B:224:0x02de }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03fd A[Catch: all -> 0x048d, TryCatch #5 {all -> 0x048d, blocks: (B:167:0x0351, B:169:0x037c, B:175:0x039d, B:177:0x03d4, B:178:0x03eb, B:179:0x03ee, B:181:0x03f4, B:182:0x03fd, B:185:0x0407, B:188:0x0411, B:190:0x0443, B:192:0x045c, B:194:0x047c, B:196:0x0484), top: B:223:0x0351 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cb A[Catch: JSONException -> 0x011a, TryCatch #4 {JSONException -> 0x011a, blocks: (B:37:0x00c1, B:39:0x00cb, B:40:0x00d1, B:49:0x00e9, B:51:0x00ef, B:52:0x0100, B:54:0x0106, B:45:0x00de, B:34:0x00b3, B:36:0x00bb), top: B:221:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00de A[Catch: JSONException -> 0x011a, TryCatch #4 {JSONException -> 0x011a, blocks: (B:37:0x00c1, B:39:0x00cb, B:40:0x00d1, B:49:0x00e9, B:51:0x00ef, B:52:0x0100, B:54:0x0106, B:45:0x00de, B:34:0x00b3, B:36:0x00bb), top: B:221:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef A[Catch: JSONException -> 0x011a, TryCatch #4 {JSONException -> 0x011a, blocks: (B:37:0x00c1, B:39:0x00cb, B:40:0x00d1, B:49:0x00e9, B:51:0x00ef, B:52:0x0100, B:54:0x0106, B:45:0x00de, B:34:0x00b3, B:36:0x00bb), top: B:221:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleSendV3Event(java.lang.String r26, org.json.JSONObject r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.GameCPService.handleSendV3Event(java.lang.String, org.json.JSONObject):void");
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLLLLZL(Context context, Bundle bundle, Boolean bool) {
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZLLL(context, bundle, false);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLLZLL(Context context, Bundle bundle, Boolean bool) {
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZLLL(context, bundle, true);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void a0(Context context, JSONObject jSONObject, InterfaceC19548511Tk interfaceC19548511Tk) {
        Intrinsics.checkNotNullParameter(context, "context");
        AudienceOrderEffect.Companion.LIZ(context, jSONObject, interfaceC19548511Tk);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void bindTencentRoleInTest(Context context, Map<String, Object> params, IGameJSBCallerListener listener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        TencentGameBindManager.LIZIZ(params, listener);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void k(String str, String str2, InterfaceC19633611kx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GameDetailPreRequestUtil.LJIIL(str, str2, listener);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void onWxMiniProgramResp(int i, String str, String str2) {
        IGameCpCloudGameService cloudGameService = getCloudGameService();
        if (cloudGameService != null) {
            cloudGameService.onWxMiniProgramResp(i, str, str2);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void registerAirCompressListener(String str, String str2, IAirCompressListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        AirCompressManager.LJJIJIIJIL(str, listener);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void s(String str, String str2, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        GameApkMd5Manager.LIZIZ(str, str2, from, null);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void H(Context context, String from, C646050PFo c646050PFo) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (context == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PlayerRankSettingDialog(context, from, c646050PFo));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void O(Context context, Map params, final C12EC c12ec) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PropUsageDialog(context, params, null, new C0WPB() { // from class: X.11fP
            @Override // X.C0WPB
            public final void onDismiss(boolean z) {
                InterfaceC19599811fV interfaceC19599811fV = c12ec;
                if (interfaceC19599811fV != null) {
                    interfaceC19599811fV.onDismiss(z);
                }
            }
        }));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final Disposable i(JSONObject params, Function1 onSuccess, Function2 onFail) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        return AiUserPortraitUtils.LIZ(1, params, onSuccess, onFail);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void openCloudGameLynxPage(Context context, String str, Bundle bundle) {
        GameCPLogger.LIZJ("GameCPService", "open cloud game lynx page");
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService != null) {
            iGameCpCloudGameService.openCloudGameLynxPage(context, str, bundle);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void r(final Context context, final InterfaceC19544011Rr callback, final String gameId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C19540711Qk.LIZ.LJ(context, "", new C11N9() { // from class: X.11Rq
            @Override // X.C11N9
            public final void LIZ(JSONObject jSONObject) {
            }

            @Override // X.C11N9
            public final void LIZIZ(List<C19545211Sd> downloadList) {
                Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                if (downloadList.isEmpty()) {
                    callback.onResult("download");
                    LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                    GameStatusCacheHelper.LIZLLL(gameId, 0, null, true, 4);
                    return;
                }
                for (final C19545211Sd c19545211Sd : downloadList) {
                    if (Intrinsics.areEqual(gameId, c19545211Sd.LJIIJ)) {
                        DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
                        c19545211Sd.LJIJI = Integer.valueOf(DownloadInfoFactory.LJFF());
                        C19540711Qk c19540711Qk = C19540711Qk.LIZ;
                        final Context context2 = context;
                        final InterfaceC19544011Rr interfaceC19544011Rr = callback;
                        c19540711Qk.LJIIIZ(context2, c19545211Sd, new IGameDownloadListener() { // from class: X.11Rs
                            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                            public final void LJIJJ(int i) {
                            }

                            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                            public final void LLJJ(int i) {
                            }

                            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                            public final void R(int i) {
                            }

                            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                            public final void onCancel() {
                                interfaceC19544011Rr.onResult("");
                                C19540711Qk.LIZ.LJIIJ(context2, c19545211Sd);
                            }

                            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                            public final void onReady() {
                                interfaceC19544011Rr.onResult("download");
                                C19540711Qk.LIZ.LJIIJ(context2, c19545211Sd);
                            }

                            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                            public final void onUpdate() {
                                interfaceC19544011Rr.onResult("update");
                                C19540711Qk.LIZ.LJIIJ(context2, c19545211Sd);
                            }

                            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                            public final void LJJI(String str) {
                                interfaceC19544011Rr.onResult("install");
                                C19540711Qk.LIZ.LJIIJ(context2, c19545211Sd);
                            }

                            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                            public final void LJJLIIIIJ(ProgressData progressData) {
                                Intrinsics.checkNotNullParameter(progressData, "progressData");
                                interfaceC19544011Rr.onResult("continue_download");
                                C19540711Qk.LIZ.LJIIJ(context2, c19545211Sd);
                            }

                            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                            public final void LJJLIIIJJI(ProgressData progressData) {
                                Intrinsics.checkNotNullParameter(progressData, "progressData");
                                interfaceC19544011Rr.onResult("pause_download");
                                C19540711Qk.LIZ.LJIIJ(context2, c19545211Sd);
                            }

                            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                            public final void onError(int i) {
                                interfaceC19544011Rr.onResult("retry");
                                C19540711Qk.LIZ.LJIIJ(context2, c19545211Sd);
                            }

                            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                            public final void onInstalled(InstalledFinishData installedFinishData) {
                                Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
                                interfaceC19544011Rr.onResult("launch");
                                C19540711Qk.LIZ.LJIIJ(context2, c19545211Sd);
                            }
                        }, false);
                        return;
                    }
                }
                callback.onResult("download");
                LruCache<String, Triple<Integer, Object, Boolean>> lruCache2 = GameStatusCacheHelper.LIZ;
                GameStatusCacheHelper.LIZLLL(gameId, 0, null, true, 4);
            }
        });
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void x(Context context, Room room, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (context != null && room != null) {
            GameCPLogger.LJ("GameCPService", "PromoteListDialog is forbidden");
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void I(long j, String uniqueKey, String name) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f = new CompositeDisposable();
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.parseToolbarData(j, uniqueKey, name, this.f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void showTencentBindPage(Context context, Map<String, Object> params, final IGameJSBCallerListener listener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Lazy lazy = TencentGameBindManager.LIZ;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = context;
        boolean z = context instanceof Activity;
        T baseContext = context;
        if (!z) {
            while (baseContext instanceof ContextWrapper) {
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            objectRef.element = baseContext;
        }
        HostProxy.getHostService().getHostGameBindService().showTencentBindPage((Context) objectRef.element, params, new IGameBindPanelActionListener() { // from class: X.11fY
            @Override // com.bytedance.android.gamecp.host_api.service.IGameBindPanelActionListener
            public final void onNotInstalled(String platform) throws JSONException {
                Intrinsics.checkNotNullParameter(platform, "platform");
                if (Intrinsics.areEqual(platform, "0")) {
                    GameCPLogger.LIZ("TencentGameBindManager", "wechat_uninstall");
                    ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f11b3b9), 0);
                } else if (Intrinsics.areEqual(platform, ProfileManager.VERSION)) {
                    GameCPLogger.LIZ("TencentGameBindManager", "qq_uninstall");
                    ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f11ac73), 0);
                }
                try {
                    IGameJSBCallerListener iGameJSBCallerListener = listener;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("isSuccess", false);
                    iGameJSBCallerListener.onSuccess(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam8.TencentGameBindManager$showTencentBindPage$1", "onNotInstalled", "java/lang/Exception", ProfileManager.VERSION);
                }
                C19600211fZ c19600211fZ = TencentGameBindManager.LIZJ;
                if (c19600211fZ != null) {
                    c19600211fZ.onNotInstalled(platform);
                }
            }

            @Override // com.bytedance.android.gamecp.host_api.service.IGameBindPanelActionListener
            public final void onJumpToBindPageSuccess(String way) {
                Context context2;
                int i;
                ActivityManager activityManager;
                final ActivityManager.AppTask appTask;
                Intrinsics.checkNotNullParameter(way, "way");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open tencent bind page success:");
                sb.append(way);
                GameCPLogger.LIZ("TencentGameBindManager", StringBuilderCache.release(sb));
                Object obj = null;
                listener.onSuccess(null);
                C19600211fZ c19600211fZ = TencentGameBindManager.LIZJ;
                if (c19600211fZ != null) {
                    c19600211fZ.onJumpToBindPageSuccess(way);
                }
                if (!Intrinsics.areEqual(way, "qq_h5") && (context2 = objectRef.element) != null) {
                    try {
                        if ((context2 instanceof Activity) && (i = Build.VERSION.SDK_INT) >= 28) {
                            Activity mainActivity = HostProxy.getHostService().getHostAppService().getMainActivity();
                            if (RunnableC1894350zHq.d == null) {
                                RunnableC1894350zHq.d = Application.getProcessName();
                            }
                            String str = RunnableC1894350zHq.d;
                            if (str != null && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null) && Intrinsics.areEqual(RunnableC1894350zHq.d, context2.getPackageName()) && mainActivity != null && mainActivity.getTaskId() == ((Activity) context2).getTaskId()) {
                                GameCPLogger.LIZJ("MultiStackFix", "isMainProgress");
                                return;
                            }
                            Object systemService = ((Activity) context2).getSystemService("activity");
                            if ((systemService instanceof ActivityManager) && (activityManager = (ActivityManager) systemService) != null) {
                                List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
                                final int taskId = ((Activity) context2).getTaskId();
                                if (i >= 29) {
                                    Intrinsics.checkNotNull(appTasks);
                                    Iterator<T> it = appTasks.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Object next = it.next();
                                        if (((ActivityManager.AppTask) next).getTaskInfo().taskId == taskId) {
                                            obj = next;
                                            break;
                                        }
                                    }
                                    appTask = (ActivityManager.AppTask) obj;
                                } else {
                                    Intrinsics.checkNotNull(appTasks);
                                    Iterator<T> it2 = appTasks.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        Object next2 = it2.next();
                                        if (((ActivityManager.AppTask) next2).getTaskInfo().id == taskId) {
                                            obj = next2;
                                            break;
                                        }
                                    }
                                    appTask = (ActivityManager.AppTask) obj;
                                }
                                ThreadUtils.LIZJ(new Runnable() { // from class: X.0zHr
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        GameCPLogger.LIZJ("MultiStackFix", "runOnMain");
                                        RunnableC1894350zHq runnableC1894350zHq = new RunnableC1894350zHq(taskId, appTask);
                                        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(runnableC1894350zHq);
                                        UtilityKotlinExtentionsKt.LIZ.postDelayed(runnableC1894350zHq, PageSessionHandleDelay.DEFAULT);
                                    }
                                });
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam8.mul59", "fix", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }

            @Override // com.bytedance.android.gamecp.host_api.service.IGameBindPanelActionListener
            public final void onError(String way, String errorMsg) {
                Intrinsics.checkNotNullParameter(way, "way");
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open ");
                sb.append(way);
                sb.append(" error:");
                sb.append(errorMsg);
                GameCPLogger.LIZ("TencentGameBindManager", StringBuilderCache.release(sb));
                listener.onError(errorMsg);
                C19600211fZ c19600211fZ = TencentGameBindManager.LIZJ;
                if (c19600211fZ != null) {
                    c19600211fZ.onError(way, errorMsg);
                }
            }
        });
    }

    public final void LIZIZ(Context context, JSONObject jSONObject, InterfaceC647180PJx interfaceC647180PJx) {
        ArrayList arrayList = new ArrayList();
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ImageChooseDialog(context, JSONObjectProtectorUtils.getInt(jSONObject, "max_image_count") - JSONObjectProtectorUtils.getInt(jSONObject, "selected_image_count"), null, C835770Wjk.LIZ(), false, null, new ALambdaS243S0300000_20(this, (GameCPService) interfaceC647180PJx, (InterfaceC647180PJx) arrayList, (ArrayList<JSONObject>) 0), jSONObject));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam12", "opalbint1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLZLLLL(String roomId, String uniqueKey, String source) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        AiDownloadPreviewPredictor aiDownloadPreviewPredictorRemove = C19605811gT.LIZ.remove(C19605811gT.LIZ(roomId, uniqueKey, source));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeAndStopPredictor ");
        sb.append(C19605811gT.LIZ(roomId, uniqueKey, source));
        sb.append(" and hashCode=");
        if (aiDownloadPreviewPredictorRemove != null) {
            iHashCode = aiDownloadPreviewPredictorRemove.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        C1EWE.LIZIZ(4, "game-promote-ai", StringBuilderCache.release(sb));
        if (aiDownloadPreviewPredictorRemove != null) {
            aiDownloadPreviewPredictorRemove.f = null;
            aiDownloadPreviewPredictorRemove.LIZJ();
            aiDownloadPreviewPredictorRemove.g = false;
            aiDownloadPreviewPredictorRemove.e.clear();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void m(String roomId, String uniqueKey, String source) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        AiDownloadPreviewPredictor aiDownloadPreviewPredictor = (AiDownloadPreviewPredictor) ((LinkedHashMap) C19605811gT.LIZ).get(C19605811gT.LIZ(roomId, uniqueKey, source));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unloadPredictor ");
        sb.append(C19605811gT.LIZ(roomId, uniqueKey, source));
        sb.append(" and hashCode=");
        if (aiDownloadPreviewPredictor != null) {
            iHashCode = aiDownloadPreviewPredictor.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        C1EWE.LIZIZ(4, "game-promote-ai", StringBuilderCache.release(sb));
        if (aiDownloadPreviewPredictor != null) {
            aiDownloadPreviewPredictor.f = null;
            aiDownloadPreviewPredictor.LIZJ();
            aiDownloadPreviewPredictor.g = false;
            aiDownloadPreviewPredictor.e.clear();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void setGamePromoteRankSetting(String from, int i, C0WPI c0wpi) {
        Observable<AbstractC19782212Lh<Object>> propPlayerRankStatus;
        Observable<AbstractC19782212Lh<Object>> observableObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!Intrinsics.areEqual(from, "live_prop") && !Intrinsics.areEqual(from, "privacy_settings_prop")) {
            Lazy lazy = LiveBroadcastBaseClient.LIZ;
            propPlayerRankStatus = ((GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class)).setDownloadPlayerRankStatus(i, 0);
        } else {
            Lazy lazy2 = LiveBroadcastBaseClient.LIZ;
            propPlayerRankStatus = ((GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class)).setPropPlayerRankStatus(i, 0);
        }
        if (propPlayerRankStatus != null && (observableObserveOn = propPlayerRankStatus.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS124S0101000_20(c0wpi, i, 0), 3), new AConsumerS126S0100000_39((Function1) new ALambdaS124S0101000_20(i, c0wpi, 1), 3))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, new CompositeDisposable());
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void setVideoGamePromoteAnchorState(boolean z, String str, String str2) {
        if (C19597111f4.LIZ && str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            C19597611f9 c19597611f9LIZIZ = C19597111f4.LIZIZ(StringBuilderCache.release(sb));
            c19597611f9LIZIZ.LIZIZ = z;
            if (z) {
                c19597611f9LIZIZ.LIZJ = SystemClock.elapsedRealtime();
                return;
            }
            if (c19597611f9LIZIZ.LIZ == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append('_');
                sb2.append(str2);
                C19597111f4.LIZIZ.remove(StringBuilderCache.release(sb2));
                return;
            }
            if (c19597611f9LIZIZ.LIZJ == 0) {
                return;
            }
            c19597611f9LIZIZ.LIZLLL += SystemClock.elapsedRealtime() - c19597611f9LIZIZ.LIZJ;
            c19597611f9LIZIZ.LIZJ = 0L;
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void t(final Context context, final JSONObject params, final C647140PJt c647140PJt) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        int i = Build.VERSION.SDK_INT;
        if (i == 33) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES"};
        } else if (i >= 34) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
        } else {
            strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
        }
        if (C197308121n.LIZJ(context, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            if (GameCpTargetUtils.isXg()) {
                HostProxy.getHostService().getHostAppService().checkUploadPlugin(context, true, new C19598511fI(this, context, params, c647140PJt));
                return;
            } else {
                LIZIZ(context, params, c647140PJt);
                return;
            }
        }
        Activity activityLIZ = C0PLD.LIZ(context);
        TokenCert tokenCert = C828650WVw.LIZ;
        C19717611yV c19717611yV = new C19717611yV(activityLIZ);
        c19717611yV.LIZJ = new C0WVV();
        c19717611yV.LIZ(new InterfaceC2273531Ds4() { // from class: X.11f6
            @Override // X.InterfaceC2273531Ds4
            public final void LIZ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
            }

            @Override // X.InterfaceC2273531Ds4
            public final void LIZJ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                GameCPService gameCPService = this.LIZ;
                Context context2 = context;
                JSONObject jSONObject = params;
                InterfaceC647180PJx interfaceC647180PJx = c647140PJt;
                gameCPService.getClass();
                if (GameCpTargetUtils.isXg()) {
                    HostProxy.getHostService().getHostAppService().checkUploadPlugin(context2, true, new C19598511fI(gameCPService, context2, jSONObject, interfaceC647180PJx));
                } else {
                    gameCPService.LIZIZ(context2, jSONObject, interfaceC647180PJx);
                }
            }
        }, C828650WVw.LIZ, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void S(Context context, List list, final C647080PJn c647080PJn) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        final CommentImgUploadCenter commentImgUploadCenter = new CommentImgUploadCenter();
        final ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = (JSONObject) it.next();
            try {
                String strOptString = jSONObject.optString("key");
                String str = "";
                if (strOptString == null) {
                    strOptString = "";
                }
                String strOptString2 = jSONObject.optString("raw_data_url");
                if (strOptString2 != null) {
                    str = strOptString2;
                }
                if (strOptString.length() > 0 && str.length() > 0) {
                    C828200WUd c828200WUd = new C828200WUd(0L);
                    c828200WUd.b = strOptString;
                    c828200WUd.f = str;
                    arrayList.add(c828200WUd);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam12", "upim", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        final JSONArray jSONArray = new JSONArray();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str2 = ((C828200WUd) it2.next()).f;
            if (str2 != null) {
                arrayList2.add(str2);
            }
        }
        commentImgUploadCenter.LIZ(context, arrayList2, true, new Function1<LinkedHashMap<String, String>, Unit>() { // from class: com.bytedance.android.gamecp.business.GameCPService$uploadImage$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LinkedHashMap<String, String> linkedHashMap) throws JSONException {
                LinkedHashMap<String, String> result = linkedHashMap;
                Intrinsics.checkNotNullParameter(result, "result");
                GameCPService gameCPService = this.this$0;
                ArrayList<C828200WUd> arrayList3 = arrayList;
                gameCPService.getClass();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                Iterator<C828200WUd> it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    C828200WUd next = it3.next();
                    C828200WUd c828200WUd2 = next;
                    if (result.containsKey(c828200WUd2.f)) {
                        c828200WUd2.g = result.get(c828200WUd2.f);
                        arrayList5.add(next);
                    } else {
                        arrayList4.add(c828200WUd2);
                    }
                }
                Pair pair = TuplesKt.to(arrayList5, arrayList4);
                List<C828200WUd> list2 = (List) pair.getFirst();
                pair.getSecond();
                JSONArray jSONArray2 = jSONArray;
                for (C828200WUd c828200WUd3 : list2) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("key", c828200WUd3.b);
                    jSONObject2.put("uri", c828200WUd3.g);
                    jSONArray2.put(jSONObject2);
                }
                InterfaceC647190PJy interfaceC647190PJy = c647080PJn;
                if (interfaceC647190PJy != null) {
                    interfaceC647190PJy.onSuccess(jSONArray);
                }
                CommentImgUploadCenter commentImgUploadCenter2 = commentImgUploadCenter;
                commentImgUploadCenter2.LIZLLL.clear();
                commentImgUploadCenter2.LIZIZ.clear();
                commentImgUploadCenter2.LIZ.clear();
                commentImgUploadCenter2.LIZJ.dispose();
                commentImgUploadCenter2.LIZJ.clear();
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void U(Context context, String eventName, Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C19616311iA c19616311iALIZ = C19616311iA.h.LIZ();
        Object obj = ((LinkedHashMap) logMap).get("game_id");
        if (obj != null) {
            List list = (List) ((LinkedHashMap) c19616311iALIZ.e).get(obj);
            if (((List) ((LinkedHashMap) c19616311iALIZ.e).get(obj)) != null) {
                boolean z = true;
                if (!r0.isEmpty()) {
                    List listLJ = C19543711Ro.LJ(context, list, false);
                    Integer numLIZLLL = C19543711Ro.LIZLLL(list);
                    if (listLJ == null || !(!listLJ.isEmpty())) {
                        z = false;
                    }
                    if (z) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = listLJ.iterator();
                        while (it.hasNext()) {
                            String name = ((PlatformSupportPkg) it.next()).getName();
                            if (name != null) {
                                arrayList.add(name);
                            }
                        }
                        LIZ("user_info", ProfileManager.VERSION, arrayList, numLIZLLL, logMap);
                        LIZ("attr", ProfileManager.VERSION, arrayList, numLIZLLL, logMap);
                    } else {
                        LIZ("user_info", "0", null, numLIZLLL, logMap);
                        LIZ("attr", "0", null, numLIZLLL, logMap);
                    }
                }
            }
        }
        HostProxy.getHostService().getLogService().logV3(eventName, logMap);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void bindTencentGameRole(final Context context, final Map<String, Object> params, final IGameJSBCallerListener listener) throws JSONException {
        boolean zBooleanValue;
        Context baseContext;
        String string;
        JSONObject jSONObject;
        String string2;
        Boolean bool;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Lazy lazy = TencentGameBindManager.LIZ;
        Object obj = params.get("is_auth");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Object obj2 = params.get("extra_params");
        if (obj2 != null && (string = obj2.toString()) != null) {
            try {
                String strOptString = new JSONObject(string).optString("from_id");
                if (strOptString != null) {
                    Object obj3 = params.get("common_params");
                    if (obj3 != null && (string2 = obj3.toString()) != null) {
                        try {
                            jSONObject = new JSONObject(string2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam8.ten", "trucomp", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject = new JSONObject();
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("promote_scene_sub");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        jSONObjectOptJSONObject.put("from_id", strOptString);
                        jSONObject.put("promote_scene_sub", jSONObjectOptJSONObject);
                        params.put("common_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gam8.ten", "trucomp", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.gam8.ten", "trucomp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (zBooleanValue) {
            GameCPLogger.LIZ("TencentGameBindManager", "showPlatformPage");
            TencentGameBindManager.LIZJ(context, params, listener);
            return;
        }
        if (!(context instanceof FragmentActivity)) {
            baseContext = context;
            while (baseContext instanceof ContextWrapper) {
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            if (!(baseContext instanceof FragmentActivity)) {
                GameCPLogger.LIZ("TencentGameBindManager", "context not FragmentActivity");
                listener.onError("context not FragmentActivity");
                return;
            }
        } else {
            baseContext = context;
        }
        GameCPLogger.LIZ("TencentGameBindManager", "showAuthDialog");
        HostProxy.getHostService().getHostGameBindService().openLoadingAuthDialog((FragmentActivity) baseContext, params, new IHostOpenAuthListener() { // from class: X.11fa
            @Override // com.bytedance.android.gamecp.host_api.service.IHostOpenAuthListener
            public final void onError(int i, String errorMsg) throws JSONException {
                String string3;
                String string4;
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open auth error:");
                sb.append(i);
                sb.append('-');
                sb.append(errorMsg);
                GameCPLogger.LIZ("TencentGameBindManager", StringBuilderCache.release(sb));
                IGameJSBCallerListener iGameJSBCallerListener = listener;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i);
                sb2.append('-');
                sb2.append(errorMsg);
                iGameJSBCallerListener.onError(StringBuilderCache.release(sb2));
                Object obj4 = params.get("route");
                String string5 = null;
                if (obj4 != null) {
                    string3 = obj4.toString();
                } else {
                    string3 = null;
                }
                Object obj5 = params.get("common_params");
                if (obj5 != null) {
                    string4 = obj5.toString();
                } else {
                    string4 = null;
                }
                Lazy lazy2 = TencentGameBindManager.LIZ;
                Object obj6 = params.get("extra_attr");
                if (obj6 != null) {
                    string5 = obj6.toString();
                }
                JSONObject jSONObjectLIZ = TencentGameBindManager.LIZ(string5);
                try {
                    jSONObjectLIZ.put("type", "tx");
                    jSONObjectLIZ.put("result", "fail");
                } catch (JSONException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.g.bu.gam8.TencentGameBindManager$bindTencentGameRole$1", "oer", "org/json/JSONException", ProfileManager.VERSION);
                }
                C11SP.LIZ("doulink_dy_authz_result", string3, string4, jSONObjectLIZ);
            }

            @Override // com.bytedance.android.gamecp.host_api.service.IHostOpenAuthListener
            public final void onSuccess(String grantedPermissions, String authCode, boolean z) throws JSONException {
                String string3;
                String string4;
                Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
                Intrinsics.checkNotNullParameter(authCode, "authCode");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open auth success:");
                sb.append(authCode);
                GameCPLogger.LIZ("TencentGameBindManager", StringBuilderCache.release(sb));
                Lazy lazy2 = TencentGameBindManager.LIZ;
                ((GameRoleBindApi) C12CK.LIZ().LIZIZ(GameRoleBindApi.class)).bindRoleAuth(String.valueOf(params.get("game_id")), 0).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS393S0000000_35.get$arr$(21), 27), new AConsumerS126S0100000_39((Function1) AFLambdaS393S0000000_35.get$arr$(22), 27));
                TencentGameBindManager.LIZJ(context, params, listener);
                Object obj4 = params.get("route");
                String string5 = null;
                if (obj4 != null) {
                    string3 = obj4.toString();
                } else {
                    string3 = null;
                }
                Object obj5 = params.get("common_params");
                if (obj5 != null) {
                    string4 = obj5.toString();
                } else {
                    string4 = null;
                }
                Object obj6 = params.get("extra_attr");
                if (obj6 != null) {
                    string5 = obj6.toString();
                }
                JSONObject jSONObjectLIZ = TencentGameBindManager.LIZ(string5);
                try {
                    jSONObjectLIZ.put("type", "tx");
                    jSONObjectLIZ.put("result", "succeed");
                } catch (JSONException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.g.bu.gam8.TencentGameBindManager$bindTencentGameRole$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                }
                C11SP.LIZ("doulink_dy_authz_result", string3, string4, jSONObjectLIZ);
            }
        });
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLLZZIL(long j, String uniqueKey, String source) {
        InterfaceC19641011m9 interfaceC19641011m9;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room exit, roomid:");
        sb.append(j);
        GameCPLogger.LIZJ("GameCPService", StringBuilderCache.release(sb));
        C19599311fQ c19599311fQ = this.c;
        if (c19599311fQ != null) {
            c19599311fQ.LIZ = 0L;
        }
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.onRoomExit(j);
        }
        Disposable disposable = GamePromoteManager.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = GamePromoteManager.LJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C1478570oTE.LIZ().LIZIZ(new C19599911fW(j));
        this.f.dispose();
        CompositeDisposable compositeDisposable = (CompositeDisposable) ((LinkedHashMap) this.d).get(Long.valueOf(j));
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.d.remove(Long.valueOf(j));
        if (C19598911fM.LIZ.getValue().LIZJ() && (interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class)) != null) {
            interfaceC19641011m9.cancelPreloadHybridCard(j, uniqueKey, source);
        }
        boolean z = C19597111f4.LIZ;
        String strValueOf = String.valueOf(j);
        if (C19597111f4.LIZ && strValueOf != null && strValueOf.length() != 0) {
            Map<String, String> map = C19597111f4.LIZJ;
            String str = (String) ((LinkedHashMap) map).get(strValueOf);
            if (str != null && str.length() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strValueOf);
                sb2.append('_');
                sb2.append(str);
                C19597611f9 c19597611f9LIZIZ = C19597111f4.LIZIZ(StringBuilderCache.release(sb2));
                c19597611f9LIZIZ.LJ = false;
                if (c19597611f9LIZIZ.LIZ == 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strValueOf);
                    sb3.append('_');
                    sb3.append(str);
                    C19597111f4.LIZIZ.remove(StringBuilderCache.release(sb3));
                    map.remove(strValueOf);
                } else if (c19597611f9LIZIZ.LJFF != 0) {
                    c19597611f9LIZIZ.LJI += SystemClock.elapsedRealtime() - c19597611f9LIZIZ.LJFF;
                    c19597611f9LIZIZ.LJFF = 0L;
                }
            }
        }
        DisasterRecoveryManager disasterRecoveryManager = DisasterRecoveryManager.LIZ;
        String.valueOf(j);
        DisasterRecoveryManager.LJI = false;
        FMPMonitorTracker.LIZ.LJIILLIIL(FMPMonitorTracker.LJI, "exit_early");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014a  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Double] */
    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q(android.content.Context r17, java.lang.String r18, kotlin.jvm.functions.Function0 r19) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.GameCPService.Q(android.content.Context, java.lang.String, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.11PJ] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.11PM] */
    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void X(final Context context, JsonObject params, final C647000PJf callback) throws UnsupportedEncodingException {
        int asInt;
        boolean asBoolean;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strDecode;
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLIZJ = LIZJ(params.get("gameId"));
        if (context != null && strLIZJ.length() != 0) {
            Lazy lazy = GameResDownloader.LIZ;
            final ?? r6 = new C11PL() { // from class: X.11PM
                @Override // X.C11PL
                public final void LIZ() {
                    callback.LIZ();
                }

                @Override // X.C11PL
                public final void onContinue() {
                    callback.onContinue();
                }

                @Override // X.C11PL
                public final void onError(Integer num, String str) {
                    callback.onError(num, str);
                }
            };
            JsonElement jsonElement = params.get("downloadStatus");
            if (jsonElement != null) {
                asInt = jsonElement.getAsInt();
            } else {
                asInt = 0;
            }
            JsonElement jsonElement2 = params.get("can_show_tips");
            if (jsonElement2 != null) {
                asBoolean = jsonElement2.getAsBoolean();
            } else {
                asBoolean = false;
            }
            Pair pairLIZIZ = GameResDownloader.LIZIZ(params);
            final JSONObject jSONObject = (JSONObject) pairLIZIZ.getFirst();
            final Map map = (Map) pairLIZIZ.getSecond();
            final JSONObject jSONObjectLIZ = GameResDownloader.LIZ(jSONObject, params);
            C19598811fL value = new SettingKey<C19598811fL>() { // from class: X.11fK
                {
                    new C19598811fL();
                    new C19598811fL();
                }
            }.getValue();
            JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("download_info");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("pkg");
            } else {
                strOptString = null;
            }
            if (strOptString == null || (!StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "..", false, 2, (Object) null))) {
                if (jSONObjectOptJSONObject != null) {
                    strOptString2 = jSONObjectOptJSONObject.optString("save_path");
                } else {
                    strOptString2 = null;
                }
                Intrinsics.checkNotNull(value);
                if (strOptString2 != null && !StringsKt__StringsKt.contains$default((CharSequence) strOptString2, (CharSequence) "..", false, 2, (Object) null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("/sdcard/Android/data/");
                    sb.append(context.getPackageName());
                    sb.append("/files");
                    if (!StringsKt__StringsJVMKt.startsWith$default(strOptString2, StringBuilderCache.release(sb), false, 2, null)) {
                        List<String> listLIZ2 = value.LIZ();
                        if (listLIZ2 != null && !listLIZ2.isEmpty() && (listLIZ = value.LIZ()) != null) {
                            Iterator<T> it = listLIZ.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (StringsKt__StringsJVMKt.startsWith$default(strOptString2, (String) next, false, 2, null)) {
                                    if (next != null) {
                                    }
                                }
                            }
                            if (jSONObjectOptJSONObject != null) {
                                strDecode = URLDecoder.decode(strOptString3, "utf-8");
                                Intrinsics.checkNotNull(strDecode);
                                if (!StringsKt__StringsKt.contains$default((CharSequence) strDecode, (CharSequence) "passport", false, 2, (Object) null)) {
                                    if (asInt != 0) {
                                    }
                                    final ?? r2 = new C11PL() { // from class: X.11PJ
                                        @Override // X.C11PL
                                        public final void onContinue() throws JSONException {
                                            r6.onContinue();
                                            jSONObject.put("only_wifi", false);
                                            Lazy lazy2 = GameResDownloader.LIZ;
                                            ((C11PN) GameResDownloader.LIZ.getValue()).LIZJ(context, jSONObjectLIZ);
                                        }

                                        @Override // X.C11PL
                                        public final void LIZ() throws JSONException {
                                            r6.LIZ();
                                            jSONObject.put("only_wifi", true);
                                            Lazy lazy2 = GameResDownloader.LIZ;
                                            ((C11PN) GameResDownloader.LIZ.getValue()).LIZJ(context, jSONObjectLIZ);
                                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                            if (C11PK.LIZ()) {
                                                C11P0.LIZ(4, "pre_fail_start", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                            } else {
                                                GameCenterBase.LJIIIIZZ().getClass();
                                                C11P1.LIZ(4, "pre_fail_start", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                            }
                                        }

                                        @Override // X.C11PL
                                        public final void onError(Integer num, String str) {
                                            r6.onError(num, str);
                                        }
                                    };
                                    final FlowTipsDialog flowTipsDialog = new FlowTipsDialog(context, new C07R4() { // from class: X.11PO
                                        @Override // X.C07R4
                                        public final void LIZ() {
                                            r2.LIZ();
                                        }

                                        @Override // X.C07R4
                                        public final void onContinue() {
                                            r2.onContinue();
                                        }
                                    });
                                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(flowTipsDialog, new DialogInterface.OnDismissListener() { // from class: X.11fA
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            Map<String, String> map2 = null;
                                            if (flowTipsDialog.getHasClickContinue()) {
                                                Map<String, String> map3 = map;
                                                if (map3 != null) {
                                                    map3.put("click_position", "download_now");
                                                    map2 = map3;
                                                }
                                                C19552811Vb.LJII("download_block_pop_click", false, map2, new String[0]);
                                                return;
                                            }
                                            if (flowTipsDialog.getHasClickWait()) {
                                                Map<String, String> map4 = map;
                                                if (map4 != null) {
                                                    map4.put("click_position", "wait_wifi");
                                                    map2 = map4;
                                                }
                                                C19552811Vb.LJII("download_block_pop_click", false, map2, new String[0]);
                                                return;
                                            }
                                            r2.onContinue();
                                            Map<String, String> map5 = map;
                                            if (map5 != null) {
                                                map5.put("click_position", "no_action");
                                                map2 = map5;
                                            }
                                            C19552811Vb.LJII("download_block_pop_click", false, map2, new String[0]);
                                        }
                                    });
                                    flowTipsDialog.setContent("当前处于移动网络环境，下载资源包需要使用4G流量，请确认是否在当前环境完成下载？");
                                    flowTipsDialog.setBtn1Text("稍后使用WiFi网络");
                                    flowTipsDialog.setBtn2Text("继续下载");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(flowTipsDialog);
                                    C19552811Vb.LJII("download_block", false, map, new String[0]);
                                    return;
                                }
                            }
                        }
                    } else if (jSONObjectOptJSONObject != null && (strOptString3 = jSONObjectOptJSONObject.optString("download_url")) != null) {
                        strDecode = URLDecoder.decode(strOptString3, "utf-8");
                        Intrinsics.checkNotNull(strDecode);
                        if (!StringsKt__StringsKt.contains$default((CharSequence) strDecode, (CharSequence) "passport", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) strDecode, (CharSequence) "account", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) strDecode, (CharSequence) "user/info", false, 2, (Object) null)) {
                            if (((asInt != 0 || asInt == 5 || asInt == 2 || asInt == 7) && NetworkUtils.LIZJ(context)) || asBoolean) {
                                final C11PJ r22 = new C11PL() { // from class: X.11PJ
                                    @Override // X.C11PL
                                    public final void onContinue() throws JSONException {
                                        r6.onContinue();
                                        jSONObject.put("only_wifi", false);
                                        Lazy lazy2 = GameResDownloader.LIZ;
                                        ((C11PN) GameResDownloader.LIZ.getValue()).LIZJ(context, jSONObjectLIZ);
                                    }

                                    @Override // X.C11PL
                                    public final void LIZ() throws JSONException {
                                        r6.LIZ();
                                        jSONObject.put("only_wifi", true);
                                        Lazy lazy2 = GameResDownloader.LIZ;
                                        ((C11PN) GameResDownloader.LIZ.getValue()).LIZJ(context, jSONObjectLIZ);
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                        if (C11PK.LIZ()) {
                                            C11P0.LIZ(4, "pre_fail_start", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                        } else {
                                            GameCenterBase.LJIIIIZZ().getClass();
                                            C11P1.LIZ(4, "pre_fail_start", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                        }
                                    }

                                    @Override // X.C11PL
                                    public final void onError(Integer num, String str) {
                                        r6.onError(num, str);
                                    }
                                };
                                final FlowTipsDialog flowTipsDialog2 = new FlowTipsDialog(context, new C07R4() { // from class: X.11PO
                                    @Override // X.C07R4
                                    public final void LIZ() {
                                        r22.LIZ();
                                    }

                                    @Override // X.C07R4
                                    public final void onContinue() {
                                        r22.onContinue();
                                    }
                                });
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(flowTipsDialog2, new DialogInterface.OnDismissListener() { // from class: X.11fA
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        Map<String, String> map2 = null;
                                        if (flowTipsDialog2.getHasClickContinue()) {
                                            Map<String, String> map3 = map;
                                            if (map3 != null) {
                                                map3.put("click_position", "download_now");
                                                map2 = map3;
                                            }
                                            C19552811Vb.LJII("download_block_pop_click", false, map2, new String[0]);
                                            return;
                                        }
                                        if (flowTipsDialog2.getHasClickWait()) {
                                            Map<String, String> map4 = map;
                                            if (map4 != null) {
                                                map4.put("click_position", "wait_wifi");
                                                map2 = map4;
                                            }
                                            C19552811Vb.LJII("download_block_pop_click", false, map2, new String[0]);
                                            return;
                                        }
                                        r22.onContinue();
                                        Map<String, String> map5 = map;
                                        if (map5 != null) {
                                            map5.put("click_position", "no_action");
                                            map2 = map5;
                                        }
                                        C19552811Vb.LJII("download_block_pop_click", false, map2, new String[0]);
                                    }
                                });
                                flowTipsDialog2.setContent("当前处于移动网络环境，下载资源包需要使用4G流量，请确认是否在当前环境完成下载？");
                                flowTipsDialog2.setBtn1Text("稍后使用WiFi网络");
                                flowTipsDialog2.setBtn2Text("继续下载");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(flowTipsDialog2);
                                C19552811Vb.LJII("download_block", false, map, new String[0]);
                                return;
                            }
                            r6.onContinue();
                            ((C11PN) GameResDownloader.LIZ.getValue()).LIZJ(context, jSONObjectLIZ);
                            return;
                        }
                    }
                }
            }
            r6.onError(-1, "url 或者 path 不合法");
            return;
        }
        callback.onError(1001, null);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLLLLLLZIL(int i, String eventName, Map<String, String> params, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        GamePromoteMonitorLinkHandler.LIZ(i, eventName, params, z);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void P(Context context, int i, String from, C19644811ml c19644811ml) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (context == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PlayerRankSettingDyDialog(context, i, from, c19644811ml));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void c(Context context, String str, Bundle bundle, IGameCloudGameStatusListener iGameCloudGameStatusListener) {
        GameCPLogger.LIZJ("GameCPService", "openCloudGame");
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService != null) {
            iGameCpCloudGameService.openCloudGame(context, str, bundle, iGameCloudGameStatusListener, null, null);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void d(Context context, String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        C19605811gT.LIZIZ(context, roomId, uniqueKey, source);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void handleACRestore(JSONObject jSONObject, String str, String str2, IAirCompressInterceptCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C11RP c11rp = new C11RP(0);
        c11rp.LJFF = jSONObject;
        c11rp.LIZJ = str;
        c11rp.LJI = str2;
        AirCompressManager.LIZ.LJIIZILJ(7, c11rp, callback);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLZL(long j, String label, String refer, JSONObject adExtraData) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        if (label.length() > 0) {
            C19552811Vb.LJFF(label, refer, Long.valueOf(j), adExtraData, Intrinsics.areEqual(label, "click"));
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final AnnieXLynxView W(Context context, String schema, Map map, final Function2 function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
        if (interfaceC19641011m9 != null) {
            return interfaceC19641011m9.createAnnieXLynxView(context, schema, map, null, null, null, null, new AbstractC2323601Fqd() { // from class: X.11o2
                @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                    IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.TRUE, "success");
                    }
                }

                @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                    IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        Boolean bool = Boolean.FALSE;
                        if (str == null) {
                            str = "failed";
                        }
                        function22.invoke(bool, str);
                    }
                }
            });
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLZILL(Context context, long j, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("端智能预测模型初始化：");
        sb.append(uniqueKey);
        sb.append('-');
        sb.append(source);
        C1EWE.LIZIZ(4, "game-promote", StringBuilderCache.release(sb));
        if (C19598611fJ.LIZ.getValue().booleanValue()) {
            return;
        }
        if (this.a == null) {
            this.a = new AiDownloadPredictor(context, j, uniqueKey, source);
        }
        AiDownloadPredictor aiDownloadPredictor = this.a;
        if (aiDownloadPredictor != null) {
            aiDownloadPredictor.LJI();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final GamePromoteCardV2 n(Context context, String roomID, String uniqueKey, String source) {
        Window window;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
        FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), FMPMonitorTracker.LJI, "custom_fetch_begin");
        FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), FMPMonitorTracker.LJI, "ui_begin", "ui_duration", false);
        GamePromoteCardV2 gamePromoteCardV2 = new GamePromoteCardV2(context, roomID, uniqueKey, source);
        FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), FMPMonitorTracker.LJI, "ui_begin");
        Activity topActivity = HostProxy.getHostService().getHostAppService().getTopActivity();
        if (topActivity != null && (window = topActivity.getWindow()) != null) {
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV != null && !interfaceC19606011gV.isCardFromEnter(roomID, uniqueKey, source)) {
                fMPMonitorTracker.LJIILLIIL(FMPMonitorTracker.LJI, "im_card");
                return gamePromoteCardV2;
            }
            FMPMonitorTracker.LJIILJJIL(FMPMonitorTracker.LJI, "explain_card");
            String str = FMPMonitorTracker.LJI;
            View view = gamePromoteCardV2.f;
            Intrinsics.checkNotNull(view);
            C19611311hM.LIZ(new FmpCalculator(str, "explain_card", view, window, new FmpCalculator.FmpCallback() { // from class: X.11r9
                @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                public final boolean canStartCalculate() {
                    return FmpCalculator.FmpCallback.DefaultImpls.canStartCalculate(this);
                }

                @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                public final boolean isViewValid(View view2) {
                    return FmpCalculator.FmpCallback.DefaultImpls.isViewValid(this, view2);
                }

                @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                public final void onFmpResult(FmpCalculator.FmpCallback.Type type, long j, long j2, FmpCalculator.FmpCallback.Metrics metrics) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(metrics, "metrics");
                    FMPMonitorTracker fMPMonitorTracker2 = FMPMonitorTracker.LIZ;
                    FMPMonitorTracker.LJIILIIL(j, FMPMonitorTracker.LJI, "explain_card", type.name());
                    fMPMonitorTracker2.LJIILLIIL(FMPMonitorTracker.LJI, "success");
                }

                @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                    FmpCalculator.FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                }
            }, 0L, 0, 0.0f, 0L, false, 0, false, 4064, null));
            return gamePromoteCardV2;
        }
        fMPMonitorTracker.LJIILLIIL(FMPMonitorTracker.LJI, "window_is_null");
        return gamePromoteCardV2;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void LLZZZIL(Context context, GameRelatePackageSource source, String str, List<String> list, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(source, "source");
        GameRelatedPkgInfoUtils.LIZIZ(context, source, str, list, map);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void openLiveMiniPlay(Context ctx, String schema, Map<String, ? extends Object> meta, Function0<Unit> suc, Function0<Unit> failCheck) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(suc, "suc");
        Intrinsics.checkNotNullParameter(failCheck, "failCheck");
        MiniGamePlayLauncher.LIZLLL(ctx, schema, meta, suc, failCheck);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.0WQa] */
    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void v(Context context, int i, List sourceImageList, List list, final Function3 function3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceImageList, "sourceImageList");
        C1HDT.LIZ(C1HDT.LIZ, context, i, sourceImageList.size(), sourceImageList, list, null, new InterfaceC2358371HDk() { // from class: X.0WQa
            @Override // X.InterfaceC2358371HDk
            public final void LIZ(C1HDQ c1hdq, AlertDialog alertDialog) {
                Function3<String, Object, View, Unit> function32 = function3;
                if (function32 != null) {
                    function32.invoke("dismiss", alertDialog, c1hdq);
                }
            }

            @Override // X.InterfaceC2358371HDk
            public final void LIZIZ(C1HDQ c1hdq, AlertDialog alertDialog) {
                Function3<String, Object, View, Unit> function32 = function3;
                if (function32 != null) {
                    function32.invoke("show", alertDialog, c1hdq);
                }
            }
        }, 7648);
    }

    public static void LIZ(String str, String str2, List list, Integer num, Map map) {
        JSONObject jSONObject;
        try {
            String str3 = (String) ((LinkedHashMap) map).get(str);
            if (str3 != null && str3.length() > 0) {
                jSONObject = new JSONObject(str3);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("is_install_package", str2);
            if (list != null && (!list.isEmpty())) {
                jSONObject.put(Constants.PACKAGE_NAME, list.toString());
            }
            if (num != null) {
                jSONObject.put("is_douyin_asset", num.toString());
            }
            map.put(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam12", "injp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void D(Context context, long j, String uniqueKey, String source, boolean z) {
        InterfaceC19641011m9 interfaceC19641011m9;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        int iLJ = C19598911fM.LIZ.getValue().LJ();
        if (iLJ != 1) {
            if (iLJ == 2 && z && (interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class)) != null) {
                interfaceC19641011m9.preloadHybridCard(context, j, uniqueKey, source);
                return;
            }
            return;
        }
        InterfaceC19641011m9 interfaceC19641011m92 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
        if (interfaceC19641011m92 == null) {
            return;
        }
        interfaceC19641011m92.preloadHybridCard(context, j, uniqueKey, source);
    }

    /* JADX WARN: Type inference failed for: r15v0, types: [X.11hd] */
    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void c0(Context ctx, String gameId, String enterFrom, JSONObject jSONObject, final C12ZJ listener) throws JSONException, NumberFormatException {
        String ownerUserId;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(listener, "listener");
        int iOptInt = jSONObject.optInt("reserve_type", 1);
        int iOptInt2 = jSONObject.optInt(Scene.SCENE_SERVICE, 1);
        String strOptString = jSONObject.optString("reserve_version_num");
        String str = "";
        if (strOptString == null) {
            strOptString = "";
        }
        String strOptString2 = jSONObject.optString("is_rsvp");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        String strOptString3 = jSONObject.optString("promote_instance_id");
        if (strOptString3 != null) {
            str = strOptString3;
        }
        boolean zOptBoolean = jSONObject.optBoolean("use_param_passing");
        boolean zOptBoolean2 = jSONObject.optBoolean("need_show_cancel_alert");
        String strOptString4 = jSONObject.optString("promoter_id");
        String str2 = "0";
        if (strOptString4 == null) {
            strOptString4 = "0";
        }
        if ("0".equals(strOptString4)) {
            Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
            if (roomLIZJ != null && (ownerUserId = roomLIZJ.getOwnerUserId()) != null) {
                str2 = ownerUserId;
            }
        } else {
            str2 = strOptString4;
        }
        AudienceOrderEffect.Companion.LIZJ(ctx, gameId, str2, enterFrom, iOptInt, strOptString, strOptString2, iOptInt2, str, zOptBoolean, zOptBoolean2, new InterfaceC19612711ha() { // from class: X.11hd
            @Override // X.InterfaceC19612711ha
            public final void LIZJ() {
            }

            @Override // X.InterfaceC19612711ha
            public final void onSuccess(JSONObject jSONObject2) {
                listener.onSuccess();
            }

            @Override // X.InterfaceC19612711ha
            public final void LIZ(Throwable throwable) throws JSONException {
                String message;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                if (throwable.getMessage() != null && (message = throwable.getMessage()) != null && message.equals(C826900WPd.LJIIJ(R.string.__res_0x7f113466))) {
                    listener.onFail(String.valueOf(throwable.getMessage()));
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("error_reason", "server error");
                String strLIZLLL = C19713611xr.LIZLLL(throwable);
                if (strLIZLLL == null) {
                    strLIZLLL = C826900WPd.LJIIJ(R.string.__res_0x7f1135d0);
                }
                jSONObject2.put("error_toast", strLIZLLL);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                listener.onFail(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        });
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void onRoomEnter(final Context context, long j, String str, String uniqueKey, String source) throws JSONException {
        InterfaceC19641011m9 interfaceC19641011m9;
        C0AED promoteGame;
        String str2;
        InterfaceC19606011gV interfaceC19606011gV;
        Integer value;
        Room roomLIZJ;
        Long hasGamePromote;
        final int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room enter, roomid:");
        sb.append(j);
        GameCPLogger.LIZJ("GameCPService", StringBuilderCache.release(sb));
        C1478570oTE.LIZ().LIZIZ(new C19600011fX(j));
        InterfaceC19641011m9 interfaceC19641011m92 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
        if (interfaceC19641011m92 != null) {
            interfaceC19641011m92.initAnnieX(context, null);
        }
        InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV2 != null) {
            interfaceC19606011gV2.onRoomEnter(context, j, str, uniqueKey, source);
        }
        Lambda lambda = GamePromoteManager.LIZ;
        if (!GameCpTargetUtils.isDylite() && (((value = new SettingKey<Integer>() { // from class: X.0wbY
        }.getValue()) == null || value.intValue() != 0) && (roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ()) != null && (hasGamePromote = roomLIZJ.getHasGamePromote()) != null && hasGamePromote.longValue() == 1 && (i = C826890WPc.LIZIZ().getInt("live.pref.SHOW_PLAYER_RANK_SETTING_TIPS_COUNT", 0)) < 3)) {
            long j2 = C826890WPc.LIZIZ().getLong("live.pref.SHOW_PLAYER_RANK_SETTING_DIALOG", -1L);
            if (j2 == -1 || System.currentTimeMillis() - j2 >= 86400000) {
                C19540711Qk.LIZ.LJ(context, "installed", new C11N9() { // from class: X.11fC
                    @Override // X.C11N9
                    public final void LIZ(JSONObject jSONObject) {
                    }

                    @Override // X.C11N9
                    public final void LIZIZ(List<C19545211Sd> downloadList) {
                        IGameCPService iGameCPService;
                        Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                        if ((!downloadList.isEmpty()) && (iGameCPService = GamePromoteManager.LIZJ) != null) {
                            final Context context2 = context;
                            final int i2 = i;
                            iGameCPService.LLZZZZ("live_download", new C0WPI() { // from class: X.11fB
                                @Override // X.C0WPI
                                public final void LIZ(boolean z) {
                                }

                                @Override // X.C0WPI
                                public final void onStatusChanged(int i3) {
                                    if (i3 == 1) {
                                        IGameCPService iGameCPService2 = GamePromoteManager.LIZJ;
                                        if (iGameCPService2 != null) {
                                            iGameCPService2.H(context2, "live_download", null);
                                        }
                                        C826890WPc.LIZ().putLong("live.pref.SHOW_PLAYER_RANK_SETTING_DIALOG", System.currentTimeMillis()).apply();
                                        C826890WPc.LIZ().putInt("live.pref.SHOW_PLAYER_RANK_SETTING_TIPS_COUNT", i2 + 1).apply();
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }
        C11SZ c11sz = C11SZ.LIZ;
        if (c11sz.getValue().LIZIZ()) {
            GamePromoteManager.LIZLLL = Observable.just("").delay(c11sz.getValue().LIZJ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(75), 4));
        }
        I(j, uniqueKey, source);
        GameCPLogger.LIZJ("CardLoadOpt", "GameCPService initToolbarData");
        if (C929920aCJ.LIZ.getValue().LIZIZ() && (interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class)) != null) {
            interfaceC19606011gV.checkIntroduceStatus(String.valueOf(j), uniqueKey, source);
        }
        this.d.put(Long.valueOf(j), new CompositeDisposable());
        Disposable disposable = (Disposable) C183P.LIZ(AFLambdaS337S0000000_39.get$arr$(13)).getSecond();
        CompositeDisposable compositeDisposable = (CompositeDisposable) ((LinkedHashMap) this.d).get(Long.valueOf(j));
        if (compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
        if (this.c == null) {
            this.c = new C19599311fQ();
        }
        C19599311fQ c19599311fQ = this.c;
        if (c19599311fQ != null) {
            c19599311fQ.LIZ = SystemClock.elapsedRealtime();
        }
        Disposable disposable2 = (Disposable) C183P.LIZ(new ALambdaS14S1000100_39(j, str, 1)).getSecond();
        CompositeDisposable compositeDisposable2 = (CompositeDisposable) ((LinkedHashMap) this.d).get(Long.valueOf(j));
        if (compositeDisposable2 != null) {
            compositeDisposable2.add(disposable2);
        }
        InterfaceC19606011gV interfaceC19606011gV3 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV3 != null && (promoteGame = interfaceC19606011gV3.getPromoteGame()) != null && (str2 = promoteGame.c) != null) {
            boolean z = C19597111f4.LIZ;
            String strValueOf = String.valueOf(j);
            if (C19597111f4.LIZ && strValueOf != null && strValueOf.length() != 0 && str2.length() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strValueOf);
                sb2.append('_');
                sb2.append(str2);
                C19597611f9 c19597611f9LIZIZ = C19597111f4.LIZIZ(StringBuilderCache.release(sb2));
                c19597611f9LIZIZ.LJ = true;
                c19597611f9LIZIZ.LJFF = SystemClock.elapsedRealtime();
                C19597111f4.LIZJ.put(strValueOf, str2);
            }
            DisasterRecoveryManager disasterRecoveryManager = DisasterRecoveryManager.LIZ;
            String.valueOf(j);
            DisasterRecoveryManager.LJI = true;
            C11TE.LIZ(str2, promoteGame.p, "");
        }
        if (C19598911fM.LIZ.getValue().LJ() == 0 && (interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class)) != null) {
            interfaceC19641011m9.preloadHybridCard(context, j, uniqueKey, source);
        }
        FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
        String str3 = FMPMonitorTracker.LJI;
        if (UtilsKt.LIZIZ(str3) && !Intrinsics.areEqual(str3, "empty_track_id") && str3 != null) {
            fMPMonitorTracker.LJIILLIIL(str3, "exit_early");
        }
        String strLJIILL = FMPMonitorTracker.LJIILL("dygame_tech_perf_explain_card_page_load", null, HostProxy.getHostService().getLiveService().getTimeStamp("enter_room", "start") + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis()), 2);
        Intrinsics.checkNotNullParameter(strLJIILL, "<set-?>");
        FMPMonitorTracker.LJI = strLJIILL;
        FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), strLJIILL, "custom_fetch_begin", "custom_fetch_duration", true);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void B(Context context, String gameId, String gameName, String enterFrom, JSONObject jSONObject, final IGameOrderResultCallback callback) {
        String strOptString;
        String ownerUserId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject2 = new JSONObject();
        int iOptInt = 1;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("reserve_type", 1);
        }
        if (jSONObject == null || (strOptString = jSONObject.optString("reserve_version_num")) == null) {
            strOptString = "";
        }
        C19545011Sb c19545011Sb = new C19545011Sb("", gameId, gameName, jSONObject2, null, null, null, iOptInt, strOptString, null, 1264);
        C19612511hY c19612511hY = new C19612511hY(enterFrom, 0, "", false);
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ == null || (ownerUserId = roomLIZJ.getOwnerUserId()) == null) {
            ownerUserId = "0";
        }
        AudienceOrderEffect.i.LJII(context, ownerUserId, c19545011Sb, c19612511hY, jSONObject, new InterfaceC19612711ha() { // from class: X.11hc
            @Override // X.InterfaceC19612711ha
            public final void LIZJ() {
            }

            @Override // X.InterfaceC19612711ha
            public final void onSuccess(JSONObject jSONObject3) {
                callback.onSuccess(jSONObject3);
            }

            @Override // X.InterfaceC19612711ha
            public final void LIZ(Throwable throwable) throws JSONException {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("error_reason", "server error");
                jSONObject3.put("error_code", C19713611xr.LIZ(throwable));
                String strLIZLLL = C19713611xr.LIZLLL(throwable);
                if (strLIZLLL == null) {
                    strLIZLLL = C826900WPd.LJIIJ(R.string.__res_0x7f1135c6);
                }
                jSONObject3.put("error_toast", strLIZLLL);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                callback.onFail(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        });
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCPService
    public final void V(int i, long j, String eventName, String failEventName, Map extraLog, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(failEventName, "failEventName");
        Intrinsics.checkNotNullParameter(extraLog, "extraLog");
        if (!z) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((HashMap) extraLog).entrySet()) {
                try {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.com.mon.liv90", "matj", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            IHostMonitorService hostMonitorService = HostProxy.getHostService().getHostMonitorService();
            if (hostMonitorService != null) {
                hostMonitorService.LLD(failEventName, jSONObject);
            }
        }
        C19598111fE c19598111fE = new C19598111fE(eventName);
        c19598111fE.LJFF = true;
        if (c19598111fE.LIZLLL == null) {
            c19598111fE.LIZLLL = new JSONObject();
        }
        try {
            c19598111fE.LIZLLL.put("latency", j);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.com.mon.liv78", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (c19598111fE.LIZJ == null) {
            c19598111fE.LIZJ = new JSONObject();
        }
        try {
            c19598111fE.LIZJ.put("status_code", i);
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.com.mon.liv78", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
        c19598111fE.LJ = new JSONObject(extraLog);
        c19598111fE.LIZ().LIZ();
    }
}
