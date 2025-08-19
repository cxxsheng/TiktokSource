package Y;

import X.AbstractC20930516oe;
import X.AbstractC212786188v;
import X.AnonymousClass1711;
import X.C1486680ogJ;
import X.C15979067i;
import X.C1638160scd;
import X.C176P;
import X.C177H;
import X.C17G4;
import X.C17SB;
import X.C20875216fj;
import X.C20875516fm;
import X.C20875616fn;
import X.C20880716gc;
import X.C20891816iP;
import X.C20895816j3;
import X.C20910916lU;
import X.C20916016mJ;
import X.C20920316n0;
import X.C20920416n1;
import X.C20930316oc;
import X.C20940316qE;
import X.C20945816r7;
import X.C20953416sL;
import X.C20953816sP;
import X.C20958016t5;
import X.C20959116tG;
import X.C20965816uL;
import X.C20981316wq;
import X.C20982316x0;
import X.C20991216yR;
import X.C20992916yi;
import X.C210034170z;
import X.C210166176b;
import X.C21075717Su;
import X.C21126817fD;
import X.C21180317nq;
import X.C21200817r9;
import X.C21211017sn;
import X.C21215217tT;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1702406ep;
import X.InterfaceC20886316hW;
import X.InterfaceC20891116iI;
import X.InterfaceC20896116j6;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20905216kZ;
import X.InterfaceC20920216mz;
import X.InterfaceC20941316qO;
import X.InterfaceC20946216rB;
import X.InterfaceC210136174x;
import X.InterfaceC21071517Re;
import X.InterfaceC21097617aV;
import X.InterfaceC21132617g9;
import X.InterfaceC907550ZcE;
import android.animation.ValueAnimator;
import android.os.Handler;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.viewmodel.AcbAnnounceVM;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel;
import com.bytedance.android.live.broadcast.viewmodel.GroupChooseVM;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.widget.GameHonorEffectWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.lottery.LotteryIMDataSource;
import com.bytedance.android.live.recharge.widget.TreasureBoxCircleProgressView;
import com.bytedance.android.live.revlink.impl.intercomment.InteractCommentDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.LinkAudioPunishContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkStateMachineController;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkLinkGameContext;
import com.bytedance.android.live.revlink.impl.multianchor.connect.RelinkBackendService;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorPkLaunchDialogNew;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorPersonalPkLaunchDialogV2;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkLaunchDialogV2;
import com.bytedance.android.live.revlink.impl.pk.linkout.PkAudienceLoadDataContext;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkReserveBattleDataContext;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.end.vip.repos.RestartLiveStateRepository;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentDataContext;
import com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.xiaomi.push.BuildConfig;
import io.reactivex.CompletableEmitter;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public class AActionS602S0100000_43 implements Action {
    public final int $t;
    public Object l0;

    public static final void run$19(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((MultiAnchorPkLaunchDialogNew) aActionS602S0100000_43.l0).dismiss();
    }

    public static final void run$24(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((MultiAnchorPersonalPkLaunchDialogV2) aActionS602S0100000_43.l0).dismiss();
    }

    public static final void run$25(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((MultiAnchorTeamPkLaunchDialogV2) aActionS602S0100000_43.l0).dismiss();
    }

    public static final void run$40(AActionS602S0100000_43 aActionS602S0100000_43) {
        PkDoubleAnchorDataContext.Zk1((PkDoubleAnchorDataContext) aActionS602S0100000_43.l0);
    }

    @Override // io.reactivex.functions.Action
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
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
            case 31:
                run$31(this);
                break;
            case 32:
                run$32(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                run$33(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                run$34(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                run$35(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                run$36(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                run$37(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                run$38(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                run$39(this);
                break;
            case 40:
                run$40(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                run$41(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                run$42(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                run$43(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                run$44(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                run$45(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                run$46(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                run$47(this);
                break;
            case 48:
                run$48(this);
                break;
            case 49:
                run$49(this);
                break;
            case 50:
                run$50(this);
                break;
            case 51:
                run$51(this);
                break;
            case 52:
                run$52(this);
                break;
            case 53:
                run$53(this);
                break;
            case 54:
                run$54(this);
                break;
            case 55:
                run$55(this);
                break;
            case 56:
                run$56(this);
                break;
            case 57:
                run$57(this);
                break;
            case 58:
                run$58(this);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                run$59(this);
                break;
            case 60:
                run$60(this);
                break;
        }
    }

    public static final void run$12(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((ValueAnimator) aActionS602S0100000_43.l0).cancel();
    }

    public static final void run$16(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((Ref.ObjectRef) aActionS602S0100000_43.l0).element = null;
    }

    public static final void run$33(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((Disposable) aActionS602S0100000_43.l0).dispose();
    }

    public static final void run$42(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((HybridDialog) aActionS602S0100000_43.l0).close();
    }

    public static final void run$51(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((Function0) aActionS602S0100000_43.l0).invoke();
    }

    public static final void run$52(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((Function0) aActionS602S0100000_43.l0).invoke();
    }

    public static final void run$53(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((InterfaceC21132617g9) aActionS602S0100000_43.l0).close();
    }

    public static final void run$54(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((Function0) aActionS602S0100000_43.l0).invoke();
    }

    public static final void run$55(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((Function0) aActionS602S0100000_43.l0).invoke();
    }

    public static final void run$56(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((Function0) aActionS602S0100000_43.l0).invoke();
    }

    public static final void run$7(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((GameHonorEffectWidget) aActionS602S0100000_43.l0).Ig();
    }

    public static final void run$9(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((CompletableEmitter) aActionS602S0100000_43.l0).onComplete();
    }

    public static final void run$10(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((C17SB) ((InterfaceC21071517Re) aActionS602S0100000_43.l0)).LJ();
    }

    public static final void run$11(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((C21211017sn) aActionS602S0100000_43.l0).LIZIZ.setDragCallback(null);
    }

    public static final void run$2(AActionS602S0100000_43 aActionS602S0100000_43) {
        Disposable disposable = ((GroupChooseVM) aActionS602S0100000_43.l0).f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$20(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((SingleEmitter) aActionS602S0100000_43.l0).onSuccess(Unit.INSTANCE);
    }

    public static final void run$21(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((SingleEmitter) aActionS602S0100000_43.l0).onSuccess(Unit.INSTANCE);
    }

    public static final void run$26(AActionS602S0100000_43 aActionS602S0100000_43) {
        Disposable disposable = ((C20875616fn) aActionS602S0100000_43.l0).f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$27(AActionS602S0100000_43 aActionS602S0100000_43) {
        InterfaceC210136174x interfaceC210136174x = ((C176P) aActionS602S0100000_43.l0).l;
        if (interfaceC210136174x != null) {
            interfaceC210136174x.dismiss();
        }
    }

    public static final void run$28(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((C21180317nq) aActionS602S0100000_43.l0).LIZLLL = C21075717Su.LIZIZ();
    }

    public static final void run$29(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((C21180317nq) aActionS602S0100000_43.l0).LIZLLL = C21075717Su.LIZIZ();
    }

    public static final void run$31(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((LinkAudioPunishContext) aActionS602S0100000_43.l0).d.dispose();
    }

    public static final void run$46(AActionS602S0100000_43 aActionS602S0100000_43) {
        C20940316qE c20940316qE = (C20940316qE) aActionS602S0100000_43.l0;
        InterfaceC20920216mz interfaceC20920216mz = c20940316qE.R;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(1, c20940316qE.T);
        }
    }

    public static final void run$47(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((PkReserveBattleDataContext) aActionS602S0100000_43.l0).g.dispose();
    }

    public static final void run$49(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((C20910916lU) aActionS602S0100000_43.l0).c.dispose();
    }

    public static final void run$57(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((C20875516fm) aActionS602S0100000_43.l0).d.dispose();
    }

    public static final void run$59(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((RelinkBackendService) aActionS602S0100000_43.l0).d.clear();
    }

    public static final void run$0(AActionS602S0100000_43 aActionS602S0100000_43) {
        Disposable disposable = ((AnnouncementDataSource) aActionS602S0100000_43.l0).f;
        if (disposable != null) {
            disposable.dispose();
        }
        ((AnnouncementDataSource) aActionS602S0100000_43.l0).e.clear();
    }

    public static final void run$1(AActionS602S0100000_43 aActionS602S0100000_43) {
        Disposable disposable = ((AcbAnnounceVM) aActionS602S0100000_43.l0).e;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = ((AcbAnnounceVM) aActionS602S0100000_43.l0).f;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public static final void run$13(AActionS602S0100000_43 aActionS602S0100000_43) {
        IMessageManager iMessageManager = ((RestartLiveStateRepository) aActionS602S0100000_43.l0).e;
        if (iMessageManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imManager");
            iMessageManager = null;
        }
        iMessageManager.release();
    }

    public static final void run$18(AActionS602S0100000_43 aActionS602S0100000_43) {
        InteractCommentDataContext interactCommentDataContext = (InteractCommentDataContext) aActionS602S0100000_43.l0;
        interactCommentDataContext.e.dispose();
        Disposable disposable = interactCommentDataContext.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$22(AActionS602S0100000_43 aActionS602S0100000_43) {
        PkAudienceLoadDataContext pkAudienceLoadDataContext = (PkAudienceLoadDataContext) aActionS602S0100000_43.l0;
        C20880716gc c20880716gc = pkAudienceLoadDataContext.r;
        Disposable disposable = c20880716gc.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        c20880716gc.LIZ = null;
        pkAudienceLoadDataContext.f6114t.dispose();
    }

    public static final void run$23(AActionS602S0100000_43 aActionS602S0100000_43) {
        C20992916yi c20992916yi = (C20992916yi) aActionS602S0100000_43.l0;
        C20991216yR c20991216yR = c20992916yi.c;
        if (c20991216yR != null) {
            c20991216yR.LLLLII();
        }
        c20992916yi.d.dispose();
    }

    public static final void run$3(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((AbstractC212786188v) aActionS602S0100000_43.l0).f.clear();
        ((AbstractC212786188v) aActionS602S0100000_43.l0).cl1();
    }

    public static final void run$30(AActionS602S0100000_43 aActionS602S0100000_43) {
        C21200817r9 c21200817r9 = (C21200817r9) aActionS602S0100000_43.l0;
        TreasureBoxCircleProgressView treasureBoxCircleProgressView = c21200817r9.e;
        if (treasureBoxCircleProgressView != null) {
            treasureBoxCircleProgressView.setVisibility(8);
        }
        HSImageView hSImageView = c21200817r9.f;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJIJI(hSImageView);
        }
        HSImageView hSImageView2 = c21200817r9.g;
        if (hSImageView2 != null) {
            C1638160scd.LJ(hSImageView2);
        }
        c21200817r9.LJIL();
    }

    public static final void run$34(AActionS602S0100000_43 aActionS602S0100000_43) {
        C20920416n1 c20920416n1 = (C20920416n1) aActionS602S0100000_43.l0;
        c20920416n1.b.removeObserver(c20920416n1.h);
        c20920416n1.c.clear();
    }

    public static final void run$35(AActionS602S0100000_43 aActionS602S0100000_43) {
        C20920316n0 c20920316n0 = (C20920316n0) aActionS602S0100000_43.l0;
        c20920316n0.c.removeObserver(c20920316n0.f4320m);
        c20920316n0.k.clear();
    }

    public static final void run$37(AActionS602S0100000_43 aActionS602S0100000_43) {
        C20930316oc c20930316oc = (C20930316oc) aActionS602S0100000_43.l0;
        Disposable disposable = c20930316oc.f;
        if (disposable != null) {
            disposable.dispose();
        }
        C21223317um.LIZ("PkBaseTimeDataContext", "onCleared");
        c20930316oc.g.dispose();
    }

    public static final void run$38(AActionS602S0100000_43 aActionS602S0100000_43) {
        C20959116tG c20959116tG = (C20959116tG) aActionS602S0100000_43.l0;
        c20959116tG.e.removeObserver(c20959116tG.l);
        c20959116tG.c.removeObserver(c20959116tG.f4332m);
        c20959116tG.f.clear();
    }

    public static final void run$4(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((AnnounceChooseViewModel) aActionS602S0100000_43.l0).pl1().setValue(Boolean.FALSE);
        Disposable disposable = ((AnnounceChooseViewModel) aActionS602S0100000_43.l0).E;
        if (disposable != null) {
            disposable.isDisposed();
            disposable.dispose();
        }
    }

    public static final void run$5(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((AnnounceChooseViewModel) aActionS602S0100000_43.l0).pl1().setValue(Boolean.FALSE);
        Disposable disposable = ((AnnounceChooseViewModel) aActionS602S0100000_43.l0).E;
        if (disposable != null) {
            disposable.isDisposed();
            disposable.dispose();
        }
    }

    public static final void run$50(AActionS602S0100000_43 aActionS602S0100000_43) {
        C20965816uL c20965816uL = (C20965816uL) aActionS602S0100000_43.l0;
        c20965816uL.b.removeObserver(c20965816uL.n);
        c20965816uL.c.removeObserver(c20965816uL.f4333m);
        c20965816uL.l.clear();
    }

    public static final void run$6(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((AnnounceSettingViewModel) aActionS602S0100000_43.l0).ol1().setValue(Boolean.FALSE);
        Disposable disposable = ((AnnounceSettingViewModel) aActionS602S0100000_43.l0).E;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$60(AActionS602S0100000_43 aActionS602S0100000_43) {
        MutableLiveData mutableLiveDataCg;
        RevLinkMultiChannelDataContext revLinkMultiChannelDataContext = (RevLinkMultiChannelDataContext) aActionS602S0100000_43.l0;
        InterfaceC20920216mz interfaceC20920216mz = revLinkMultiChannelDataContext.f;
        if (interfaceC20920216mz != null && (mutableLiveDataCg = interfaceC20920216mz.Cg()) != null) {
            mutableLiveDataCg.removeObserver(revLinkMultiChannelDataContext.h);
        }
        revLinkMultiChannelDataContext.i.dispose();
    }

    public static final void run$8(AActionS602S0100000_43 aActionS602S0100000_43) {
        ((LotteryIMDataSource) aActionS602S0100000_43.l0).h.onComplete();
        ((LotteryIMDataSource) aActionS602S0100000_43.l0).f.onComplete();
    }

    public static final void run$14(AActionS602S0100000_43 aActionS602S0100000_43) {
        InterfaceC21097617aV interfaceC21097617aV = C21126817fD.LIZ;
        String md5 = ((C21215217tT) aActionS602S0100000_43.l0).LIZJ;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Intrinsics.checkNotNullParameter(md5, "md5");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_use_time_");
        sb.append(md5);
        C21126817fD.LIZ.LIZLLL(jCurrentTimeMillis, StringBuilderCache.release(sb));
    }

    public static final void run$15(AActionS602S0100000_43 aActionS602S0100000_43) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        RoomContext roomContext = ((MediaInteractCommentDataContext) aActionS602S0100000_43.l0).c;
        if (roomContext != null && (interfaceC1702406epLJIIL = roomContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener((MediaInteractCommentDataContext) aActionS602S0100000_43.l0);
        }
        ((MediaInteractCommentDataContext) aActionS602S0100000_43.l0).e.dispose();
        Disposable disposable = ((MediaInteractCommentDataContext) aActionS602S0100000_43.l0).d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$41(AActionS602S0100000_43 aActionS602S0100000_43) {
        InterfaceC20891116iI interfaceC20891116iIU2;
        PkDoubleAudienceDataContext pkDoubleAudienceDataContext = (PkDoubleAudienceDataContext) aActionS602S0100000_43.l0;
        InterfaceC20901816k1 interfaceC20901816k1 = pkDoubleAudienceDataContext.f;
        if (interfaceC20901816k1 != null && (interfaceC20891116iIU2 = interfaceC20901816k1.U2()) != null) {
            interfaceC20891116iIU2.LIZJ();
        }
        C20891816iP c20891816iP = pkDoubleAudienceDataContext.q;
        c20891816iP.LJIIJJI = null;
        c20891816iP.LJIIJ.clear();
        pkDoubleAudienceDataContext.h.clear();
    }

    public static final void run$44(AActionS602S0100000_43 aActionS602S0100000_43) {
        InterfaceC20946216rB interfaceC20946216rBNI;
        PkLinkBizDataContext pkLinkBizDataContext = (PkLinkBizDataContext) aActionS602S0100000_43.l0;
        InterfaceC20920216mz interfaceC20920216mz = pkLinkBizDataContext.R;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(1, pkLinkBizDataContext.G3);
        }
        C20945816r7 c20945816r7 = pkLinkBizDataContext.C3;
        if (c20945816r7 != null) {
            C17G4 c17g4 = pkLinkBizDataContext.o;
            if (c17g4 != null && (interfaceC20946216rBNI = c17g4.NI()) != null) {
                interfaceC20946216rBNI.LJIIIIZZ(c20945816r7);
            }
            pkLinkBizDataContext.C3 = null;
        }
        InterfaceC20941316qO interfaceC20941316qO = pkLinkBizDataContext.i;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJII(pkLinkBizDataContext.S);
        }
        pkLinkBizDataContext.il1("onCleared", false);
        pkLinkBizDataContext.p.dispose();
    }

    public static final void run$45(AActionS602S0100000_43 aActionS602S0100000_43) {
        MutableLiveData mutableLiveDataCg;
        PkPrecisionMatchDataContext pkPrecisionMatchDataContext = (PkPrecisionMatchDataContext) aActionS602S0100000_43.l0;
        InterfaceC20920216mz interfaceC20920216mz = pkPrecisionMatchDataContext.u;
        if (interfaceC20920216mz != null && (mutableLiveDataCg = interfaceC20920216mz.Cg()) != null) {
            mutableLiveDataCg.removeObserver(pkPrecisionMatchDataContext.v);
        }
        AnonymousClass1711 anonymousClass1711LIZ = AnonymousClass1711.LIZIZ.LIZ();
        C210034170z listener = pkPrecisionMatchDataContext.y;
        anonymousClass1711LIZ.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) anonymousClass1711LIZ.LIZ).contains(listener)) {
            ((ArrayList) anonymousClass1711LIZ.LIZ).remove(listener);
        }
        pkPrecisionMatchDataContext.Gb0();
        pkPrecisionMatchDataContext.g.dispose();
    }

    public static final void run$48(AActionS602S0100000_43 aActionS602S0100000_43) {
        PkAutoMatchDataContext pkAutoMatchDataContext = (PkAutoMatchDataContext) aActionS602S0100000_43.l0;
        pkAutoMatchDataContext.bl1(AutoMatchSource.Manual);
        pkAutoMatchDataContext.cl1();
        InterfaceC20920216mz interfaceC20920216mz = pkAutoMatchDataContext.P;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(1, pkAutoMatchDataContext.Q);
        }
        C20982316x0 c20982316x0B0 = pkAutoMatchDataContext.b0();
        if (c20982316x0B0 != null) {
            C20981316wq listener = pkAutoMatchDataContext.R;
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (((ArrayList) c20982316x0B0.LIZIZ).contains(listener)) {
                ((ArrayList) c20982316x0B0.LIZIZ).remove(listener);
            }
        }
        pkAutoMatchDataContext.f.dispose();
    }

    public static final void run$58(AActionS602S0100000_43 aActionS602S0100000_43) {
        C210166176b c210166176b = (C210166176b) aActionS602S0100000_43.l0;
        c210166176b.d.dispose();
        if (c210166176b.b != null) {
            Handler handler = (Handler) c210166176b.c.getValue();
            C177H c177h = c210166176b.b;
            Intrinsics.checkNotNull(c177h);
            QmiHandler.removeCallbacks2(handler, c177h);
            c210166176b.b = null;
        }
        ((LinkedList) c210166176b.e).clear();
    }

    public static final void run$32(AActionS602S0100000_43 aActionS602S0100000_43) {
        PkBaseDataContext pkBaseDataContext = (PkBaseDataContext) aActionS602S0100000_43.l0;
        AbstractC20930516oe abstractC20930516oeCl1 = pkBaseDataContext.cl1();
        abstractC20930516oeCl1.getClass();
        if ((abstractC20930516oeCl1 instanceof C20958016t5) && !pkBaseDataContext.c) {
            pkBaseDataContext.gl1();
        }
        PkStateMachineController pkStateMachineController = pkBaseDataContext.p;
        pkStateMachineController.LJIIIIZZ.e.removeObserver(pkStateMachineController.LJIIJ);
        pkStateMachineController.LJIIIIZZ.onCleared();
        pkStateMachineController.LJIIL.dispose();
        pkStateMachineController.LJIIIZ = null;
        PkAnchorLauncher pkAnchorLauncher = pkBaseDataContext.l;
        if (pkAnchorLauncher != null) {
            pkAnchorLauncher.LJIIIZ.dispose();
        }
        C20916016mJ c20916016mJ = pkBaseDataContext.f6075m;
        if (c20916016mJ != null) {
            c20916016mJ.LJ.dispose();
        }
        pkBaseDataContext.r.removeObserver(pkBaseDataContext.Q);
        pkBaseDataContext.Ia0().removeObserver(pkBaseDataContext.R);
        pkBaseDataContext.F.onCleared();
        pkBaseDataContext.E.onCleared();
        pkBaseDataContext.D.onCleared();
        pkBaseDataContext.C.onCleared();
        pkBaseDataContext.V0.dispose();
        pkBaseDataContext.G.setValue("");
        if (!pkBaseDataContext.c) {
            ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).clearBattlePropCardMessageQueue();
        }
    }

    public static final void run$36(AActionS602S0100000_43 aActionS602S0100000_43) {
        NextLiveData<Boolean> nextLiveDataR60;
        NextLiveData<Boolean> nextLiveDataIsHugeRewardPk;
        NextLiveData<Boolean> nextLiveDataXN;
        C20895816j3 c20895816j3 = (C20895816j3) aActionS602S0100000_43.l0;
        ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).removeGiftSendResultListener(c20895816j3.p);
        c20895816j3.b.removeObserver(c20895816j3.r);
        InterfaceC20896516jA interfaceC20896516jA = c20895816j3.d;
        if (interfaceC20896516jA != null && (nextLiveDataXN = interfaceC20896516jA.XN()) != null) {
            nextLiveDataXN.setValue(Boolean.FALSE);
        }
        InterfaceC20896516jA interfaceC20896516jA2 = c20895816j3.d;
        if (interfaceC20896516jA2 != null && (nextLiveDataIsHugeRewardPk = interfaceC20896516jA2.isHugeRewardPk()) != null) {
            nextLiveDataIsHugeRewardPk.setValue(Boolean.FALSE);
        }
        InterfaceC20896516jA interfaceC20896516jA3 = c20895816j3.d;
        if (interfaceC20896516jA3 != null && (nextLiveDataR60 = interfaceC20896516jA3.R60()) != null) {
            nextLiveDataR60.setValue(Boolean.FALSE);
        }
        c20895816j3.q.clear();
    }

    public static final void run$39(AActionS602S0100000_43 aActionS602S0100000_43) {
        PkDoubleDataContext pkDoubleDataContext = (PkDoubleDataContext) aActionS602S0100000_43.l0;
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2 = pkDoubleDataContext.l.n;
        if (anchorLinkUserCenterV2 != null) {
            anchorLinkUserCenterV2.LJII(pkDoubleDataContext.f6082Y);
        }
        pkDoubleDataContext.V.onCleared();
        pkDoubleDataContext.R.onCleared();
        AObjectS180S0100000_43 newObserver = pkDoubleDataContext.f6081X;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).unRegisterPkGuestLynxDataObserver(newObserver);
        ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).eG(pkDoubleDataContext);
        pkDoubleDataContext.l.z.setValue(null);
        pkDoubleDataContext.l.A.setValue(null);
        pkDoubleDataContext.l.B.setValue(null);
        pkDoubleDataContext.k.dispose();
    }

    public static final void run$43(AActionS602S0100000_43 aActionS602S0100000_43) {
        C17G4 roomContext;
        C17G4 roomContext2;
        C20875216fj c20875216fjF0;
        PkLinkGameContext pkLinkGameContext = (PkLinkGameContext) aActionS602S0100000_43.l0;
        if (pkLinkGameContext.e == IProfitGameStatusMessage.GameStatus.BizStart.ordinal()) {
            InterfaceC20901816k1 interfaceC20901816k1 = pkLinkGameContext.b;
            if (interfaceC20901816k1 != null && (c20875216fjF0 = interfaceC20901816k1.F0()) != null) {
                c20875216fjF0.LIZIZ(7, "game_link", 0L, "", pkLinkGameContext.b.N().LIZJ());
            }
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
            if (interfaceC1487320ohL != null && (roomContext2 = interfaceC1487320ohL.getRoomContext()) != null) {
                roomContext2.yh1(new Pair<>(Integer.valueOf(pkLinkGameContext.e), MapsKt__MapsKt.toMap(pkLinkGameContext.h)));
            }
        } else {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1487320ohL interfaceC1487320ohL2 = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
            if (interfaceC1487320ohL2 != null && (roomContext = interfaceC1487320ohL2.getRoomContext()) != null) {
                roomContext.yh1(null);
            }
        }
        pkLinkGameContext.c.dispose();
    }

    public static final void run$17(AActionS602S0100000_43 aActionS602S0100000_43) {
        InterfaceC907550ZcE interfaceC907550ZcEDl1;
        C20953416sL c20953416sL = (C20953416sL) aActionS602S0100000_43.l0;
        c20953416sL.e.clear();
        C21223317um.LIZLLL("RevLinkWindowRegionContext", BuildConfig.BUILD_TYPE);
        c20953416sL.al1();
        c20953416sL.Zk1();
        if (c20953416sL.s) {
            C21223317um.LIZLLL("RevLinkWindowRegionContext", "releaseRenderFilterForPlayer");
            ((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).releaseEffect();
            c20953416sL.s = false;
        }
        if (c20953416sL.r && (interfaceC907550ZcEDl1 = c20953416sL.dl1()) != null) {
            C21223317um.LIZLLL("RevLinkWindowRegionContext", "releaseRenderFilterForLiveCore");
            interfaceC907550ZcEDl1.release();
            c20953416sL.r = false;
        }
        c20953416sL.n.clear();
        ((LiveData) c20953416sL.i.getValue()).setValue(null);
        ((LiveData) c20953416sL.k.getValue()).setValue(null);
        c20953416sL.o.clear();
        Iterator<Observer<Map<String, C20953816sP>>> it = c20953416sL.el1().iterator();
        while (it.hasNext()) {
            ((LiveData) c20953416sL.i.getValue()).removeObserver(it.next());
        }
        c20953416sL.el1().clear();
        ((HashMap) c20953416sL.h).clear();
        Iterator it2 = ((HashSet) c20953416sL.q.getValue()).iterator();
        while (it2.hasNext()) {
            ((LiveData) c20953416sL.k.getValue()).removeObserver((androidx.lifecycle.Observer) it2.next());
        }
        ((HashSet) c20953416sL.q.getValue()).clear();
        ((HashMap) c20953416sL.j).clear();
    }

    public AActionS602S0100000_43(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
