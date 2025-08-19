package com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm;

import X.AbstractC664820Pvh;
import X.C0C62;
import X.C0CCM;
import X.C0Q6W;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C312290C5w;
import X.C313870CBy;
import X.C314500CEj;
import X.C659270Pmk;
import X.C662830PsU;
import X.C8157030m;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC311130C1k;
import X.InterfaceC312270C5u;
import X.InterfaceC314030CCo;
import X.InterfaceC639450Ovs;
import X.InterfaceC658800Plz;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimManager;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.SeatAnimationView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import com.bytedance.android.live.liveinteract.videotalk.themecompetition.ThemedCompetitionViewManager;
import com.bytedance.android.live.liveinteract.voicechat.MuteStateChecker;
import com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.adapter.KtvRoomSeatListAdapter;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoRegionController;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvRoomSeatManager {
    public static final /* synthetic */ int LJIL = 0;
    public final ViewGroup LIZ;
    public final Context LIZIZ;
    public final InterfaceC658800Plz LIZJ;
    public final ViewGroup LIZLLL;
    public final InterfaceC639450Ovs LJ;
    public final boolean LJFF;
    public SeatAnimEngineWrapper LJI;
    public ThemedCompetitionViewManager LJII;
    public final SeatAnimationView LJIIIIZZ;
    public KtvRoomSeatListAdapter LJIIIZ;
    public KtvRoomSeatListAdapter LJIIJ;
    public C659270Pmk LJIIJJI;
    public C659270Pmk LJIIL;
    public MuteStateChecker LJIILIIL;
    public final KtvVideoRegionController LJIILJJIL;
    public C0CCM LJIILL;
    public int LJIILLIIL;
    public CompositeDisposable LJIIZILJ;
    public List<AbstractC664820Pvh> LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public VoiceLiveTheme LJIJJLI;

    public final void LIZLLL() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String ownerUserIdString;
        SeatAnimEngineWrapper seatAnimEngineWrapper;
        SeatAnimManager seatAnimManager;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && (ownerUserIdString = value.getOwnerUserIdString()) != null && (seatAnimEngineWrapper = this.LJI) != null && (seatAnimManager = seatAnimEngineWrapper.d) != null) {
            seatAnimManager.LJ(ownerUserIdString, this.LJIIIIZZ);
        }
    }

    public final void LIZJ(C312290C5w c312290C5w) {
        EmojiSoundManager emojiSoundManager;
        int i = c312290C5w.LIZ;
        if (i == this.LJIILLIIL) {
            return;
        }
        this.LJIILLIIL = i;
        SeatAnimEngineWrapper seatAnimEngineWrapper = this.LJI;
        if (seatAnimEngineWrapper != null && (emojiSoundManager = seatAnimEngineWrapper.e) != null) {
            emojiSoundManager.LJFF();
        }
    }

    public final int LIZ(String uid) {
        int itemCount;
        int iLLLLJI;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(uid, "uid");
        KtvRoomSeatListAdapter ktvRoomSeatListAdapter = this.LJIIJ;
        if (ktvRoomSeatListAdapter != null) {
            itemCount = ktvRoomSeatListAdapter.getItemCount();
        } else {
            itemCount = 0;
        }
        KtvRoomSeatListAdapter ktvRoomSeatListAdapter2 = this.LJIIJ;
        if (ktvRoomSeatListAdapter2 != null && (numValueOf = Integer.valueOf(ktvRoomSeatListAdapter2.LLLLJI(uid))) != null && numValueOf.intValue() >= 0) {
            return numValueOf.intValue() + 1;
        }
        KtvRoomSeatListAdapter ktvRoomSeatListAdapter3 = this.LJIIIZ;
        if (ktvRoomSeatListAdapter3 == null || (iLLLLJI = ktvRoomSeatListAdapter3.LLLLJI(uid)) < 0) {
            return -1;
        }
        return iLLLLJI + itemCount + 1;
    }

    public final void LIZIZ(boolean z) {
        MuteStateChecker muteStateCheckerMuteChecker;
        C312290C5w c312290C5w;
        C0CCM c0ccmCameraManager;
        IRenderView renderView;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value2;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        if (z) {
            this.LJIIZILJ = new CompositeDisposable();
            C313870CBy c313870CBy = InterfaceC314030CCo.LJIIIZ;
            c313870CBy.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
            if (interfaceC314030CCoLIZ != null) {
                muteStateCheckerMuteChecker = interfaceC314030CCoLIZ.muteChecker();
            } else {
                muteStateCheckerMuteChecker = null;
            }
            this.LJIILIIL = muteStateCheckerMuteChecker;
            C0C62 c0c62LJFF = C309360Bxj.LJFF();
            if (c0c62LJFF != null && (interfaceC1702406epLJJ2 = c0c62LJFF.LJJ()) != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && (behaviorSubjectLJJIIJ = value2.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new KtvRoomSeatManager$onRoomStateChange$1(this), 347))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LJIIZILJ);
            }
            C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
            if (c0c62LJFF2 == null || (interfaceC1702406epLJJ = c0c62LJFF2.LJJ()) == null || (value = interfaceC1702406epLJJ.getValue()) == null || (c312290C5w = value.LJJIII()) == null) {
                c312290C5w = new C312290C5w(5, C309430Bxq.LJIIJ(), null, true, false, null, 36);
            }
            LIZJ(c312290C5w);
            c313870CBy.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ2 = C313870CBy.LIZ();
            if (interfaceC314030CCoLIZ2 != null) {
                c0ccmCameraManager = interfaceC314030CCoLIZ2.cameraManager();
            } else {
                c0ccmCameraManager = null;
            }
            this.LJIILL = c0ccmCameraManager;
            if (c0ccmCameraManager != null) {
                c0ccmCameraManager.LJIIJ(this.LJIILJJIL);
            }
            if (!this.LJFF && ((Boolean) C0Q6W.U1.getValue(null, C0Q6W.LIZ[382])).booleanValue()) {
                LIZLLL();
            }
            this.LJIILJJIL.LJIILL = true;
            ALogger.e("ttlive_link_ktv", "进房设置player");
            KtvVideoRegionController ktvVideoRegionController = this.LJIILJJIL;
            ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
            if (currentClient != null) {
                renderView = currentClient.getRenderView();
            } else {
                renderView = null;
            }
            ktvVideoRegionController.LJIIJJI(renderView);
            if (this.LJIILJJIL.LJ()) {
                this.LJIILJJIL.LIZLLL(null, false);
            }
            if (this.LJIILL == null || this.LJIILIIL == null) {
                this.LJIIZILJ.add(RxBus.LIZJ().LIZIZ(C8157030m.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 589), 347)));
            }
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).addBusinessDegradeStrategy((BusinessDegradeStrategy) this.LJIJI.getValue());
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).addBusinessDegradeStrategy((BusinessDegradeStrategy) this.LJIJJ.getValue());
            BusinessDegradeStrategy businessDegradeStrategy = (BusinessDegradeStrategy) this.LJIJI.getValue();
            if (businessDegradeStrategy != null) {
                businessDegradeStrategy.setScene(9);
            }
            if (this.LJIILLIIL == 9) {
                ThemedCompetitionViewManager themedCompetitionViewManager = new ThemedCompetitionViewManager(this.LIZ, null);
                this.LJII = themedCompetitionViewManager;
                C307130Bu8.e.getClass();
                InterfaceC311130C1k interfaceC311130C1kLIZLLL = C307120Bu7.LIZLLL();
                if (interfaceC311130C1kLIZLLL != null) {
                    interfaceC311130C1kLIZLLL.W8(themedCompetitionViewManager);
                    return;
                }
                return;
            }
            if (this.LJII == null) {
                return;
            }
            C307130Bu8.e.getClass();
            InterfaceC311130C1k interfaceC311130C1kLIZLLL2 = C307120Bu7.LIZLLL();
            if (interfaceC311130C1kLIZLLL2 == null) {
                return;
            }
            interfaceC311130C1kLIZLLL2.W8(null);
            return;
        }
        this.LJIILIIL = null;
        this.LJIILJJIL.LJIILL = false;
        this.LJIILL = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.util.Map<java.lang.String, java.lang.Integer> r33, com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.adapter.KtvRoomSeatListAdapter r34) {
        /*
            Method dump skipped, instructions count: 841
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomSeatManager.LJ(java.util.Map, com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.adapter.KtvRoomSeatListAdapter):void");
    }

    public KtvRoomSeatManager(ViewGroup ktvLayout, Context context, C314500CEj dataCenterProvider, ViewGroup videoContainer, InterfaceC639450Ovs interfaceC639450Ovs) {
        EmojiSoundManager emojiSoundManager;
        Intrinsics.checkNotNullParameter(ktvLayout, "ktvLayout");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenterProvider, "dataCenterProvider");
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        this.LIZ = ktvLayout;
        this.LIZIZ = context;
        this.LIZJ = dataCenterProvider;
        this.LIZLLL = videoContainer;
        this.LJ = interfaceC639450Ovs;
        DataCenter dataCenterLIZ = dataCenterProvider.LIZ();
        this.LJFF = dataCenterLIZ != null ? DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenterLIZ, false) : false;
        this.LJIILJJIL = new KtvVideoRegionController(dataCenterProvider, videoContainer);
        this.LJIIZILJ = new CompositeDisposable();
        this.LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(241));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(ReportExperiment.MASK_REPORT));
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        this.LJIIIIZZ = new SeatAnimationView(context, null, 6);
        SeatAnimEngineWrapper seatAnimEngineWrapper = this.LJI;
        if (seatAnimEngineWrapper != null && (emojiSoundManager = seatAnimEngineWrapper.e) != null) {
            emojiSoundManager.LJFF();
        }
    }
}
