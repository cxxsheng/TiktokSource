package Y;

import X.AbstractC2181241AId;
import X.C05ML;
import X.C0R66;
import X.C0S1H;
import X.C0S4B;
import X.C1021840caZ;
import X.C1360100lO9;
import X.C1561980qdl;
import X.C1776250wDM;
import X.C1AN0;
import X.C1AN1;
import X.C1AN2;
import X.C1AN8;
import X.C1AVN;
import X.C1BFI;
import X.C1BFM;
import X.C1BGL;
import X.C1BGM;
import X.C1BGQ;
import X.C1BL8;
import X.C1BTG;
import X.C1EH0;
import X.C1G59;
import X.C1IIL;
import X.C2181811AKi;
import X.C2182511ANa;
import X.C2185631AZa;
import X.C2208361BOl;
import X.C2378241HwZ;
import X.C2378381Hwn;
import X.C2378391Hwo;
import X.C720370S7k;
import X.InterfaceC1021830caY;
import X.InterfaceC1234480i7X;
import X.InterfaceC2206161BFz;
import Y.AObjectS334S0100000_46;
import Y.AObjectS523S0100000_46;
import Y.AObserverS273S0100000_46;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ComputableLiveData;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FixMainFragmentViewPagerNullExp;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitApplog;
import com.ss.android.ugc.aweme.main.MainFragment;
import com.ss.android.ugc.aweme.main.MainPageFragment;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.cover.MvChooseCoverBitmapCreator;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.android.vesdk.VEEditor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class ARunnableS382S0100000_46 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$0(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        ComputableLiveData.refreshRunnable$lambda$0((ComputableLiveData) aRunnableS382S0100000_46.l0);
    }

    public static final void run$1(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        ComputableLiveData.invalidationRunnable$lambda$1((ComputableLiveData) aRunnableS382S0100000_46.l0);
    }

    public static final void run$11(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        ((MainPageFragment) aRunnableS382S0100000_46.l0).reportBottomTab();
    }

    public static final void run$14(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        ((MainPageFragment) aRunnableS382S0100000_46.l0).lambda$initBubbleGuideHelper$12();
    }

    public static final void run$23(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        VideoEventManager.showEvent((JSONObject) aRunnableS382S0100000_46.l0);
    }

    public static final void run$24(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        VideoEventManager.showEvent((JSONObject) aRunnableS382S0100000_46.l0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$21(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        ((AbstractC2181241AId) aRunnableS382S0100000_46.l0).LJFF();
    }

    public static final void run$9(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        ((C2182511ANa) aRunnableS382S0100000_46.l0).LIZ();
    }

    public static final void run$15(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        ((C1AN0) aRunnableS382S0100000_46.l0).a.LJIILJJIL();
    }

    public static final void run$16(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        ((C1AN1) aRunnableS382S0100000_46.l0).a.LJIILJJIL();
    }

    public static final void run$17(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        ((C2181811AKi) aRunnableS382S0100000_46.l0).b.w = false;
    }

    public static final void run$18(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        C1AN2 c1an2 = (C1AN2) aRunnableS382S0100000_46.l0;
        c1an2.LJIIL();
        c1an2.LJIIJJI();
    }

    public static final void run$2(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        Runnable taskWrapper = (Runnable) aRunnableS382S0100000_46.l0;
        Intrinsics.checkNotNullParameter(taskWrapper, "$taskWrapper");
        taskWrapper.run();
    }

    public static final void run$13(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        ((MainFragment) aRunnableS382S0100000_46.l0).getClass();
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        View viewLIZIZ = C1021840caZ.LIZIZ();
        if (viewLIZIZ != null) {
            TimonTransmit.android_view_View_post(viewLIZIZ, new ARunnableS365S0100000_29(viewLIZIZ, 4));
        }
    }

    public static final void run$19(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        C1BGL this$0 = (C1BGL) aRunnableS382S0100000_46.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List<InterfaceC2206161BFz> list = C1BFM.LIZ;
        C1BGQ c1bgq = this$0.LJIILJJIL;
        List<C1BFI> list2 = C1BFM.LIZIZ;
        if (c1bgq != null) {
            ((ArrayList) list2).remove(c1bgq);
        }
    }

    public static final void run$20(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        C1BGM this$0 = (C1BGM) aRunnableS382S0100000_46.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJIILL = null;
        this$0.LIZIZ.LIZ(true);
    }

    public static final void run$25(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        C1AVN this$0 = (C1AVN) aRunnableS382S0100000_46.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("douyin_fe_lynx_container_load", this$0.LIZ, "com.bytedance.ies.hunter.loadHelper.HunterLoadStatusEvent", "com.bytedance.ies.hunter.loadHelper.HunterLoadStatusEvent", "sendLog$lambda$0", "(Lcom/bytedance/ies/hunter/loadHelper/HunterLoadStatusEvent;)V", ProfileManager.VERSION);
    }

    public static final void run$3(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        final Lifecycle lifecycleLIZIZ;
        final HunterContainerView this$0 = (HunterContainerView) aRunnableS382S0100000_46.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        HunterContext hunterContext = this$0.f;
        if (hunterContext != null && (lifecycleLIZIZ = C1561980qdl.LIZIZ(hunterContext)) != null) {
            lifecycleLIZIZ.addObserver(new LifecycleEventObserver() { // from class: X.1AVO
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    HunterConfig hunterConfig;
                    C1678790tgA c1678790tgA;
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (C276410Alg.LIZ[event.ordinal()] == 1) {
                        HunterContainerView hunterContainerView = this$0;
                        HunterContext hunterContext2 = hunterContainerView.f;
                        if (hunterContext2 != null && (hunterConfig = hunterContext2.LIZLLL) != null && (c1678790tgA = hunterConfig.LIZJ) != null && c1678790tgA.LIZIZ) {
                            hunterContainerView.destroy();
                        }
                        lifecycleLIZIZ.removeObserver(this);
                    }
                }
            });
        }
    }

    public static final void run$5(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        HunterContainerView this$0 = (HunterContainerView) aRunnableS382S0100000_46.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C1BL8 statusView = this$0.getStatusView();
        if (statusView != null) {
            statusView.LIZIZ(this$0.f, new ALambdaS877S0100000_46(this$0, 34));
        }
    }

    public static final void run$6(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        HunterContainerView this$0 = (HunterContainerView) aRunnableS382S0100000_46.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C1BL8 statusView = this$0.getStatusView();
        if (statusView != null) {
            statusView.reset();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1BRn, com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent] */
    public static final void run$12(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        final MainFragment mainFragment = (MainFragment) aRunnableS382S0100000_46.l0;
        if (mainFragment.v && ((Boolean) FixMainFragmentViewPagerNullExp.LIZ.getValue()).booleanValue()) {
            C1BTG.LIZIZ.LIZ("MainFragment", "addMultiTabsUpdateListener after onDestroyView");
            return;
        }
        List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
        ?? r0 = new C1360100lO9() { // from class: X.1BRn
            @Override // com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent
            public final void LIZ(MultiTabChangeEvent.Reason reason, C781740Uen c781740Uen) throws Resources.NotFoundException {
                int iLJIJI;
                int iEM0;
                int iEM02;
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("multiTabChangeEvent, reason ");
                sb.append(reason);
                c1btg.LIZLLL("MainFragment", StringBuilderCache.release(sb));
                if (mainFragment.v && ((Boolean) FixMainFragmentViewPagerNullExp.LIZ.getValue()).booleanValue()) {
                    c1btg.LIZ("MainFragment", "onChange call after onDestroyView");
                    return;
                }
                C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                String strLJ = C2208461BOv.LJ("homepage_home", true);
                if (strLJ != null && !strLJ.isEmpty() && C2208461BOv.LIZIZ().LIZLLL().contains(strLJ)) {
                    iLJIJI = C1BTA.LIZIZ.LJIJI(strLJ);
                } else {
                    iLJIJI = 0;
                }
                if (C1BOT.LIZLLL(reason)) {
                    C21626919dg c21626919dg = mainFragment.q;
                    if (c21626919dg != null) {
                        c21626919dg.u.setValue(Boolean.TRUE);
                    }
                    IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                    if (iMFPageAbility != null) {
                        int iEM03 = iMFPageAbility.EM0(false);
                        String strLIZJ = C2208701BPt.LIZJ(iEM03);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("hot switch curFeedListType ");
                        sb2.append(iEM03);
                        sb2.append(", tabId ");
                        sb2.append(strLIZJ);
                        c1btg.LIZLLL("MainFragment", StringBuilderCache.release(sb2));
                        if (!C2208461BOv.LIZIZ().LIZLLL().contains(strLIZJ)) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("hot switch curFeedListType ");
                            sb3.append(-1);
                            sb3.append(" not exist.");
                            c1btg.LJIIIIZZ("MainFragment", StringBuilderCache.release(sb3));
                        } else if (iEM03 >= 0) {
                            iLJIJI = iEM03;
                        }
                    }
                    MainFragment mainFragment2 = mainFragment;
                    int iLJJIIZ = ((C1BRN) mainFragment2.f11172m).LJJIIZ(mainFragment2.e, iLJIJI, reason);
                    C21626919dg c21626919dg2 = mainFragment.q;
                    if (c21626919dg2 != null) {
                        c21626919dg2.u.setValue(Boolean.FALSE);
                    }
                    if (iLJJIIZ >= 0) {
                        mainFragment.xV(iLJJIIZ, iLJIJI);
                        return;
                    }
                    return;
                }
                if (reason == MultiTabChangeEvent.Reason.USER_LOGIN) {
                    IMFPageAbility iMFPageAbility2 = EzHomePage.INSTANCE.getIMFPageAbility();
                    if (iMFPageAbility2 != null) {
                        iEM0 = iMFPageAbility2.EM0(false);
                        iMFPageAbility2.vU();
                    } else {
                        iEM0 = -1;
                    }
                    new Bundle().putBoolean("checkShowing", true);
                    if (iMFPageAbility2 != null) {
                        iEM02 = iMFPageAbility2.EM0(false);
                    } else {
                        iEM02 = -1;
                    }
                    MainFragment mainFragment3 = mainFragment;
                    int iLJJIIZ2 = ((C1BRN) mainFragment3.f11172m).LJJIIZ(mainFragment3.e, iEM0, reason);
                    if (iLJJIIZ2 == -1) {
                        MainFragment mainFragment4 = mainFragment;
                        iLJJIIZ2 = ((C1BRN) mainFragment4.f11172m).LJJIIZ(mainFragment4.e, iLJIJI, reason);
                        if (iLJIJI == 0) {
                            C1BTA.LIZIZ.LJIILL(Boolean.FALSE, "homepage_hot");
                        }
                    }
                    if (iLJJIIZ2 >= 0 && mainFragment.f11172m.getCount() >= iLJJIIZ2) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("setCurrentItem ");
                        sb4.append(iLJJIIZ2);
                        c1btg.LIZLLL("MainFragment", StringBuilderCache.release(sb4));
                        mainFragment.e.setCurrentItem(iLJJIIZ2);
                    }
                    ActivityTopicTabServiceImpl.LJJIII().LJIIJJI();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("user login reload end:");
                    sb5.append(iLJJIIZ2);
                    sb5.append(" ");
                    sb5.append(iEM0);
                    c1btg.LIZLLL("MainFragment", StringBuilderCache.release(sb5));
                    mainFragment.xV(iLJJIIZ2, iEM02);
                    return;
                }
                if (reason != MultiTabChangeEvent.Reason.HOT_SWITCH && reason != MultiTabChangeEvent.Reason.OFFLINE_TAB && reason != MultiTabChangeEvent.Reason.DATA_PROCESS_FINISH) {
                    return;
                }
                C21626919dg c21626919dg3 = mainFragment.q;
                if (c21626919dg3 != null) {
                    c21626919dg3.f4535t.setValue(Boolean.TRUE);
                }
                InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
                if (interfaceC2208311BOgLIZIZ != null) {
                    interfaceC2208311BOgLIZIZ.refresh();
                }
                IMFPageAbility iMFPageAbility3 = EzHomePage.INSTANCE.getIMFPageAbility();
                if (iMFPageAbility3 != null) {
                    int iEM04 = iMFPageAbility3.EM0(false);
                    String strLIZJ2 = C2208701BPt.LIZJ(iEM04);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("hot switch curFeedListType ");
                    sb6.append(mainFragment.r.a);
                    sb6.append(" ");
                    sb6.append(iEM04);
                    sb6.append(", tabId ");
                    sb6.append(strLIZJ2);
                    PLog.LJ("MainFragment", StringBuilderCache.release(sb6));
                    if (!C2208461BOv.LIZIZ().LIZLLL().contains(strLIZJ2)) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("hot switch curFeedListType ");
                        sb7.append(-1);
                        sb7.append(" not exist.");
                        c1btg.LJIIIIZZ("MainFragment", StringBuilderCache.release(sb7));
                    } else if (iEM04 >= 0) {
                        iLJIJI = iEM04;
                    }
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("reload curFeedListType ");
                sb8.append(iLJIJI);
                PLog.LJ("MainFragment", StringBuilderCache.release(sb8));
                MainFragment mainFragment5 = mainFragment;
                int iLJJIIZ3 = ((C1BRN) mainFragment5.f11172m).LJJIIZ(mainFragment5.e, iLJIJI, reason);
                ActivityTopicTabServiceImpl.LJJIII().LJIIJJI();
                C21626919dg c21626919dg4 = mainFragment.q;
                if (c21626919dg4 != null) {
                    c21626919dg4.f4535t.setValue(Boolean.FALSE);
                }
                mainFragment.xV(iLJJIIZ3, iLJIJI);
            }
        };
        mainFragment.s = r0;
        C2208361BOl.LIZ(r0);
    }

    public static final void run$7(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        C1BL8 statusView;
        HunterConfig hunterConfig;
        C1EH0 c1eh0;
        HunterContext hunterContext;
        HunterConfig hunterConfig2;
        C1EH0 c1eh02;
        HunterContainerView this$0 = (HunterContainerView) aRunnableS382S0100000_46.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        HunterContext hunterContext2 = this$0.f;
        if ((hunterContext2 == null || (hunterConfig = hunterContext2.LIZLLL) == null || (c1eh0 = hunterConfig.LIZIZ) == null || !Intrinsics.areEqual(c1eh0.LIZLLL, Boolean.FALSE) || (hunterContext = this$0.f) == null || (hunterConfig2 = hunterContext.LIZLLL) == null || (c1eh02 = hunterConfig2.LIZIZ) == null || !Intrinsics.areEqual(c1eh02.LJ, Boolean.FALSE)) && (statusView = this$0.getStatusView()) != null) {
            statusView.reset();
        }
    }

    public static final void run$4(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        C1BL8 statusView;
        HunterConfig hunterConfig;
        C1EH0 c1eh0;
        HunterContext hunterContext;
        HunterConfig hunterConfig2;
        C1EH0 c1eh02;
        HunterConfig hunterConfig3;
        C1EH0 c1eh03;
        Integer num;
        HunterContainerView this$0 = (HunterContainerView) aRunnableS382S0100000_46.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        HunterContext hunterContext2 = this$0.f;
        if (hunterContext2 != null && (hunterConfig3 = hunterContext2.LIZLLL) != null && (c1eh03 = hunterConfig3.LIZIZ) != null && (num = c1eh03.LIZIZ) != null) {
            this$0.setBackgroundColor(num.intValue());
        }
        HunterContext hunterContext3 = this$0.f;
        if ((hunterContext3 == null || (hunterConfig = hunterContext3.LIZLLL) == null || (c1eh0 = hunterConfig.LIZIZ) == null || !Intrinsics.areEqual(c1eh0.LIZLLL, Boolean.FALSE) || (hunterContext = this$0.f) == null || (hunterConfig2 = hunterContext.LIZLLL) == null || (c1eh02 = hunterConfig2.LIZIZ) == null || !Intrinsics.areEqual(c1eh02.LJ, Boolean.FALSE)) && (statusView = this$0.getStatusView()) != null) {
            statusView.reset();
        }
    }

    public static final void run$8(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        Context context = (Context) aRunnableS382S0100000_46.l0;
        if (IMLVideoChannelService.CC.get().LJIIJJI() != 2) {
            if (C1IIL.LJII()) {
                IPadUIService.Companion companion = IPadUIService.LIZ;
                if (!companion.getInstance().isPad() && !companion.getInstance().isFold() && ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS137S0000000_46(2))).booleanValue()) {
                    return;
                }
            }
            new InitApplog().run(context);
        }
    }

    public static final void run$22(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        FileOutputStream fileOutputStream;
        JSONObject jSONObjectLJFF;
        C2378381Hwn c2378381Hwn = (C2378381Hwn) aRunnableS382S0100000_46.l0;
        C2378381Hwn.LLFII(c2378381Hwn.LJJLIIIIJ, c2378381Hwn.LIZIZ, c2378381Hwn.LJI, c2378381Hwn.LLD);
        C2185631AZa c2185631AZa = c2378381Hwn.LLFF;
        C2378391Hwo c2378391Hwo = c2378381Hwn.LIZIZ;
        C2378241HwZ c2378241HwZ = c2378381Hwn.LJI;
        synchronized (c2185631AZa) {
            if (c2378391Hwo != null && c2378241HwZ != null) {
                if (c2185631AZa.LIZ != null) {
                    String str = c2378391Hwo.LLZLLIL;
                    if (TextUtils.isEmpty(str)) {
                        TTVideoEngineLog.w("EventSaver", "invalid sessionId");
                        return;
                    }
                    ((HashSet) c2185631AZa.LIZIZ).add(str);
                    File file = c2185631AZa.LIZ;
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    try {
                        fileOutputStream = new FileOutputStream(new File(c2185631AZa.LIZ, str));
                        try {
                            jSONObjectLJFF = c2378391Hwo.LJFF(c2378241HwZ);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.tt.log.eve2", "sa", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.tt.log.eve2", "sa", "java/lang/Throwable", ProfileManager.VERSION);
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.log.eve2", "sa", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.tt.log.eve2", "sa", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    if (jSONObjectLJFF == null) {
                        fileOutputStream.close();
                        return;
                    }
                    jSONObjectLJFF.put("manual_save", 1);
                    fileOutputStream.write(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF).getBytes());
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("save event with name: ");
                        sb.append(str);
                        TTVideoEngineLog.d("EventSaver", StringBuilderCache.release(sb));
                    }
                    fileOutputStream.close();
                }
            }
        }
    }

    public static final void run$10(ARunnableS382S0100000_46 aRunnableS382S0100000_46) {
        VEEditor.GET_FRAMES_FLAGS get_frames_flags;
        final C2182511ANa c2182511ANa = (C2182511ANa) aRunnableS382S0100000_46.l0;
        int frameHeight = c2182511ANa.LJIJJLI.getFrameHeight();
        int frameWidth = c2182511ANa.LJIJJLI.getFrameWidth();
        int iRound = Math.round(UIUtils.dip2Px(c2182511ANa.LJJIJIL, 24.0f)) * 2;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEEffectHelper->initCoverView1: ");
        sb.append(frameHeight);
        sb.append(", ");
        sb.append(frameWidth);
        sb.append(", ");
        sb.append(iRound);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        int iCeil = (int) Math.ceil((UIUtils.getScreenWidth(c2182511ANa.LJJIJIL) - iRound) / (frameWidth * 1.0f));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VEEffectHelper->initCoverView2: ");
        sb2.append(iCeil);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb2));
        c2182511ANa.LJIJJLI.setCoverSize(iCeil);
        C0S1H c0s1h = c2182511ANa.LJJIFFI;
        LifecycleOwner lifecycleOwnerLIZLLL = C0R66.LIZLLL(c2182511ANa.LJIJJLI, c2182511ANa.LJJIJIL);
        int coverSize = c2182511ANa.LJIJJLI.getCoverSize();
        if (C720370S7k.LIZ()) {
            if (c2182511ANa.LIZ.isDuet()) {
                get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NORMAL;
            } else {
                get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NOEFFECT;
            }
        } else {
            get_frames_flags = null;
        }
        c2182511ANa.LJJI = new C0S4B(c0s1h, lifecycleOwnerLIZLLL, coverSize, get_frames_flags, "special_effects");
        c2182511ANa.LJJIII = new VideoCoverDataSource(c2182511ANa.LJJI, frameWidth, frameHeight, iCeil);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("VEEffectHelper->initCoverView3: ");
        sb3.append(iCeil);
        sb3.append(", ");
        sb3.append(c2182511ANa.LJIJJLI.getCoverSize());
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb3));
        if (c2182511ANa.LIZ.isMvThemeVideoType()) {
            C1G59.LIZJ(c1776250wDM, "VEEffectHelper->initCoverView4");
            final C05ML c05ml = new C05ML(frameWidth, frameHeight);
            c2182511ANa.LJIJJLI.setAdapter(c05ml);
            MvChooseCoverBitmapCreator mvChooseCoverBitmapCreator = new MvChooseCoverBitmapCreator();
            mvChooseCoverBitmapCreator.setFirstFrameVisibleLiveData(c2182511ANa.LJJJJJL);
            mvChooseCoverBitmapCreator.setFirstFrameBitmapLiveData(c2182511ANa.LJJJJJ);
            mvChooseCoverBitmapCreator.setImgSize(frameWidth, frameHeight);
            mvChooseCoverBitmapCreator.getBitmapList(c2182511ANa.LJJIJIL, c2182511ANa.LJJIFFI, iCeil, new InterfaceC1234480i7X() { // from class: X.0SBX
                @Override // X.InterfaceC1234480i7X
                public final void LIZIZ(List list) {
                    c05ml.LLLLIL(list);
                }
            });
            c2182511ANa.LJIJJLI.setAdapter(c05ml);
        } else {
            C1G59.LIZJ(c1776250wDM, "VEEffectHelper->initCoverView5");
            c2182511ANa.LJIJJLI.setAdapter(new C1AN8(c2182511ANa.LJJIII, frameWidth, frameHeight, c2182511ANa.LJJII.LIZ));
        }
        if (c2182511ANa.LIZ.isMvThemeVideoType() && !c2182511ANa.LIZ.getEditContextModel().isPhotoMvMode()) {
            return;
        }
        c2182511ANa.LJI.postDelayed(new Runnable() { // from class: X.1AMy
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v21, types: [X.1AMz] */
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                final C2182511ANa c2182511ANa2 = c2182511ANa;
                C0S1H c0s1h2 = c2182511ANa2.LJJIFFI;
                if (c0s1h2 == null) {
                    C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("VEEffectHelper activity is finishing ");
                    sb4.append(c2182511ANa2.LJJIJIL.isFinishing());
                    C1G59.LJI(c1776250wDM2, StringBuilderCache.release(sb4));
                    return;
                }
                int iLJJJJI = c0s1h2.LJJJJI();
                c2182511ANa2.LJJ = (CutMultiVideoViewModel) C0R63.LIZ(c2182511ANa2.LJIL, c2182511ANa2.LJJIJIL, null).get(CutMultiVideoViewModel.class);
                int i = 0;
                c2182511ANa2.LJIL.setCanEdit(false);
                c2182511ANa2.LJIL.setMinVideoLength(1000L);
                c2182511ANa2.LJIL.setMaxVideoLength(iLJJJJI);
                CutMultiVideoViewModel cutMultiVideoViewModel = c2182511ANa2.LJJ;
                if (!c2182511ANa2.LIZ.isMvThemeVideoType() && !c2182511ANa2.LIZ.isSmartMovieType()) {
                    z = false;
                } else {
                    z = true;
                }
                cutMultiVideoViewModel.l = z;
                c2182511ANa2.LJJ.f12377m = iLJJJJI;
                C1776250wDM c1776250wDM3 = C1776250wDM.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("initCutTimeView video duration is ");
                sb5.append(c2182511ANa2.LJJIFFI.getDuration());
                C1G59.LJIJ(c1776250wDM3, StringBuilderCache.release(sb5));
                c2182511ANa2.LJIL.setVeEditor(c2182511ANa2.LJJIFFI);
                List<MediaModel> medias = c2182511ANa2.LIZ.getMediaModelList();
                C2182381AMn c2182381AMn = new C2182381AMn();
                c2182381AMn.LIZIZ = false;
                ((ArrayList) c2182381AMn.LIZ).add(new InterfaceC2182371AMm(c2182511ANa2.LJJIJIL, new AObjectS523S0100000_46(c2182511ANa2, 0), new AObjectS334S0100000_46(c2182511ANa2, 0), new Function5() { // from class: X.1AMz
                    /* JADX WARN: Removed duplicated region for block: B:19:0x0063 A[PHI: r1
                      0x0063: PHI (r1v6 float) = (r1v5 float), (r1v9 float) binds: [B:17:0x0060, B:8:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:9:0x0040 A[PHI: r1
                      0x0040: PHI (r1v7 float) = (r1v5 float), (r1v9 float) binds: [B:17:0x0060, B:8:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // kotlin.jvm.functions.Function5
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12, java.lang.Object r13, java.lang.Object r14, java.lang.Object r15) {
                        /*
                            r10 = this;
                            X.1ANa r0 = r1
                            java.lang.Boolean r11 = (java.lang.Boolean) r11
                            java.lang.Float r12 = (java.lang.Float) r12
                            java.lang.Float r13 = (java.lang.Float) r13
                            java.lang.Integer r14 = (java.lang.Integer) r14
                            java.lang.Float r15 = (java.lang.Float) r15
                            com.ss.android.ugc.aweme.effect.EffectPointModel r8 = r0.LJJIL
                            X.0S1H r0 = r0.LJJIFFI
                            int r9 = r0.LJJJJI()
                            boolean r7 = r11.booleanValue()
                            float r6 = r12.floatValue()
                            float r5 = r13.floatValue()
                            int r4 = r14.intValue()
                            float r3 = r15.floatValue()
                            r2 = 0
                            if (r8 == 0) goto L6b
                            java.lang.String r1 = r8.getKey()
                        L2f:
                            java.lang.String r0 = "2"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto L49
                            int r0 = X.C1ANX.LIZ
                            int r0 = r0 - r9
                            int r0 = r0 / 2
                            float r1 = (float) r0
                            float r1 = r1 / r3
                            if (r7 == 0) goto L63
                        L40:
                            float r0 = (float) r4
                            float r5 = r5 - r0
                            float r6 = r5 - r1
                        L44:
                            java.lang.Float r0 = java.lang.Float.valueOf(r6)
                            return r0
                        L49:
                            if (r8 == 0) goto L4f
                            java.lang.String r2 = r8.getKey()
                        L4f:
                            java.lang.String r0 = "3"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                            if (r0 == 0) goto L67
                            int r0 = X.C1ANX.LIZ
                            int r0 = r0 - r9
                            float r1 = (float) r0
                            r0 = 1056964608(0x3f000000, float:0.5)
                            float r1 = r1 * r0
                            float r1 = r1 / r0
                            float r1 = r1 / r3
                            if (r7 == 0) goto L63
                            goto L40
                        L63:
                            float r0 = (float) r4
                            float r6 = r6 + r0
                            float r6 = r6 + r1
                            goto L44
                        L67:
                            if (r7 != 0) goto L44
                            r6 = r5
                            goto L44
                        L6b:
                            r1 = r2
                            goto L2f
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2182501AMz.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                }) { // from class: X.1AMx
                    public final FragmentActivity LIZ;
                    public final Function0<Boolean> LIZIZ;
                    public final Function1<Float, Long> LIZJ;
                    public final Function5<Boolean, Float, Float, Integer, Float, Float> LIZLLL;
                    public boolean LJ;

                    @Override // X.InterfaceC2182371AMm
                    public final String getName() {
                        String simpleName = C2182481AMx.class.getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        return simpleName;
                    }

                    @Override // X.InterfaceC2182371AMm
                    public final C970210bFI LIZ() {
                        Float fValueOf = Float.valueOf(0.0f);
                        return new C970210bFI(2, new Pair(fValueOf, fValueOf));
                    }

                    @Override // X.InterfaceC2182371AMm
                    public final C970210bFI LIZIZ(float f, float f2, float f3, int i2) {
                        return LIZLLL(f, f2, f3, i2, true);
                    }

                    @Override // X.InterfaceC2182371AMm
                    public final C970210bFI LIZJ(float f, float f2, float f3, int i2) {
                        return LIZLLL(f2, f, f3, i2, false);
                    }

                    {
                        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
                        Intrinsics.checkNotNullParameter(isInTimeEffectTab, "isInTimeEffectTab");
                        Intrinsics.checkNotNullParameter(getTimeEffectDuration, "getTimeEffectDuration");
                        Intrinsics.checkNotNullParameter(calculateDefaultSlidePosition, "calculateDefaultSlidePosition");
                        this.LIZ = mActivity;
                        this.LIZIZ = isInTimeEffectTab;
                        this.LIZJ = getTimeEffectDuration;
                        this.LIZLLL = calculateDefaultSlidePosition;
                        this.LJ = true;
                    }

                    public final C970210bFI LIZLLL(float f, float f2, float f3, int i2, boolean z2) {
                        Pair pair;
                        String string;
                        boolean zBooleanValue = this.LIZIZ.invoke().booleanValue();
                        Float fValueOf = Float.valueOf(0.0f);
                        if (zBooleanValue) {
                            if (!C1ANX.LIZJ(this.LIZJ.invoke(Float.valueOf(Math.abs((f2 - f) - i2) * f3)).longValue())) {
                                pair = new Pair(Boolean.FALSE, fValueOf);
                            } else {
                                pair = new Pair(Boolean.TRUE, Float.valueOf(this.LIZLLL.invoke(Boolean.valueOf(z2), Float.valueOf(f), Float.valueOf(f2), Integer.valueOf(i2), Float.valueOf(f3)).floatValue()));
                            }
                        } else {
                            pair = new Pair(Boolean.FALSE, fValueOf);
                        }
                        if (((Boolean) pair.getFirst()).booleanValue()) {
                            if (this.LJ) {
                                C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                                FragmentActivity fragmentActivity = this.LIZ;
                                c1773190w8Q.getClass();
                                if (fragmentActivity != null) {
                                    string = fragmentActivity.getString(R.string.__res_0x7f112a83);
                                } else {
                                    string = null;
                                }
                                new CukaieToast(fragmentActivity, string, 0, 3).LIZ();
                                this.LJ = false;
                            }
                        } else {
                            this.LJ = true;
                        }
                        if (((Boolean) pair.getFirst()).booleanValue()) {
                            return new C970210bFI(1, pair.getSecond());
                        }
                        return new C970210bFI(2, fValueOf);
                    }
                });
                c2182511ANa2.LJIL.setViewConfig(c2182381AMn);
                if (c2182511ANa2.LIZ.getVideoEditorType() == 13) {
                    C2182341AMj.LIZ(c2182511ANa2.LJIL, c2182511ANa2.LJJIJIL, c2182511ANa2.LJJ, c2182511ANa2.LJJIII);
                } else if (c2182511ANa2.LIZ.isMultiVideoEdit()) {
                    VideoEditView videoEditView = c2182511ANa2.LJIL;
                    FragmentActivity fragmentActivity = c2182511ANa2.LJJIJIL;
                    Intrinsics.checkNotNullParameter(medias, "medias");
                    ArrayList arrayListLIZIZ = C702830Rao.LIZIZ(medias, true, null, false, 12);
                    CutMultiVideoViewModel cutMultiVideoViewModel2 = c2182511ANa2.LJJ;
                    videoEditView.M = c2182511ANa2.LJJIII;
                    if (arrayListLIZIZ.size() > 1) {
                        i = 1;
                    }
                    videoEditView.LJ(fragmentActivity, cutMultiVideoViewModel2, arrayListLIZIZ, i);
                    c2182511ANa2.LJIL.setMvThemeVideoType(c2182511ANa2.LIZ.isMvThemeVideoType());
                } else {
                    VideoEditView videoEditView2 = c2182511ANa2.LJIL;
                    FragmentActivity fragmentActivity2 = c2182511ANa2.LJJIJIL;
                    CutMultiVideoViewModel cutMultiVideoViewModel3 = c2182511ANa2.LJJ;
                    videoEditView2.M = c2182511ANa2.LJJIII;
                    videoEditView2.N = false;
                    videoEditView2.LJJIJLIJ(fragmentActivity2, cutMultiVideoViewModel3, medias);
                    c2182511ANa2.LJIL.setMvThemeVideoType(c2182511ANa2.LIZ.isMvThemeVideoType());
                }
                c2182511ANa2.LJIL.setPointerType(2);
                c2182511ANa2.LJIL.getVideoEditViewModel().e.observe(c2182511ANa2.LJII, new AObserverS273S0100000_46(c2182511ANa2, 9));
                c2182511ANa2.LJIL.getVideoEditViewModel().j.observe(c2182511ANa2.LJII, new AObserverS273S0100000_46(c2182511ANa2, 10));
                c2182511ANa2.LJIL.getVideoEditViewModel().h.observe(c2182511ANa2.LJII, new AObserverS273S0100000_46(c2182511ANa2, 11));
                c2182511ANa2.LJIL.getVideoEditViewModel().i.observe(c2182511ANa2.LJII, new AObserverS273S0100000_46(c2182511ANa2, 12));
                c2182511ANa2.LJIL.getVideoEditViewModel().f.observe(c2182511ANa2.LJII, new AObserverS273S0100000_46(c2182511ANa2, 13));
                c2182511ANa2.LJIL.getVideoEditViewModel().g.observe(c2182511ANa2.LJII, new AObserverS273S0100000_46(c2182511ANa2, 14));
                c2182511ANa2.LJIL.getVideoEditViewModel().b.observe(c2182511ANa2.LJII, new AObserverS273S0100000_46(c2182511ANa2, 4));
                c2182511ANa2.LJIL.getVideoEditViewModel().d.observe(c2182511ANa2.LJII, new AObserverS273S0100000_46(c2182511ANa2, 5));
                c2182511ANa2.LJJJI.LIZ(iLJJJJI);
            }
        }, 50L);
    }

    public ARunnableS382S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
