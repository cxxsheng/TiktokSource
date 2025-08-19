package com.bytedance.android.livesdk.ktvimpl.base.viewmodel;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.AnonymousClass0775;
import X.C0PV5;
import X.C0PV7;
import X.C0PVZ;
import X.C0PW9;
import X.C0PWA;
import X.C0PWP;
import X.C650070PVa;
import X.C650120PVf;
import X.C650140PVh;
import X.C650170PVk;
import X.C909610ZfY;
import X.InterfaceC639450Ovs;
import X.InterfaceC649050PRc;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvCoreViewModel extends BaseCoreViewModel {
    @Override // com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel
    public final void kl1() {
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        aQ(C650170PVk.LIZJ, "KtvCoreViewModel");
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel
    public final C0PV7 al1() {
        final KtvContext ktvContext = this.c;
        final C0PV5 c0pv5 = this.b;
        final ALambdaS952S0100000_15 aLambdaS952S0100000_15 = new ALambdaS952S0100000_15(this, 33);
        return new C0PV7(ktvContext, this, c0pv5, aLambdaS952S0100000_15) { // from class: X.0AbK
            @Override // X.C0PV7
            public final MusicPanel LJIIJ(C0PV8 seiModel) {
                String strLJI;
                String strLJII;
                C269910AbC c269910AbCLJIL;
                Intrinsics.checkNotNullParameter(seiModel, "seiModel");
                MusicPanel musicPanelLIZ = this.LIZJ.getMusicEntity().LIZ();
                String strLJI2 = null;
                if (musicPanelLIZ != null) {
                    KtvMusic music = musicPanelLIZ.getMusic();
                    long jLJIIIZ = seiModel.LJIIIZ();
                    C269910AbC c269910AbCLJIL2 = seiModel.LJIL();
                    if (c269910AbCLJIL2 == null || (strLJII = c269910AbCLJIL2.LJII()) == null) {
                        strLJII = "";
                    }
                    if (KtvUtilsKt.LJIJJ(jLJIIIZ, music, strLJII) || (((c269910AbCLJIL = seiModel.LJIL()) == null || c269910AbCLJIL.LJII() == null) && musicPanelLIZ.getMusic().LJIILIIL() == seiModel.LJIIIZ())) {
                        return musicPanelLIZ;
                    }
                }
                MusicPanel musicPanelLIZ2 = C269900AbB.LIZ(seiModel);
                Intrinsics.checkNotNullParameter(musicPanelLIZ2, "<this>");
                KtvMusic music2 = musicPanelLIZ2.getMusic();
                if (seiModel.LJIIIZ() != 0) {
                    music2.LJJJJI(seiModel.LJIIIZ());
                }
                C269910AbC c269910AbCLJIL3 = seiModel.LJIL();
                if (c269910AbCLJIL3 != null) {
                    strLJI = c269910AbCLJIL3.LJI();
                } else {
                    strLJI = null;
                }
                if (!StringUtils.isEmpty(strLJI)) {
                    C269910AbC c269910AbCLJIL4 = seiModel.LJIL();
                    if (c269910AbCLJIL4 != null) {
                        strLJI2 = c269910AbCLJIL4.LJI();
                    }
                    music2.LJJJJL(strLJI2);
                }
                if (((long) seiModel.LJII()) > 0) {
                    music2.LJJJJ((long) seiModel.LJII());
                }
                music2.LJJJJLL(C269900AbB.LJFF(seiModel, musicPanelLIZ2));
                return musicPanelLIZ2;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(ktvContext, this, c0pv5, aLambdaS952S0100000_15);
                Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
                Intrinsics.checkNotNullParameter(this, "coreViewModel");
                Intrinsics.checkNotNullParameter(c0pv5, "dataEntity");
                Intrinsics.checkNotNullParameter(aLambdaS952S0100000_15, "singerUpdateAction");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("KtvRoomListenerController init");
                sb.append(", invoke class :");
                sb.append(C269990AbK.class.getSimpleName());
                ALogger.i("logKtvMainPath", StringBuilderCache.release(sb));
            }
        };
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel
    public final KtvRoomAnchorController dl1() {
        C650120PVf c650120PVfLIZ = null;
        if (!this.b.getRoomEntity().isAnchor()) {
            return null;
        }
        KtvRoomAnchorController ktvRoomAnchorController = new KtvRoomAnchorController(this.a, this.b, this.g, new KtvCoreViewModel$initAnchorController$anchorController$1(this));
        StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> stateMachine = this.g;
        Intrinsics.checkNotNullParameter(stateMachine, "<set-?>");
        ktvRoomAnchorController.LIZJ = stateMachine;
        InterfaceC639450Ovs interfaceC639450OvsLJII = this.a.LJII();
        if (interfaceC639450OvsLJII != null) {
            AnonymousClass0775 anonymousClass0775 = this.n;
            if (anonymousClass0775 != null) {
                KtvContext.L1.getClass();
                if (C0PWP.LJIIIZ()) {
                    c650120PVfLIZ = C650140PVh.LIZIZ(anonymousClass0775);
                } else {
                    c650120PVfLIZ = C650140PVh.LIZ(anonymousClass0775);
                }
            }
            ktvRoomAnchorController.LJ = new C650070PVa(interfaceC639450OvsLJII, c650120PVfLIZ);
        }
        return ktvRoomAnchorController;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel
    public final void il1(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
        STATE state = valid.LIZJ;
        if (state instanceof C0PWA) {
            Intrinsics.checkNotNull(state, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig.State.Singing");
            if (((C0PW9) state).LIZIZ.getMusic().LJJIJL(this.s)) {
                STATE state2 = valid.LIZJ;
                Intrinsics.checkNotNull(state2, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig.State.Singing");
                gl1(((C0PWA) state2).LIZLLL.LIZ);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvCoreViewModel(InterfaceC649050PRc ktvRoomProvider, C0PV5 dataEntity, KtvContext ktvContext) {
        super(ktvRoomProvider, dataEntity, ktvContext);
        Intrinsics.checkNotNullParameter(ktvRoomProvider, "ktvRoomProvider");
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        ALogger.i("coreVm排查", "core init");
    }
}
