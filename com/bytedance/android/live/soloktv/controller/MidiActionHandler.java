package com.bytedance.android.live.soloktv.controller;

import X.AbstractC653120Pcp;
import X.C652510Pbq;
import X.C652600Pbz;
import X.C653100Pcn;
import X.C653110Pco;
import X.C653200Pcx;
import X.C653250Pd2;
import X.C653310Pd8;
import X.C653490PdQ;
import X.C653580PdZ;
import X.C653890Pe4;
import X.C653900Pe5;
import X.InterfaceC653290Pd6;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MidiActionHandler extends AbsMultiSingActionHandler<AbstractC653120Pcp> {
    public final InterfaceC653290Pd6 midiCallback;

    @Override // com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler
    public void initFuntionView() {
    }

    public final InterfaceC653290Pd6 getMidiCallback() {
        return this.midiCallback;
    }

    @Override // com.bytedance.android.live.soloktv.controller.MultiActionHandler
    public List<Class<? extends AbstractC653120Pcp>> declareAction() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C653110Pco.class);
        arrayList.add(C653200Pcx.class);
        new C653250Pd2(null, false, null, 7);
        arrayList.add(C653250Pd2.class);
        arrayList.add(C653310Pd8.class);
        arrayList.add(C653100Pcn.class);
        arrayList.add(C652600Pbz.class);
        return arrayList;
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler, com.bytedance.android.live.soloktv.controller.MultiActionHandler
    public void handle(AbstractC653120Pcp action) {
        SegmentSelectResult segmentSelectResultLJII;
        C653900Pe5 c653900Pe5;
        C653890Pe4 c653890Pe4LIZIZ;
        Long l;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C653250Pd2) {
            C653250Pd2 c653250Pd2 = (C653250Pd2) action;
            if ((c653250Pd2.LIZIZ || c653250Pd2.LIZJ != null) && (l = c653250Pd2.LIZ) != null) {
                this.midiCallback.LIZLLL(l.longValue() - PageSessionHandleDelay.DEFAULT, c653250Pd2.LIZJ);
                return;
            }
            return;
        }
        if (action instanceof C653110Pco) {
            this.midiCallback.LIZJ();
            return;
        }
        if (action instanceof C653200Pcx) {
            this.midiCallback.LIZIZ();
            return;
        }
        if (action instanceof C653100Pcn) {
            InterfaceC653290Pd6 interfaceC653290Pd6 = this.midiCallback;
            C653580PdZ.G.getClass();
            C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
            if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null) {
                segmentSelectResultLJII = c653890Pe4LIZIZ.LJII();
            } else {
                segmentSelectResultLJII = null;
            }
            interfaceC653290Pd6.LIZLLL(0L, segmentSelectResultLJII);
            return;
        }
        if (!(action instanceof C652600Pbz)) {
            return;
        }
        this.midiCallback.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MidiActionHandler(LifecycleOwner owner, ViewGroup container, InterfaceC653290Pd6 midiCallback) {
        super(owner, container);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(midiCallback, "midiCallback");
        this.midiCallback = midiCallback;
    }
}
