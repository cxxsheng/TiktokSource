package X;

import X.InterfaceC374110Ees;
import android.view.View;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1038640d1f<S extends InterfaceC374110Ees, VM extends StateViewModel<S>> extends UIModule<S, VM> {
    public boolean e;
    public final boolean f;

    @Override // X.InterfaceC1038770d1s
    public void JU(S s) {
        Intrinsics.checkNotNullParameter(s, "s");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public boolean LJJIFFI() {
        return false;
    }

    public abstract void LJJIIJZLJL(View view);

    public boolean LJJIIJ() {
        return this.f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1038640d1f(VM vm) {
        super(vm);
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.f = C1038630d1e.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (!LJJIIJ()) {
            this.e = true;
            LJJIIJZLJL(rootView);
        }
    }
}
