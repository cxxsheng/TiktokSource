package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui;

import X.C0PVZ;
import X.C0PWP;
import X.C0PYR;
import X.C270760AcZ;
import X.C652110PbC;
import X.InterfaceC1162704Zy;
import X.InterfaceC649360PSh;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvSingAndListenerLyricViewV2;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.viewmodel.KtvComponentMidiViewModel;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvComponentUIWidget$initViewModel$6$2 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public KtvComponentUIWidget$initViewModel$6$2(Object obj) {
        super(1, obj, KtvComponentUIWidget.class, "handleLyricsProgress", "handleLyricsProgress(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        boolean zIsFinishDrawLastLine;
        InterfaceC649360PSh value;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvComponentMidiViewModel ktvComponentMidiViewModel;
        C652110PbC c652110PbCLJFF;
        KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) this.receiver;
        C0PYR c0pyr = ktvComponentUIWidget.T;
        if (c0pyr != null && (c652110PbCLJFF = c0pyr.LJFF()) != null) {
            zIsFinishDrawLastLine = c652110PbCLJFF.LIZ();
        } else {
            KtvSingAndListenerLyricViewV2 ktvSingAndListenerLyricViewV2 = ktvComponentUIWidget.U.LIZIZ;
            if (ktvSingAndListenerLyricViewV2 != null) {
                zIsFinishDrawLastLine = ktvSingAndListenerLyricViewV2.isFinishDrawLastLine();
            } else {
                zIsFinishDrawLastLine = false;
            }
        }
        if (C270760AcZ.LJIIIIZZ() && zIsFinishDrawLastLine) {
            if (!ktvComponentUIWidget.K) {
                KtvContext.L1.getClass();
                InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1 = C0PWP.LJI().ol1();
                if (interfaceC1162704ZyOl1 != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (curState = value.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && (ktvComponentMidiViewModel = ktvComponentUIWidget.f6719O) != null) {
                    ktvComponentMidiViewModel.dl1(musicPanelLIZIZ, "KSong handleLyricsProgress (non-singer listner)");
                }
                ktvComponentUIWidget.K = true;
                return;
            }
            return;
        }
        ktvComponentUIWidget.K = false;
    }
}
