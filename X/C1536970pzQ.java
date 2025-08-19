package X;

import com.bytedance.android.latch.LatchProcessOptions;
import com.lynx.tasm.LynxView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pzQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536970pzQ extends AbstractC1536980pzR implements InterfaceC1527620pkL {
    @Override // X.AbstractC1537010pzU
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1527620pkL
    public final void VC0(LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1536970pzQ(C1521510paU options, LatchProcessOptions processOptions) {
        super(options, processOptions);
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
    }
}
