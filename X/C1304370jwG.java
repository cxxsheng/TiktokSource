package X;

import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work.TeenAwemeViewHolderClickComponent$initViewModel$1;
import com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work.TeenMineWorkAwemeListViewModel;
import kotlin.Lazy;

/* renamed from: X.0jwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304370jwG extends TeenBaseFragmentComponent {
    public final Lazy b = TeenBaseFragmentComponent.LLIFFJFJJ(this, C442601h7.class);
    public final Lazy c = LLII(TeenMineWorkAwemeListViewModel.class);
    public final Lazy d = LLII(C1300704wE.class);

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        C1300704wE c1300704wE = (C1300704wE) this.d.getValue();
        if (c1300704wE != null) {
            LLIILZL(c1300704wE.a, new TeenAwemeViewHolderClickComponent$initViewModel$1(this));
        }
    }
}
