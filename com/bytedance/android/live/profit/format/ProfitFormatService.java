package com.bytedance.android.live.profit.format;

import X.C07VH;
import X.C21243217xz;
import X.C21243717y4;
import X.InterfaceC21244417yB;
import com.bytedance.android.live.profit.format.voicechat.fragment.FormatVoiceChatFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS874S0100000_43;

/* loaded from: classes39.dex */
public final class ProfitFormatService implements InterfaceC21244417yB, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21244417yB
    public final boolean LIZJ() {
        boolean z = C21243217xz.LIZ;
        return C21243217xz.LIZ;
    }

    @Override // X.InterfaceC21244417yB
    public final FormatVoiceChatFragment LJFF() {
        return new FormatVoiceChatFragment();
    }

    @Override // X.InterfaceC21244417yB
    public final void LIZIZ(Function0<Unit> function0) {
        C21243217xz.LIZIZ.onNext(new C21243717y4(new ALambdaS874S0100000_43(function0, (Function0<Unit>) 33)));
    }
}
