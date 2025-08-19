package Y;

import X.AbstractC2246591Cpi;
import X.AbstractC829290WYi;
import X.C0HF3;
import X.C0WMS;
import X.C0XD3;
import X.C0XGI;
import X.C0XNU;
import X.C0XNY;
import X.C0XQK;
import X.C0XQP;
import X.C0XX8;
import X.C0XXE;
import X.C0XXH;
import X.C0XXI;
import X.C0XXJ;
import X.C0XXK;
import X.C0XXL;
import X.C0XXY;
import X.C1278270jGA;
import X.C1739920vGl;
import X.C1742360vKh;
import X.C1BQX;
import X.C20187213s3;
import X.C826540WNt;
import X.C830210Wam;
import X.C830220Wan;
import X.C849530XEe;
import X.C849540XEf;
import X.InterfaceC829820Wa9;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayCollector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.helios.sdk.utils.GsonUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AudioControlView;
import com.ss.android.ugc.aweme.bullet.DarkMode;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadedFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorMobExp;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.keva.DialogMobKevaHelper;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomePageControllerComponent;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.sec.DmtSec;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.collect.MyCollectComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.RecentlyHistoryComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUsersComponent;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ACallableS407S0100000_20 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return call$27(this);
            case 28:
                return call$28(this);
            case 29:
                return call$29(this);
            case 30:
                return call$30(this);
            case 31:
                return call$31(this);
            case 32:
                return call$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return call$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return call$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return call$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return call$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return call$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return call$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return call$39(this);
            case 40:
                return call$40(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        byte[] bArr = (byte[]) aCallableS407S0100000_20.l0;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, bArr.length);
    }

    public static final Object call$15(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((MPFHomePageControllerComponent) aCallableS407S0100000_20.l0).LLIIII();
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((MPFHomePageControllerComponent) aCallableS407S0100000_20.l0).LLIIII();
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((MPFHomePageControllerComponent) aCallableS407S0100000_20.l0).LLIIII();
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((AbstractC2246591Cpi) aCallableS407S0100000_20.l0).LIZ(false);
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((RecentlyUseAppsComponent) aCallableS407S0100000_20.l0).LJJLIIIJLJLI();
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((RecentlyUseAppsComponent) aCallableS407S0100000_20.l0).LJJLIIIJLJLI();
        return Unit.INSTANCE;
    }

    public static final Object call$23(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        DmtSec.INSTANCE.setSessionID((C0WMS) aCallableS407S0100000_20.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$29(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((C0XGI) aCallableS407S0100000_20.l0).LIZJ("trending_words_show");
        return Unit.INSTANCE;
    }

    public static final Object call$30(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((C0XQP) aCallableS407S0100000_20.l0).LIZLLL.invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$31(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((C0XQP) aCallableS407S0100000_20.l0).LIZLLL.invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$32(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((C0XQK) aCallableS407S0100000_20.l0).LIZLLL.invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$33(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((C0XQK) aCallableS407S0100000_20.l0).LIZLLL.invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$40(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        return ((AbstractC829290WYi) aCallableS407S0100000_20.l0).LJJJJL();
    }

    public static final Object call$8(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        C20187213s3.LJIIIZ((WeakReference) aCallableS407S0100000_20.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        C20187213s3.LJFF((ArrayList) aCallableS407S0100000_20.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        MiniAppServiceProxy.inst().getService().preloadMiniApp(((Aweme) aCallableS407S0100000_20.l0).toutiaoReadingBar.openUrl);
        return null;
    }

    public static final Object call$35(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), ((C826540WNt) aCallableS407S0100000_20.l0).e, 0));
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        C1739920vGl.LIZ().LIZ.edit().putString("xmoji_actionBar_response", C1742360vKh.LIZJ((CloneXEmojiResponse) aCallableS407S0100000_20.l0)).apply();
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        C1739920vGl.LIZ().LIZ.edit().putString("xmoji_fast_reply_response", C1742360vKh.LIZJ((CloneXEmojiResponse) aCallableS407S0100000_20.l0)).apply();
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        C20187213s3.LJIIIZ(new WeakReference(((DownloadedFragment) aCallableS407S0100000_20.l0).getContext()));
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        String strZk1;
        MyCollectComponent myCollectComponent = (MyCollectComponent) aCallableS407S0100000_20.l0;
        if (myCollectComponent.p != null && (strZk1 = HomeSideBarDataViewModel.Zk1(myCollectComponent.a.LIZJ)) != null && strZk1.length() != 0) {
            ((MyCollectComponent) aCallableS407S0100000_20.l0).LJJL(strZk1, true);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$26(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        String strZk1;
        RecentlyHistoryComponent recentlyHistoryComponent = (RecentlyHistoryComponent) aCallableS407S0100000_20.l0;
        if (recentlyHistoryComponent.p != null && (strZk1 = HomeSideBarDataViewModel.Zk1(recentlyHistoryComponent.a.LIZJ)) != null && strZk1.length() != 0) {
            ((RecentlyHistoryComponent) aCallableS407S0100000_20.l0).LJJLI(strZk1, true);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$27(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        String strZk1;
        RecentlyUsersComponent recentlyUsersComponent = (RecentlyUsersComponent) aCallableS407S0100000_20.l0;
        if (recentlyUsersComponent.p != null && (strZk1 = HomeSideBarDataViewModel.Zk1(recentlyUsersComponent.a.LIZJ)) != null && strZk1.length() != 0) {
            ((RecentlyUsersComponent) aCallableS407S0100000_20.l0).LJJLI(strZk1, true);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$28(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ((C0XGI) aCallableS407S0100000_20.l0).LIZJ("trending_words_click");
        C0XD3 c0xd3 = new C0XD3();
        c0xd3.LIZIZ(((C0XGI) aCallableS407S0100000_20.l0).getSCellContext().LIZJ);
        c0xd3.LJ("//search");
        SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        WebView webView;
        DarkMode darkMode = (DarkMode) aCallableS407S0100000_20.l0;
        String str = darkMode.LIZ;
        if (str == null || (webView = darkMode.LIZIZ.get()) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javascript:");
        sb.append(str);
        webView.evaluateJavascript(StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object call$37(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        ALog.i("DialogTraceReporter", C1278270jGA.LIZ((RuntimeException) aCallableS407S0100000_20.l0));
        if (((Boolean) DialogTraceMonitorMobExp.LIZ.getValue()).booleanValue()) {
            Ensure.ensureNotReachHere((RuntimeException) aCallableS407S0100000_20.l0, "DialogTraceReporter");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        for (C0XNU c0xnu : CollectionsKt___CollectionsKt.toList(ReplayCollector.LIZIZ)) {
            if ((!((C0XNY) aCallableS407S0100000_20.l0).LJ.isEmpty()) && ((C0XNY) aCallableS407S0100000_20.l0).LJ.contains(c0xnu.LJFF())) {
                c0xnu.LIZJ((C0XNY) aCallableS407S0100000_20.l0);
            }
            if (((C0XNY) aCallableS407S0100000_20.l0).LJ.isEmpty()) {
                c0xnu.LIZJ((C0XNY) aCallableS407S0100000_20.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        try {
            return (C0XX8) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((C0XXH) aCallableS407S0100000_20.l0).a.LJ), C0XX8.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.com3.BasePIPHomePageControllerBtnComponent$parseData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("HPControllerBtn", "error: " + e);
            return null;
        }
    }

    public static final Object call$12(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        try {
            return (C0XX8) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((C0XXK) aCallableS407S0100000_20.l0).a.LJ), C0XX8.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.con2.com3.BaseBizHomePageControllerBtnComponent$parseData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("HPControllerBtn", "error: " + e);
            return null;
        }
    }

    public static final Object call$13(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        try {
            return (C0XX8) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((C0XXL) aCallableS407S0100000_20.l0).a.LJ), C0XX8.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.con2.com3.BaseBizHomePageControllerCardComponent$parseData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("HPControllerCard", "error: " + e);
            return null;
        }
    }

    public static final Object call$14(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        try {
            return (C0XX8) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((C0XXE) aCallableS407S0100000_20.l0).a.LJ), C0XX8.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.con2.com3.BaseBizHomePageControllerDoubleRadioBoxComponent$parseData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("HPControllerRadioBox", "error: " + e);
            return null;
        }
    }

    public static final Object call$2(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        final AudioControlView audioControlView = ((C0HF3) aCallableS407S0100000_20.l0).r.get();
        if (audioControlView != null) {
            audioControlView.setProgress(r2.v / r2.f1588t);
            if (!audioControlView.i) {
                audioControlView.invalidate();
                ValueAnimator valueAnimator = audioControlView.f;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    audioControlView.f.cancel();
                    audioControlView.f = null;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                audioControlView.f = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(1400L);
                TimonTransmit.android_animation_Animator_addListener(audioControlView.f, new AnimatorListenerAdapter() { // from class: X.0Wi4
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        audioControlView.getClass();
                    }
                });
                audioControlView.f.start();
            }
        }
        return null;
    }

    public static final Object call$22(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        try {
            ((C849530XEe) aCallableS407S0100000_20.l0).h = (C849540XEf) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((C849530XEe) aCallableS407S0100000_20.l0).a.LIZLLL), C849540XEf.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.si.com3.ent53.PadSideBarEntryComponent$onCreate$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("DefaultSideBarEntryComponent", "error: " + e);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$25(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        String strZk1;
        try {
            ((RecommendGameComponent) aCallableS407S0100000_20.l0).G = (C830210Wam) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((RecommendGameComponent) aCallableS407S0100000_20.l0).a.LJ), C830210Wam.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.recentgame.RecommendGameComponent$onViewCreated$disposible$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("RecommendGameComponent", "error: " + e);
        }
        RecommendGameComponent recommendGameComponent = (RecommendGameComponent) aCallableS407S0100000_20.l0;
        if (recommendGameComponent.p != null && (strZk1 = HomeSideBarDataViewModel.Zk1(recommendGameComponent.a.LIZJ)) != null && strZk1.length() != 0) {
            ((RecommendGameComponent) aCallableS407S0100000_20.l0).LJJLIIIJ(strZk1, true);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$36(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        try {
            return (C0XX8) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((C0XXJ) aCallableS407S0100000_20.l0).a.LJ), C0XX8.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tim23.ui.hpcontroller.BaseTimingCloseHomePageControllerBtnComponent$parseData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("HPControllerBtn", "error: " + e);
            return null;
        }
    }

    public static final Object call$38(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        Object objCreateFailure;
        String str;
        DialogMobKevaHelper dialogMobKevaHelper = DialogMobKevaHelper.LIZ;
        try {
            Iterator it = ((Map) aCallableS407S0100000_20.l0).entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if ((value instanceof String) && (str = (String) value) != null) {
                    Type type = new TypeToken<HashMap<String, String>>() { // from class: X.08AN
                    }.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    HashMap map = (HashMap) GsonUtils.LIZIZ(str, type);
                    if (map != null) {
                        map.put("close_type", PopViewCloseType.KILL_APP.getType());
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_close", map, "com.ss.android.ugc.aweme.homepage.dialog_monitor.report.DialogMonitorMobHelper", "com.ss.android.ugc.aweme.homepage.dialog_monitor.report.DialogMonitorMobHelper", "mobPopViewClose", "(Ljava/util/HashMap;)V", "0");
                    }
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.dia10.kev.DialogMobKevaHelper$mobDialogKillAppMses$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$39(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        try {
            return (C0XX8) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((C0XXI) aCallableS407S0100000_20.l0).a.LJ), C0XX8.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mut.mut1.ui.hpcontroller.BaseMuteHomePageControllerBtnComponent$parseData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("HPControllerBtn", "error: " + e);
            return null;
        }
    }

    public static final Object call$4(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        try {
            return (C0XX8) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((C0XXY) aCallableS407S0100000_20.l0).a.LJ), C0XX8.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.com3.RecommendHomePageControllerDoubleRadioBoxComponent$parseData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("HPControllerRadioBox", "error: " + e);
            return null;
        }
    }

    public static final Object call$21(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        String strZk1;
        try {
            ((RecentlyUseAppsComponent) aCallableS407S0100000_20.l0).Q = (C830220Wan) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((RecentlyUseAppsComponent) aCallableS407S0100000_20.l0).a.LJ), C830220Wan.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.si.rec10.RecentlyUseAppsComponent$onViewCreated$disposible$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX.LIZIZ.LIZ("RecentlyAppsComponent", "error: " + e);
        }
        RecentlyUseAppsComponent recentlyUseAppsComponent = (RecentlyUseAppsComponent) aCallableS407S0100000_20.l0;
        if (recentlyUseAppsComponent.p != null && (strZk1 = HomeSideBarDataViewModel.Zk1(recentlyUseAppsComponent.a.LIZJ)) != null && strZk1.length() != 0) {
            ((RecentlyUseAppsComponent) aCallableS407S0100000_20.l0).LJJLL(strZk1, true);
            C1BQX.LIZIZ.LIZLLL("RecentlyAppsComponent", "onViewCreated cache length: " + strZk1.length());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$34(ACallableS407S0100000_20 aCallableS407S0100000_20) {
        String str;
        String strLJJIIJZLJL;
        String enterFrom;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (AccountProxyService.userService().isLogin()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_login", str);
        eventMapBuilderNewBuilder.appendParam("business_ids", CollectionsKt___CollectionsKt.joinToString$default((List) aCallableS407S0100000_20.l0, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("count", ((List) aCallableS407S0100000_20.l0).size());
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        InterfaceC829820Wa9 homeSideBarAbility = ezHomePage.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            strLJJIIJZLJL = homeSideBarAbility.LJJIIJZLJL();
        } else {
            strLJJIIJZLJL = null;
        }
        eventMapBuilderNewBuilder.appendParam("entrance_status", strLJJIIJZLJL);
        InterfaceC829820Wa9 homeSideBarAbility2 = ezHomePage.getHomeSideBarAbility();
        if (homeSideBarAbility2 == null || (enterFrom = homeSideBarAbility2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "sidebar_entry");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("home_sidebar_biz_entry_build", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper$sideBarLoadedBizIds$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS407S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
