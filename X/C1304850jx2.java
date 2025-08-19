package X;

import android.view.View;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jx2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304850jx2 extends AbstractC1306020jyv implements InterfaceC1304840jx1 {
    public final Lazy g = TeenBaseFragmentComponent.LLIFFJFJJ(this, C1306160jz9.class);
    public final Lazy h = LLII(C1305840jyd.class);
    public final Lazy i = LLII(C1304650jwi.class);

    @Override // X.InterfaceC1304840jx1
    public final C1304850jx2 Db0() {
        return this;
    }

    @Override // X.InterfaceC1306040jyx
    public final C1305840jyd Dp() {
        return (C1305840jyd) this.h.getValue();
    }

    @Override // X.InterfaceC1306040jyx
    public final C1304650jwi getFeedVM() {
        return (C1304650jwi) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIILII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenAmeBaseFragment teenAmeBaseFragmentLLIIII = LLIIII();
        if (teenAmeBaseFragmentLLIIII != null) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC1304840jx1.class, this, teenAmeBaseFragmentLLIIII);
        }
    }
}
