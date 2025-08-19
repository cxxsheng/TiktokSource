package com.bytedance.android.live.revlink.link.biz.component;

import X.C0P7O;
import X.C0P7P;
import X.C0P7Q;
import X.C20924616nh;
import X.InterfaceC20989816yD;
import X.InterfaceC20994616yz;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class AudioAbnormalDetectComponent$attach$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AudioAbnormalDetectComponent$attach$1(Object obj) {
        super(0, obj, AudioAbnormalDetectComponent.class, "startAudioDiagnosis", "startAudioDiagnosis()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InterfaceC20994616yz interfaceC20994616yzLJJJLL;
        AudioAbnormalDetectComponent audioAbnormalDetectComponent = (AudioAbnormalDetectComponent) this.receiver;
        if (!audioAbnormalDetectComponent.j) {
            C0P7O c0p7o = audioAbnormalDetectComponent.i;
            if (c0p7o != null) {
                C0P7P.LLLIILIL.getClass();
                c0p7o.LLILLJJLI(C0P7Q.LIZJ);
            }
            C0P7O c0p7o2 = audioAbnormalDetectComponent.i;
            if (c0p7o2 != null) {
                InterfaceC20989816yD interfaceC20989816yD = audioAbnormalDetectComponent.f6133m;
                if (interfaceC20989816yD != null && (interfaceC20994616yzLJJJLL = interfaceC20989816yD.LJJJLL()) != null) {
                    interfaceC20994616yzLJJJLL.LLJJIJIIJIL(c0p7o2);
                }
                audioAbnormalDetectComponent.j = true;
                audioAbnormalDetectComponent.r = true;
                C20924616nh c20924616nhLIZ = audioAbnormalDetectComponent.LIZ();
                if (c20924616nhLIZ != null) {
                    c20924616nhLIZ.LJIIJJI("live_revlink_active_audio_diagnosis", null);
                }
            }
        }
    }
}
