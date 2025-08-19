package X;

import Y.ACallableS73S0300000_50;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import com.ss.android.ugc.aweme.specact.legacy.FestivalSetting;
import com.ss.android.ugc.aweme.specact.legacy.IFestivalSetting;
import com.ss.android.ugc.aweme.specact.pendant.manager.NullPendantRemoveAB;
import com.ss.android.ugc.aweme.specact.pendant.manager.Reason;
import com.ss.android.ugc.aweme.specact.pendant.revert.PendantCrashDrillAb;
import com.ss.android.ugc.aweme.specact.pendant.revert.RevertMultiReplace;
import com.ss.android.ugc.aweme.specact.pendant.sync.PendantSyncData;
import com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1FQ0, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FQ0 extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public WeakReference<FragmentActivity> a;
    public WeakReference<FrameLayout> b;
    public int c;
    public boolean d;
    public UgAwemeActivitySetting e;
    public C1FQA f;
    public int g;
    public final C1FQD h;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FQD] */
    public C1FQ0() {
        EventBusWrapper.register(this);
        this.h = new ByteXGenericLifecycleObserver() { // from class: X.1FQD
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                CampaignLogger.INSTANCE.d("GlobalAcViewModel", "宿主Activity onDestroy");
                EventBusWrapper.unregister(this.a);
            }
        };
    }

    public final void cl1() {
        try {
            C1FQA c1fqa = this.f;
            if (c1fqa != null) {
                c1fqa.LJIL();
            }
            this.f = null;
            CrashlyticsWrapper.log("GlobalAcViewModel", "release KProject二阶段计时任务");
            C1FQE.LIZ().getClass();
            C1FQG c1fqgLIZ = C1FQG.LIZ();
            QmiHandler.removeMessages2(c1fqgLIZ.c, 124);
            CountDownTimer countDownTimer = c1fqgLIZ.b;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                c1fqgLIZ.b = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.glo3", "remfepen", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLiveSkyShowEvent(C0UOT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1FQA c1fqa = this.f;
        if (c1fqa != null) {
            c1fqa.LJIIIIZZ(event.LIZ);
        }
    }

    public static String Zk1(PendantSyncData pendantSyncData) {
        Integer resourceType;
        String strLIZIZ;
        String strLIZ;
        C1150030fvK extra;
        if (pendantSyncData.getDataType() != 4 || (resourceType = pendantSyncData.getResourceType()) == null || resourceType.intValue() != 6) {
            return null;
        }
        C1150030fvK extra2 = pendantSyncData.getExtra();
        if (extra2 != null) {
            strLIZIZ = extra2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLIZIZ)) {
            C1150030fvK extra3 = pendantSyncData.getExtra();
            if (extra3 == null) {
                return null;
            }
            return extra3.LIZIZ();
        }
        C1150030fvK extra4 = pendantSyncData.getExtra();
        if (extra4 != null) {
            strLIZ = extra4.LIZ();
        } else {
            strLIZ = null;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(strLIZ) || (extra = pendantSyncData.getExtra()) == null) {
            return null;
        }
        return extra.LIZ();
    }

    public static int al1(PendantSyncData pendantSyncData) {
        Integer resourceType;
        String strLIZIZ;
        if (pendantSyncData.getDataType() != 4 || (resourceType = pendantSyncData.getResourceType()) == null || resourceType.intValue() != 6) {
            return 0;
        }
        C1150030fvK extra = pendantSyncData.getExtra();
        String strLIZ = null;
        if (extra != null) {
            strLIZIZ = extra.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLIZIZ)) {
            return 1;
        }
        C1150030fvK extra2 = pendantSyncData.getExtra();
        if (extra2 != null) {
            strLIZ = extra2.LIZ();
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLIZ)) {
            return 2;
        }
        C1150030fvK extra3 = pendantSyncData.getExtra();
        if (extra3 == null || !extra3.LIZJ()) {
            return 0;
        }
        return 3;
    }

    public final void Yk1(UgAwemeActivitySetting ugAwemeActivitySetting) {
        WeakReference<FragmentActivity> weakReference;
        C1FQA c1fqa;
        this.g++;
        synchronized (this) {
            try {
                if (ugAwemeActivitySetting == null) {
                    CampaignLogger.INSTANCE.w("GlobalAcViewModel", "initFeedPendantManager:setting 为空");
                    if (this.g == 1) {
                        C2310571FPo.LJFF(1, "");
                    }
                    if (((Boolean) NullPendantRemoveAB.LIZ.getValue()).booleanValue()) {
                        cl1();
                    }
                    Reason reason = C1108560eqR.LIZ;
                    C1108560eqR.LIZ(Reason.NO_ACTIVITY_SETTINGS);
                } else {
                    if (((Boolean) RevertMultiReplace.LIZ.getValue()).booleanValue() && (c1fqa = this.f) != null) {
                        c1fqa.LJIL();
                    }
                    this.f = null;
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    campaignLogger.d("GlobalAcViewModel", "initFeedPendantManager:setting 不为空");
                    WeakReference<FrameLayout> weakReference2 = this.b;
                    if (weakReference2 != null && weakReference2.get() != null && (weakReference = this.a) != null && weakReference.get() != null) {
                        Task.call(new ACallableS73S0300000_50(this, RecommendFeedComponentServiceImpl.LIZIZ(), ugAwemeActivitySetting, 1), Task.UI_THREAD_EXECUTOR);
                    } else {
                        campaignLogger.w("GlobalAcViewModel", "initFeedPendantManager:宿主容器未准备好");
                    }
                }
            } catch (NullValueException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.glo3", "infepenman", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initFeedPendantManager:发生异常-");
                sb.append(e);
                campaignLogger2.w("GlobalAcViewModel", StringBuilderCache.release(sb));
                if (this.g == 1) {
                    C2310571FPo.LJFF(2, "");
                }
            }
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onKProActivityResponseEvent(C0UTH event) {
        String activityId;
        UgAwemeActivitySetting ugAwemeActivitySettingLIZ;
        String activityId2;
        final String activityId3;
        String activityId4;
        IFestivalSetting iFestivalSettingLIZIZ;
        String activityId5;
        UgNewFeedPendant newFeedPendant;
        Intrinsics.checkNotNullParameter(event, "event");
        this.c++;
        final String activityId6 = null;
        try {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFestivalSetting.class, false);
            if (serviceFromMap != null) {
                iFestivalSettingLIZIZ = (IFestivalSetting) serviceFromMap;
            } else {
                iFestivalSettingLIZIZ = FestivalSetting.LIZIZ();
            }
            ugAwemeActivitySettingLIZ = iFestivalSettingLIZIZ.LIZ();
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSettingSync new activityId:");
            sb.append(ugAwemeActivitySettingLIZ.getActivityId());
            sb.append(", old activityId:");
            UgAwemeActivitySetting ugAwemeActivitySetting = this.e;
            if (ugAwemeActivitySetting != null) {
                activityId5 = ugAwemeActivitySetting.getActivityId();
            } else {
                activityId5 = null;
            }
            sb.append(activityId5);
            sb.append(", syncTimes:");
            sb.append(this.c);
            campaignLogger.d("GlobalAcViewModel", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(ugAwemeActivitySettingLIZ.isPendantCrashDrill, Boolean.TRUE) && ((Boolean) PendantCrashDrillAb.LIZ.getValue()).booleanValue() && (newFeedPendant = ugAwemeActivitySettingLIZ.getNewFeedPendant()) != null && !newFeedPendant.isMulti()) {
                CampaignLogger.INSTANCE.i("GlobalAcViewModel", "onSettingSync 演练组件，不展示");
                Ensure.ensureNotReachHereWithLogType("LOG_TYPE_PUBLISH_SPEC_ACT_FUSED_TEST", new RuntimeException("PUBLISH_SPEC_ACT_FUSED_TEST_EXCEPTION"), "PUBLISH_SPEC_ACT_FUSED_TEST_EXCEPTION");
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.glo3", "osetcal1", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getAwemeActivitySetting cause exception:");
            sb2.append(e);
            sb2.append(", set activitySetting as null. old activityId:");
            UgAwemeActivitySetting ugAwemeActivitySetting2 = this.e;
            if (ugAwemeActivitySetting2 != null) {
                activityId = ugAwemeActivitySetting2.getActivityId();
            } else {
                activityId = null;
            }
            sb2.append(activityId);
            sb2.append(", syncTimes:");
            sb2.append(this.c);
            campaignLogger2.w("GlobalAcViewModel", StringBuilderCache.release(sb2));
            ugAwemeActivitySettingLIZ = null;
        }
        String str = C2310571FPo.LIZ;
        UgAwemeActivitySetting ugAwemeActivitySetting3 = this.e;
        String str2 = "";
        if (ugAwemeActivitySetting3 == null || (activityId2 = ugAwemeActivitySetting3.getActivityId()) == null) {
            activityId2 = "";
        }
        if (ugAwemeActivitySettingLIZ != null && (activityId4 = ugAwemeActivitySettingLIZ.getActivityId()) != null) {
            str2 = activityId4;
        }
        int i2 = this.c;
        boolean zLIZIZ = C2310571FPo.LIZIZ(this.e);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("old_act_id", activityId2);
        eventMapBuilderNewBuilder.appendParam("new_act_id", str2);
        eventMapBuilderNewBuilder.appendParam("sync_times", i2);
        eventMapBuilderNewBuilder.appendParam("is_in_activity_time", Boolean.valueOf(zLIZIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_pendant_setting_sync", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "mobSettingSyncEvent", "(Ljava/lang/String;Ljava/lang/String;ILcom/ss/android/ugc/aweme/global/config/settings/pojo/UgAwemeActivitySetting;)V", "0");
        if (this.d) {
            CampaignLogger.INSTANCE.i("GlobalAcViewModel", "onSettingSync 开始重新绑定挂件.");
        }
        UgAwemeActivitySetting ugAwemeActivitySetting4 = this.e;
        if (ugAwemeActivitySetting4 != null) {
            activityId3 = ugAwemeActivitySetting4.getActivityId();
        } else {
            activityId3 = null;
        }
        if (ugAwemeActivitySettingLIZ != null) {
            activityId6 = ugAwemeActivitySettingLIZ.getActivityId();
        }
        Task.call(new Callable() { // from class: X.0VsB
            public final /* synthetic */ boolean a = true;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                    int i3 = !this.a ? 1 : 0;
                    EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                    eventJsonBuilderNewBuilder.addValuePair("new_act_id", activityId6);
                    eventJsonBuilderNewBuilder.addValuePair("old_act_id", activityId3);
                    eventJsonBuilderNewBuilder.addValuePair("sync_times", Integer.valueOf(this.c));
                    TerminalMonitor.monitorStatusRate("feed_pendant_monitor_service", i3, eventJsonBuilderNewBuilder.build());
                }
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
        this.d = true;
        this.e = ugAwemeActivitySettingLIZ;
        CrashlyticsWrapper.log("GlobalAcViewModel", "initKProject");
        if (AccountProxyService.userService().isLogin()) {
            C1FQE.LIZ().getClass();
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initKProject isLogin:");
            sb3.append(AccountProxyService.userService().isLogin());
            CrashlyticsWrapper.log(5, "GlobalAcViewModel", StringBuilderCache.release(sb3));
        }
        CrashlyticsWrapper.log("GlobalAcViewModel", "initKProject pendingStartMonitor. lazyInit is false");
        C1FQG c1fqgLIZ = C1FQG.LIZ();
        c1fqgLIZ.g = ugAwemeActivitySettingLIZ;
        c1fqgLIZ.LIZIZ(ugAwemeActivitySettingLIZ);
        Yk1(ugAwemeActivitySettingLIZ);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onPendantSyncData(PendantSyncData event) {
        Integer resourceType;
        String strLIZIZ;
        String strLIZ;
        C1150030fvK extra;
        boolean zLIZJ;
        String strLIZ2;
        String strLIZ3;
        String strLIZIZ2;
        String strLIZIZ3;
        ResourceMaterial resourceMaterialLJIJI;
        UgAwemeActivitySetting ugAwemeActivitySettingLJJIIJ;
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(event, "event");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPendantSyncData: 收到推送数据: event = ");
        sb.append(event);
        campaignLogger.d("newpendant", StringBuilderCache.release(sb));
        C1FQA c1fqa = this.f;
        if (c1fqa != null && (ugAwemeActivitySettingLJJIIJ = c1fqa.LJJIIJ()) != null) {
            if (ugAwemeActivitySettingLJJIIJ.getResourceId() != null) {
                Long resourceId = ugAwemeActivitySettingLJJIIJ.getResourceId();
                long resourceId2 = event.getResourceId();
                if (resourceId == null || resourceId.longValue() != resourceId2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPendantSyncData() called 命令resoureId");
                    sb2.append(event.getResourceId());
                    sb2.append("和本地");
                    sb2.append(ugAwemeActivitySettingLJJIIJ.getResourceId());
                    sb2.append("不匹配");
                    campaignLogger.d("newpendant", StringBuilderCache.release(sb2));
                    bl1(1, event);
                    return;
                }
            }
            long jLongValue3 = ugAwemeActivitySettingLJJIIJ.getOnlineVersion().longValue();
            Long onlineVersion = event.getOnlineVersion();
            long jLongValue4 = 0;
            if (onlineVersion != null) {
                jLongValue = onlineVersion.longValue();
            } else {
                jLongValue = 0;
            }
            if (jLongValue3 > jLongValue) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPendantSyncData() called 命令onlineVersion");
                sb3.append(event.getOnlineVersion());
                sb3.append("小于本地");
                sb3.append(ugAwemeActivitySettingLJJIIJ.getOnlineVersion());
                campaignLogger.d("newpendant", StringBuilderCache.release(sb3));
                bl1(2, event);
                return;
            }
            PendantSyncData.Companion.getClass();
            long j = PendantSyncData.lastPushTime;
            Long serverPushTime = event.getServerPushTime();
            if (serverPushTime != null) {
                jLongValue2 = serverPushTime.longValue();
            } else {
                jLongValue2 = 0;
            }
            if (j > jLongValue2) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onPendantSyncData() called 命令pushTime");
                sb4.append(event.getServerPushTime());
                sb4.append("小于上次Time");
                sb4.append(PendantSyncData.lastPushTime);
                campaignLogger.d("newpendant", StringBuilderCache.release(sb4));
                bl1(5, event);
                return;
            }
            Long serverPushTime2 = event.getServerPushTime();
            if (serverPushTime2 != null) {
                jLongValue4 = serverPushTime2.longValue();
            }
            PendantSyncData.lastPushTime = jLongValue4;
            if (event.needToClear()) {
                cl1();
            }
        }
        if (event.needSyncSettings()) {
            KproPopupRequestManager.LIZ().processUpdateCommand(event);
        }
        if (event.getDataType() == 4 && (resourceType = event.getResourceType()) != null && resourceType.intValue() == 6) {
            int activityType = event.getActivityType();
            C1FQA c1fqa2 = this.f;
            if (c1fqa2 == null || (resourceMaterialLJIJI = c1fqa2.LJIJI()) == null || activityType != resourceMaterialLJIJI.getActivityType()) {
                bl1(4, event);
            }
            C1150030fvK extra2 = event.getExtra();
            Boolean boolValueOf = null;
            if (extra2 != null) {
                strLIZIZ = extra2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(strLIZIZ)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onPendantSyncData: 更新文案: event.extra?.capsuleText = ");
                C1150030fvK extra3 = event.getExtra();
                if (extra3 != null) {
                    strLIZIZ2 = extra3.LIZIZ();
                } else {
                    strLIZIZ2 = null;
                }
                sb5.append(strLIZIZ2);
                campaignLogger.d("newpendant", StringBuilderCache.release(sb5));
                MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
                MutableLiveData<C1FQS> mutableLiveData2 = C2310641FPv.LIZ;
                if (!(mutableLiveData2.getValue() instanceof C1FQ2) && !(mutableLiveData2.getValue() instanceof C2310681FPz)) {
                    bl1(3, event);
                }
                C1FQA c1fqa3 = this.f;
                if (c1fqa3 != null) {
                    C1150030fvK extra4 = event.getExtra();
                    if (extra4 != null) {
                        strLIZIZ3 = extra4.LIZIZ();
                    } else {
                        strLIZIZ3 = null;
                    }
                    c1fqa3.LJIJJLI(1, activityType, Boolean.FALSE, strLIZIZ3);
                }
            }
            C1150030fvK extra5 = event.getExtra();
            if (extra5 != null) {
                strLIZ = extra5.LIZ();
            } else {
                strLIZ = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(strLIZ)) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("onPendantSyncData: 更新气泡: event.extra?.bubbleText = ");
                C1150030fvK extra6 = event.getExtra();
                if (extra6 != null) {
                    strLIZ2 = extra6.LIZ();
                } else {
                    strLIZ2 = null;
                }
                sb6.append(strLIZ2);
                campaignLogger.d("newpendant", StringBuilderCache.release(sb6));
                C1FQA c1fqa4 = this.f;
                if (c1fqa4 != null) {
                    C1150030fvK extra7 = event.getExtra();
                    if (extra7 != null) {
                        strLIZ3 = extra7.LIZ();
                    } else {
                        strLIZ3 = null;
                    }
                    c1fqa4.LJIJJLI(2, activityType, Boolean.FALSE, strLIZ3);
                }
            }
            C1150030fvK extra8 = event.getExtra();
            if (extra8 != null && Boolean.valueOf(extra8.LIZJ()) != null && (extra = event.getExtra()) != null && extra.LIZJ()) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("onPendantSyncData: 停止计时任务: event.extra?.stopTimingTask = ");
                C1150030fvK extra9 = event.getExtra();
                if (extra9 != null) {
                    boolValueOf = Boolean.valueOf(extra9.LIZJ());
                }
                sb7.append(boolValueOf);
                campaignLogger.d("newpendant", StringBuilderCache.release(sb7));
                C1FQA c1fqa5 = this.f;
                if (c1fqa5 != null) {
                    C1150030fvK extra10 = event.getExtra();
                    if (extra10 != null) {
                        zLIZJ = extra10.LIZJ();
                    } else {
                        zLIZJ = false;
                    }
                    c1fqa5.LJIJJLI(3, activityType, Boolean.valueOf(zLIZJ), "");
                }
            }
        }
        bl1(0, event);
    }

    public final void bl1(int i2, PendantSyncData pendantSyncData) {
        long jLongValue;
        UgAwemeActivitySetting ugAwemeActivitySettingLJJIIJ;
        Long onlineVersion;
        UgAwemeActivitySetting ugAwemeActivitySetting;
        String activityId;
        long jLongValue2;
        FragmentActivity fragmentActivity;
        UgAwemeActivitySetting ugAwemeActivitySettingLJJIIJ2;
        Long onlineVersion2;
        FragmentActivity fragmentActivity2 = null;
        try {
            if ((pendantSyncData.getDataType() != 1 && this.e == null) || (ugAwemeActivitySetting = this.e) == null || (activityId = ugAwemeActivitySetting.getActivityId()) == null || activityId.length() == 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("data_type", Integer.valueOf(pendantSyncData.getDataType()));
                linkedHashMap.put("content_type", Integer.valueOf(al1(pendantSyncData)));
                linkedHashMap.put("resource_id", Long.valueOf(pendantSyncData.getResourceId()));
                linkedHashMap.put(MiPushMessage.KEY_CONTENT, Zk1(pendantSyncData));
                linkedHashMap.put("server_timestamp", pendantSyncData.getServerPushTime());
                ServerTimeUtil.LIZ.getClass();
                linkedHashMap.put("client_timestamp", Long.valueOf(ServerTimeUtil.LIZ()));
                linkedHashMap.put("server_version", pendantSyncData.getOnlineVersion());
                C1FQA c1fqa = this.f;
                if (c1fqa != null && (ugAwemeActivitySettingLJJIIJ2 = c1fqa.LJJIIJ()) != null && (onlineVersion2 = ugAwemeActivitySettingLJJIIJ2.getOnlineVersion()) != null) {
                    jLongValue2 = onlineVersion2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                linkedHashMap.put("client_version", Long.valueOf(jLongValue2));
                WeakReference<FragmentActivity> weakReference = this.a;
                if (weakReference != null) {
                    fragmentActivity = weakReference.get();
                } else {
                    fragmentActivity = null;
                }
                C2310611FPs.LIZ(fragmentActivity, -1, "pendant_push_result", linkedHashMap);
                return;
            }
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.glo3", "mopusres", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("GlobalAcViewModel", "monitorPushResult catch NullValueException", e);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("data_type", Integer.valueOf(pendantSyncData.getDataType()));
        linkedHashMap2.put("content_type", Integer.valueOf(al1(pendantSyncData)));
        linkedHashMap2.put("resource_id", Long.valueOf(pendantSyncData.getResourceId()));
        linkedHashMap2.put(MiPushMessage.KEY_CONTENT, Zk1(pendantSyncData));
        linkedHashMap2.put("server_timestamp", pendantSyncData.getServerPushTime());
        ServerTimeUtil.LIZ.getClass();
        linkedHashMap2.put("client_timestamp", Long.valueOf(ServerTimeUtil.LIZ()));
        linkedHashMap2.put("server_version", pendantSyncData.getOnlineVersion());
        C1FQA c1fqa2 = this.f;
        if (c1fqa2 != null && (ugAwemeActivitySettingLJJIIJ = c1fqa2.LJJIIJ()) != null && (onlineVersion = ugAwemeActivitySettingLJJIIJ.getOnlineVersion()) != null) {
            jLongValue = onlineVersion.longValue();
        } else {
            jLongValue = 0;
        }
        linkedHashMap2.put("client_version", Long.valueOf(jLongValue));
        WeakReference<FragmentActivity> weakReference2 = this.a;
        if (weakReference2 != null) {
            fragmentActivity2 = weakReference2.get();
        }
        C2310611FPs.LIZ(fragmentActivity2, i2, "pendant_push_result", linkedHashMap2);
    }
}
