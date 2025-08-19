package X;

import X.InterfaceC374110Ees;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1038650d1g<S extends InterfaceC374110Ees, VM extends StateViewModel<S>> extends UIModule<S, VM> {
    @Override // X.InterfaceC1038770d1s
    public final void JU(S s) {
        Intrinsics.checkNotNullParameter(s, "s");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final boolean LJJIFFI() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1038650d1g(VM vm) {
        super(vm);
        Intrinsics.checkNotNullParameter(vm, "vm");
    }
}
