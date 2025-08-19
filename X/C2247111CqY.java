package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bytedance.io.BdFile;
import bytedance.io.exception.IllegalPathException;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.IComponent;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.business.cert.AwemeTwiceVerifyServiceImpl;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.experiment.AwemeNoticeIssueFixSetting;
import com.ss.android.ugc.aweme.experiment.FrescoInitOpt;
import com.ss.android.ugc.aweme.experiment.IMDiskCacheOpt;
import com.ss.android.ugc.aweme.experiment.ImFrescoDiskCacheOptimizeExp;
import com.ss.android.ugc.aweme.experiment.ImFrescoEncryptDiskExperiment;
import com.ss.android.ugc.aweme.experiment.ImFrescoPrivateCacheSetting;
import com.ss.android.ugc.aweme.experiment.ImHighFrequencyFrescoCacheExperiment;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.im.IMPushTimeController;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2Delegate;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.ab.NoticeABService;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.services.NoticeABServiceImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.update.SettingHelper;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import io.reactivex.Single;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.1CqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247111CqY implements IIMMainProxy {
    public C1867560yad LIZ;
    public final IMPushTimeController LIZIZ = new IMPushTimeController();
    public final List<InterfaceC2247141Cqb> LIZJ = new CopyOnWriteArrayList();

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final int getMainTheme() {
        return R.style.__res_0x7f12055f;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final InterfaceC1866230yYU getLiveProxy() {
        return new C2246721Cpv();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final InterfaceC1866240yYV getPublishNoticeProxy() {
        return new C2245961Coh();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final IIMXRtcProxy getXrtcProxy() {
        return IMXRtcProxyImpl.LJJJLZIJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final boolean isStorageSpaceSensitiveUser() {
        C1894210zHc c1894210zHc = IMDiskCacheOpt.LIZ;
        return IMDiskCacheOpt.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void connectWS() {
        C1D5T.LIZ("IMProxyImpl", true);
        MonitorUtils.monitorStatusRate("aweme_long_connection_progress", 7, null);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yad] */
    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final DmtSameLogicProxy getDmtSameLogicProxy() {
        if (this.LIZ == null) {
            this.LIZ = new DmtSameLogicProxy() { // from class: X.0yad
                public final NoticeABService LIZ = NoticeABServiceImpl.createNoticeABServicebyMonsterPlugin(false);

                public static int LIZ() {
                    if (C1867440yaR.LIZ()) {
                        Pair pairLJI = C1862000yRf.LJI();
                        for (Map.Entry entry : ((Map) pairLJI.getFirst()).entrySet()) {
                            NoticeManager.LJIIJ(((Number) entry.getKey()).intValue(), ((Number) entry.getValue()).intValue(), false);
                        }
                        List<Integer> imList = CollectionsKt___CollectionsKt.toList(((Map) pairLJI.getFirst()).keySet());
                        Lazy lazy = NoticeManager.LIZ;
                        Intrinsics.checkNotNullParameter(imList, "imList");
                        NoticeManager.LIZJ().updateImUnreadGroupType(imList, true);
                        return ((Number) pairLJI.getSecond()).intValue();
                    }
                    return -1;
                }

                @Override // com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy
                public final void postStrangerDot(int i) {
                    NoticeManager.LJIIJ(11, i, true);
                    NoticeManager.LJIIJ(998, i, true);
                    IMLog2.INSTANCE.getDelegate().logPostUnread(11, i, "postStrangerDot");
                    EventBusWrapper.post(new NotificationIndicator("DmtSameLogicProxyImpl_postStrangerDot", 11, i));
                }

                @Override // com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy
                public final void strangerMarkRead(String scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("strangerMarkRead ");
                    sb.append(scene);
                    delegate.logPostUnread(11, -1, StringBuilderCache.release(sb));
                    EventBusWrapper.post(new NotificationIndicator("DmtSameLogicProxyImpl_strangerMarkRead", 11, -1));
                }

                @Override // com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy
                public final void postUnreadCount(int i, String scene, TraceLog traceLog) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(traceLog, "traceLog");
                    int iLIZ = LIZ();
                    if (!C1867440yaR.LIZ()) {
                        iLIZ = i;
                    }
                    NoticeManager.LJIIJ(99, iLIZ, true);
                    IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("postUnreadCount ");
                    sb.append(scene);
                    delegate.logPostUnread(99, iLIZ, StringBuilderCache.release(sb));
                    if (AwemeNoticeIssueFixSetting.LIZIZ()) {
                        EventBusWrapper.post(new NotificationIndicator("DmtSameLogicProxyImpl_postUnreadCount1", 99, iLIZ, 99, Long.valueOf(traceLog.LIZ)));
                    } else {
                        EventBusWrapper.post(new NotificationIndicator("DmtSameLogicProxyImpl_postUnreadCount2", 99, iLIZ));
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy
                public final void postUnreadDot(int i, String scene, TraceLog traceLog) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(traceLog, "traceLog");
                    NoticeManager.LJIIJ(101, i, true);
                    IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("postUnreadDot ");
                    sb.append(scene);
                    delegate.logPostUnread(101, i, StringBuilderCache.release(sb));
                    if (AwemeNoticeIssueFixSetting.LIZIZ()) {
                        EventBusWrapper.post(new NotificationIndicator("DmtSameLogicProxyImpl_postUnreadDot1", 101, i, 101, Long.valueOf(traceLog.LIZ)));
                    } else {
                        EventBusWrapper.post(new NotificationIndicator("DmtSameLogicProxyImpl_postUnreadDot2", 101, i));
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy
                public final void postAllUnreadCount(int i, int i2, int i3, TraceLog traceLog) {
                    Intrinsics.checkNotNullParameter(traceLog, "traceLog");
                    IMLog2.LJIIJ(IMModuleTag.UNREAD, "DmtSameLogicProxyImpl_postAllUnreadCount", MapsKt__MapsKt.mapOf(TuplesKt.to("opId", Long.valueOf(traceLog.LIZ)), TuplesKt.to("msgCount_99", String.valueOf(i)), TuplesKt.to("msgDot_101", String.valueOf(i2)), TuplesKt.to("strangerUnReadDot_11", String.valueOf(i3)), TuplesKt.to(Scene.SCENE_SERVICE, "postAllUnreadCount")));
                    int iLIZ = LIZ();
                    if (!C1867440yaR.LIZ()) {
                        iLIZ = i;
                    }
                    NoticeManager.LJIIJ(99, iLIZ, true);
                    NoticeManager.LJIIJ(101, i2, true);
                    NoticeManager.LJIIJ(11, i3, true);
                    NoticeManager.LJIIJ(998, i3, true);
                    if (AwemeNoticeIssueFixSetting.LIZIZ()) {
                        EventBusWrapper.post(new NotificationIndicator("DmtSameLogicProxyImpl_postAllUnreadCount4", 99, iLIZ, 99, Long.valueOf(traceLog.LIZ)));
                        EventBusWrapper.post(new NotificationIndicator("DmtSameLogicProxyImpl_postAllUnreadCount5", 101, i2, 101, Long.valueOf(traceLog.LIZ)));
                    } else {
                        EventBusWrapper.post(new NotificationIndicator("DmtSameLogicProxyImpl_postAllUnreadCount1", 99, iLIZ));
                        EventBusWrapper.post(new NotificationIndicator("DmtSameLogicProxyImpl_postAllUnreadCount2", 101, i2));
                    }
                    EventBusWrapper.post(new NotificationIndicator("DmtSameLogicProxyImpl_postAllUnreadCount3", 11, i3));
                }
            };
        }
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final C1866260yYX getIMSetting() {
        return AbstractC2248521Csp.getInstance().getImSetting();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final int getXPlanStyle() {
        return ABManager.getInstance().getIntValue(true, "im_x_display_style", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final boolean imDiskCacheOptEnable() {
        return IMDiskCacheOpt.LIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final boolean useImHighFrequencyFrescoCache() {
        return ((Boolean) ImHighFrequencyFrescoCacheExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final boolean userFrescoImEncryptCache() {
        return ((Boolean) ImFrescoEncryptDiskExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final boolean userFrescoImPrivateCache() {
        return ((Boolean) ImFrescoPrivateCacheSetting.LIZ.getValue()).booleanValue();
    }

    public C2247111CqY() {
        HomepageComplexServiceImpl.LIZ().LJIILJJIL(new InterfaceC1277160jEN() { // from class: X.1CqZ
            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZJ).iterator();
                while (it.hasNext()) {
                    InterfaceC2247141Cqb interfaceC2247141Cqb = (InterfaceC2247141Cqb) it.next();
                    if (interfaceC2247141Cqb != null) {
                        interfaceC2247141Cqb.onAppEnterBackGround();
                    }
                }
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZJ).iterator();
                while (it.hasNext()) {
                    InterfaceC2247141Cqb interfaceC2247141Cqb = (InterfaceC2247141Cqb) it.next();
                    if (interfaceC2247141Cqb != null) {
                        interfaceC2247141Cqb.onAppEnterForeground();
                    }
                }
            }

            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZJ).iterator();
                while (it.hasNext()) {
                    InterfaceC2247141Cqb interfaceC2247141Cqb = (InterfaceC2247141Cqb) it.next();
                    if (interfaceC2247141Cqb != null) {
                        interfaceC2247141Cqb.onMainActivityResumed();
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final C1746130vQm userFrescoImCache() {
        C1893980zHF c1893980zHF = (C1893980zHF) ImFrescoDiskCacheOptimizeExp.LIZIZ.getValue();
        return new C1746130vQm(c1893980zHF.LIZ(), c1893980zHF.LIZIZ(), c1893980zHF.LIZLLL(), c1893980zHF.LJ());
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final boolean isInMainFeed() {
        Activity currentActivity = NotificationManager.LIZ().getCurrentActivity();
        if (currentActivity != null && MainActivityTabServiceImpl.LJI().LIZLLL(currentActivity) && (((MainActivity) currentActivity).getCurFragment() instanceof InterfaceC2209291BSa) && (currentActivity instanceof FragmentActivity)) {
            IMFPageAbility.LLZ.getClass();
            return IMFPageAbility.Companion.LIZ((FragmentActivity) currentActivity) instanceof C20234413zf;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final String getInnerPushEnterFrom() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof MainActivity)) {
            return "others";
        }
        Fragment curFragment = ((MainActivity) currentActivity).getCurFragment();
        if ((curFragment instanceof InterfaceC2209291BSa) && (currentActivity instanceof FragmentActivity)) {
            IMFPageAbility.LLZ.getClass();
            Fragment fragmentLIZ = IMFPageAbility.Companion.LIZ((FragmentActivity) currentActivity);
            if (fragmentLIZ instanceof C20234413zf) {
                return "homepage_hot";
            }
            if (C2397141Ilx.LIZIZ.LJJLIIIJILLIZJL().LIZ(fragmentLIZ)) {
                return "homepage_follow";
            }
            if (fragmentLIZ instanceof C1BXO) {
                return "homepage_familiar";
            }
            if (!(curFragment instanceof C1012870cM6) && !(curFragment instanceof NearByFullScreenFragment)) {
                return "others";
            }
            return "homepage_fresh";
        }
        if (curFragment instanceof C1BXO) {
            return "homepage_familiar";
        }
        if (!(curFragment instanceof C1012870cM6) && !(curFragment instanceof NearByFullScreenFragment)) {
            return "others";
        }
        return "homepage_fresh";
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void updateStorageInfo() {
        C1894210zHc c1894210zHc = IMDiskCacheOpt.LIZ;
        Keva repo = Keva.getRepo("im_disk_cache_opt_sp");
        if (System.currentTimeMillis() - repo.getLong("storageInfoLastSaveTime", 0L) >= IMDiskCacheOpt.LIZ().LIZIZ() * 1000) {
            C468520IIt c468520IItLJIILJJIL = DeviceInfo.LJIILJJIL(C1740710vI2.LIZJ());
            repo.storeLong("appStorageSize", c468520IItLJIILJJIL.LJ);
            repo.storeLong("availableInternalSize", c468520IItLJIILJJIL.LIZJ);
            repo.storeLong("storageInfoLastSaveTime", System.currentTimeMillis());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final String getImPictureChannelPath(String str) {
        return GeckoUtils.getChannelPath(C1532150pre.LJ.LIZ(), str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void saveShareCommandToSp(String str) {
        ShareProxyService.extService().markLocalCommand(AppContextManager.INSTANCE.getApplicationContext(), str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void unregisterAppStateCallback(InterfaceC2247141Cqb interfaceC2247141Cqb) {
        synchronized (this) {
            ((CopyOnWriteArrayList) this.LIZJ).remove(interfaceC2247141Cqb);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void updateApk(Context context) {
        if (context instanceof IComponent) {
            new SettingHelper(context, (IComponent) context).LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final String getSecretKey(String str) {
        if (str != null && str.contains("%%secretKey=")) {
            return str.substring(str.lastIndexOf("=") + 1);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void registerAppStateCallback(InterfaceC2247141Cqb interfaceC2247141Cqb) {
        synchronized (this) {
            if (interfaceC2247141Cqb != null) {
                if (!this.LIZJ.contains(interfaceC2247141Cqb)) {
                    this.LIZJ.add(interfaceC2247141Cqb);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void logIMShareHeadShow(Map<String, String> map) {
        String curProcessName = ToolUtils.getCurProcessName(AppContextManager.INSTANCE.getApplicationContext());
        if (!TextUtils.isEmpty(curProcessName) && (curProcessName.contains(":miniapp") || curProcessName.contains(":minigame"))) {
            MiniAppServiceProxy.inst().getService().remoteMobV3("im_share_head_show", null);
        } else {
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService().getClass();
            C1866710yZG.LJFF("im_share_head_show", map);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void publishComment(final C2246131Coy c2246131Coy) {
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (!(appMonitor.getCurrentActivity() instanceof FragmentActivity)) {
            return;
        }
        C1049900dJp c1049900dJp = new C1049900dJp();
        c1049900dJp.LIZ = c2246131Coy.LIZ;
        c1049900dJp.LJFF(c2246131Coy.LIZIZ);
        c1049900dJp.LIZJ(C1006140cBF.LJI());
        c1049900dJp.LIZIZ(C16EP.LIZ("inner_push_fast_reply"));
        C1049900dJp c1049900dJp2 = c1049900dJp;
        Integer num = c2246131Coy.LJI;
        if (num == null || num.intValue() == 1) {
            c1049900dJp2.LIZLLL(c2246131Coy.LJII);
        } else if (num.intValue() == 2) {
            c1049900dJp2.LIZLLL(c2246131Coy.LJIIIIZZ);
            c1049900dJp2.LJ(c2246131Coy.LJII);
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJJIJIIJIL((FragmentActivity) appMonitor.getCurrentActivity(), c1049900dJp2.LJI(), true, new InterfaceC1050410dKe() { // from class: X.12rN
            @Override // X.InterfaceC1050410dKe
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1050410dKe
            public final void LIZIZ() {
                Function0<Unit> function0 = c2246131Coy.LJIIIZ;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.InterfaceC1050410dKe
            public final void LIZ(Exception exc) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                DmtToast.makeNeutralToast(applicationContext, applicationContext.getString(R.string.__res_0x7f111649)).show();
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Long getFrescoCachePathExpiredTime(java.lang.String r7) {
        /*
            r6 = this;
            X.0zHc r0 = com.ss.android.ugc.aweme.experiment.IMDiskCacheOpt.LIZ
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.hashCode()
            r4 = 0
            r1 = 1
            switch(r0) {
                case -1492586076: goto L49;
                case -80377282: goto L40;
                case 162011104: goto L37;
                case 2014300942: goto L18;
                default: goto L11;
            }
        L11:
            r0 = -1
        L13:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
        L18:
            java.lang.String r0 = "im_high_frequency_fresco_cache"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L11
            X.0zH2 r3 = com.ss.android.ugc.aweme.experiment.IMDiskCacheOpt.LIZLLL
            if (r3 == 0) goto L11
            boolean r0 = r3.LIZJ()
            if (r0 != r1) goto L11
            long r1 = r3.LIZ()
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 <= 0) goto L11
            long r2 = r3.LIZ()
            goto L67
        L37:
            java.lang.String r0 = "im_private_fresco_cache"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L51
            goto L11
        L40:
            java.lang.String r0 = "im_encrypt_fresco_cache"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L51
            goto L11
        L49:
            java.lang.String r0 = "im_fresco_cache"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L11
        L51:
            X.0zH2 r3 = com.ss.android.ugc.aweme.experiment.IMDiskCacheOpt.LJ
            if (r3 == 0) goto L11
            boolean r0 = r3.LIZJ()
            if (r0 != r1) goto L11
            long r1 = r3.LIZ()
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 <= 0) goto L11
            long r2 = r3.LIZ()
        L67:
            float r1 = (float) r2
            r0 = 1148846080(0x447a0000, float:1000.0)
            float r1 = r1 * r0
            r0 = 1285868416(0x4ca4cb80, float:8.64E7)
            float r1 = r1 / r0
            long r0 = (long) r1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2247111CqY.getFrescoCachePathExpiredTime(java.lang.String):java.lang.Long");
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final String getIMFrescoCachePath(String str) {
        File fileLJI;
        File fileLJI2;
        ConcurrentHashSet concurrentHashSet = C1893840zH1.LIZ;
        if ("im_fresco_cache".equals(str)) {
            if (FrescoInitOpt.LIZ()) {
                fileLJI2 = C2231721CGh.LJII();
            } else {
                fileLJI2 = C2231721CGh.LJI();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileLJI2.getAbsolutePath());
            sb.append(File.separator);
            sb.append("im_fresco_cache");
            return StringBuilderCache.release(sb);
        }
        if ("im_private_fresco_cache".equals(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C2231721CGh.LJIIIIZZ().getAbsolutePath());
            sb2.append(File.separator);
            sb2.append("im_private_fresco_cache");
            return StringBuilderCache.release(sb2);
        }
        if ("im_encrypt_fresco_cache".equals(str)) {
            if (FrescoInitOpt.LIZ()) {
                fileLJI = C2231721CGh.LJII();
            } else {
                fileLJI = C2231721CGh.LJI();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(fileLJI.getAbsolutePath());
            sb3.append(File.separator);
            sb3.append("im_fresco_cache");
            return StringBuilderCache.release(sb3);
        }
        if ("im_high_frequency_fresco_cache".equals(str)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(C2231721CGh.LJIIIIZZ().getAbsolutePath());
            sb4.append(File.separator);
            sb4.append("im_high_frequency_fresco_cache");
            return StringBuilderCache.release(sb4);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair<java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme> getLastPageAweme(java.lang.String r7) {
        /*
            r6 = this;
            r5 = 0
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L8
            return r5
        L8:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE     // Catch: java.lang.Exception -> L78
            android.app.Activity r2 = r0.getCurrentActivity()     // Catch: java.lang.Exception -> L78
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getMainActivity()     // Catch: java.lang.Exception -> L78
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.service.TabChangeService r0 = com.ss.android.ugc.aweme.service.TabChangeServiceImpl.LIZJ()     // Catch: java.lang.Exception -> L78
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1     // Catch: java.lang.Exception -> L78
            X.1BQH r1 = r0.LIZ(r1)     // Catch: java.lang.Exception -> L78
            goto L22
        L21:
            r1 = r5
        L22:
            if (r1 != 0) goto L25
            return r5
        L25:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.main.IMainActivity     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L55
            androidx.fragment.app.Fragment r1 = r1.F3(r7)     // Catch: java.lang.Exception -> L78
            java.lang.String r0 = "HOME"
            boolean r0 = r0.equals(r7)     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L4a
            boolean r0 = r1 instanceof X.InterfaceC2209291BSa     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L3f
            X.1BSa r1 = (X.InterfaceC2209291BSa) r1     // Catch: java.lang.Exception -> L78
            X.1B2O r1 = r1.u2()     // Catch: java.lang.Exception -> L78
        L3f:
            boolean r0 = r1 instanceof X.C140Z     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L62
            X.140Z r1 = (X.C140Z) r1     // Catch: java.lang.Exception -> L78
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r1 = r1.HV()     // Catch: java.lang.Exception -> L78
            goto L63
        L4a:
            boolean r0 = r1 instanceof X.C140Z     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L62
            X.140Z r1 = (X.C140Z) r1     // Catch: java.lang.Exception -> L78
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r1 = r1.HV()     // Catch: java.lang.Exception -> L78
            goto L63
        L55:
            boolean r0 = r2 instanceof X.AnonymousClass1463     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L62
            X.1463 r2 = (X.AnonymousClass1463) r2     // Catch: java.lang.Exception -> L78
            X.07iN r1 = r2.LLIFFJFJJ()     // Catch: java.lang.Exception -> L78
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r1 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r1     // Catch: java.lang.Exception -> L78
            goto L63
        L62:
            r1 = r5
        L63:
            if (r1 != 0) goto L66
            return r5
        L66:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r1.getParam()     // Catch: java.lang.Exception -> L78
            java.lang.String r2 = r0.getEventType()     // Catch: java.lang.Exception -> L78
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r1.getCurrentAweme()     // Catch: java.lang.Exception -> L78
            android.util.Pair r0 = new android.util.Pair     // Catch: java.lang.Exception -> L78
            r0.<init>(r2, r1)     // Catch: java.lang.Exception -> L78
            return r0
        L78:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.imp5"
            java.lang.String r2 = "glaspagaw"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2247111CqY.getLastPageAweme(java.lang.String):android.util.Pair");
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final android.util.Pair<byte[], Integer> decrypt(byte[] bArr, String str) {
        return C0HP3.LIZ(bArr, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void jumpToDeepLink(Context context, String str) {
        C1558360qXv.LIZIZ(context, str, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void feedbackIm(String str, String str2) {
        FeedbackServiceProxy.INSTANCE.getFeedbackRuntimeBehaviorService().event(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void sendShareOverEvent(String str, int i) {
        EventBus.getDefault().post(new C0LHU(i));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final Single<String> startVerify(Activity activity, String str) {
        return AwemeTwiceVerifyServiceImpl.LIZJ().LIZIZ(activity, str, "im");
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void openLiveUrl(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(context, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
        intent.setData(Uri.parse(str));
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void shareToTargetChannel(Context context, String str) {
        TokenCert cert = TokenCert.with("bpea-im_open_third_party_share");
        InterfaceC1147480frD shareItem = ShareManager.inst().getShareItem(str);
        Intrinsics.checkNotNullParameter(cert, "cert");
        ShareAppJumpUtils.LIZ(shareItem, context, cert, true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void registerIMPushCallback(boolean z, Function0<Unit> function0) {
        IMPushTimeController iMPushTimeController;
        long j;
        if (function0 != null && (iMPushTimeController = this.LIZIZ) != null) {
            iMPushTimeController.LIZIZ = function0;
            Handler handler = (Handler) iMPushTimeController.LIZ.getValue();
            Runnable runnable = (Runnable) iMPushTimeController.LJFF.getValue();
            if (z) {
                j = 0;
            } else {
                j = 100;
            }
            handler.postDelayed(runnable, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void popCaptcha(Activity activity, int i, InterfaceC2247151Cqc interfaceC2247151Cqc) {
        final C2185551AYs c2185551AYs = (C2185551AYs) interfaceC2247151Cqc;
        SecApiImpl.LIZ().popCaptcha(activity, i, new C825810WKy() { // from class: X.1Cqa
            @Override // X.C825810WKy
            public final void onClose() {
                InterfaceC2247151Cqc interfaceC2247151Cqc2 = c2185551AYs;
                if (interfaceC2247151Cqc2 != null) {
                    interfaceC2247151Cqc2.onClose();
                }
            }

            @Override // X.C825810WKy
            public final void onResult(boolean z, int i2) {
                InterfaceC2247151Cqc interfaceC2247151Cqc2 = c2185551AYs;
                if (interfaceC2247151Cqc2 != null) {
                    interfaceC2247151Cqc2.onResult(z);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void openUrl(Context context, Uri uri, boolean z) {
        Intent intent = new Intent();
        intent.setData(uri);
        intent.putExtra("enter_from", "chat");
        intent.putExtra("hide_more", false);
        intent.putExtra("use_webview_title", false);
        AppBaseUtils.LIZJ(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public final void downloadPdf(Context context, String str, String str2) {
        EnterpriseServiceImpl.LJJJJLL().LJIL();
        try {
            C19589911du.LIZ(context, str, new BdFile("y+2T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJP3Ye36baTAhFJZS46vS").getAbsolutePath());
        } catch (IllegalPathException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.imp5", "dowpdf", "bytedance/io/exception/IllegalPathException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
