package com.bytedance.android.livesdk.ktvimpl.feed;

import X.AbstractC650090PVc;
import X.AbstractC650230PVq;
import X.AbstractC650250PVs;
import X.C0AEI;
import X.C0PV8;
import X.C0PVB;
import X.C0PVX;
import X.C0PVZ;
import X.C0PW4;
import X.C0PXP;
import X.C649780PTx;
import X.C650180PVl;
import X.C650240PVr;
import X.C651190PZi;
import X.C909610ZfY;
import X.InterfaceC650270PVu;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.livesdk.ktvimpl.base.sei.KtvSeiProcessor;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvComponentFeedViewModel implements C0PVX, C0PXP {
    public final InterfaceC650270PVu a;
    public AbstractC650230PVq b;
    public final StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> c;
    public final C0PVB d;
    public final NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> e;
    public final NextLiveData<VideoStateSeiData> f;
    public final KtvSeiProcessor g;
    public Integer h;
    public Integer i;
    public Integer j;
    public IRoom k;

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return true;
    }

    public KtvComponentFeedViewModel(InterfaceC650270PVu interfaceC650270PVu) {
        this.a = interfaceC650270PVu;
        KtvRoomLyricsStateMachineConfig ktvRoomLyricsStateMachineConfig = KtvRoomLyricsStateMachineConfig.LIZ;
        ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 506);
        ktvRoomLyricsStateMachineConfig.getClass();
        StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> stateMachineLIZ = KtvRoomLyricsStateMachineConfig.LIZ(aLambdaS899S0100000_15, null);
        this.c = stateMachineLIZ;
        this.d = new C0PVB(stateMachineLIZ);
        this.e = new NextLiveData<>();
        this.f = new NextLiveData<>();
        stateMachineLIZ.transition(C650180PVl.LIZJ, null);
        C651190PZi c651190PZi = new C651190PZi();
        c651190PZi.LIZ("ktv_sei", C0PV8.class);
        c651190PZi.LIZ("ktv_score_sei", C0AEI.class);
        c651190PZi.LIZ("ktv_midi_sei", C649780PTx.class);
        c651190PZi.LIZ("ktv_midi_feedback_sei", C0PW4.class);
        KtvSeiProcessor ktvSeiProcessor = new KtvSeiProcessor(c651190PZi);
        this.g = ktvSeiProcessor;
        ktvSeiProcessor.LIZJ(this, 5.0f);
    }

    @Override // X.C0PXP
    public final void ad(C650240PVr result) {
        InterfaceC650270PVu interfaceC650270PVu;
        int i;
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        String ownerUserIdString = null;
        if (abstractC650230PVq instanceof C0PV8) {
            IRoom iRoom = this.k;
            if (iRoom != null) {
                ownerUserIdString = iRoom.getOwnerUserIdString();
            }
            if (!((C0PV8) result.LIZIZ).LJJIJIL(ownerUserIdString)) {
                return;
            }
            Integer numValueOf = Integer.valueOf(((C0PV8) result.LIZIZ).LJJIFFI());
            Integer numValueOf2 = Integer.valueOf(((C0PV8) result.LIZIZ).LJIJJ());
            int iLJIJJ = 0;
            if (numValueOf == null) {
                i = 0;
            } else if (numValueOf.intValue() == 3) {
                i = 3;
            } else if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                i = 2;
            } else {
                i = 1;
            }
            int iLJJIFFI = ((C0PV8) result.LIZIZ).LJJIFFI();
            Integer num = this.h;
            if (num == null || iLJJIFFI != num.intValue()) {
                this.h = Integer.valueOf(((C0PV8) result.LIZIZ).LJJIFFI());
            }
            if (((C0PV8) result.LIZIZ).LJJIFFI() != 3) {
                iLJIJJ = ((C0PV8) result.LIZIZ).LJIJJ();
            }
            Integer num2 = this.i;
            if (num2 == null || iLJIJJ != num2.intValue()) {
                this.i = Integer.valueOf(iLJIJJ);
            }
            Integer num3 = this.j;
            if (num3 == null || num3.intValue() != i) {
                InterfaceC650270PVu interfaceC650270PVu2 = this.a;
                if (interfaceC650270PVu2 != null) {
                    interfaceC650270PVu2.U();
                }
                this.j = Integer.valueOf(i);
            }
            InterfaceC650270PVu interfaceC650270PVu3 = this.a;
            if (interfaceC650270PVu3 != null) {
                interfaceC650270PVu3.x0((C0PV8) result.LIZIZ);
            }
            if (((C0PV8) result.LIZIZ).LJJIIZI() && ((C0PV8) result.LIZIZ).LIZLLL() != 1) {
                this.d.LJI((C0PV8) result.LIZIZ, new JSONObject(result.LIZ));
            }
            if (((C0PV8) result.LIZIZ).LIZLLL() == 1) {
                this.d.LJFF((C0PV8) result.LIZIZ);
                if (((C0PV8) result.LIZIZ).LJJIIJ() == 0) {
                    this.f.setValue(new VideoStateSeiData());
                }
            }
            if (!Lists.isEmpty(((C0PV8) result.LIZIZ).LJIIJJI())) {
                this.b = result.LIZIZ;
                return;
            }
            return;
        }
        if (abstractC650230PVq instanceof C0AEI) {
            IRoom iRoom2 = this.k;
            if (iRoom2 != null) {
                ownerUserIdString = iRoom2.getOwnerUserIdString();
            }
            if (Intrinsics.areEqual(((C0AEI) result.LIZIZ).LIZIZ(), ownerUserIdString) && (interfaceC650270PVu = this.a) != null) {
                interfaceC650270PVu.LLJILLL((C0AEI) result.LIZIZ);
            }
        }
    }
}
