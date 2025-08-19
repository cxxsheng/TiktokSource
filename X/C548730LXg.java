package X;

import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.TeenDetailFeedMineWorkMoreActionComponent$initViewModel$1;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.delete.TeenDetailFeedMineWorkDeleteFragmentVM;
import kotlin.Lazy;

/* renamed from: X.0LXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548730LXg extends TeenBaseFragmentComponent {
    public static final /* synthetic */ int e = 0;
    public final Lazy b = LLII(C2375609Cl.class);
    public final Lazy c = LLII(TeenDetailFeedMineWorkDeleteFragmentVM.class);
    public final Lazy d = LLII(C2203608dT.class);

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        C2203608dT c2203608dT = (C2203608dT) this.d.getValue();
        if (c2203608dT != null) {
            LLIILZL(c2203608dT.a, new TeenDetailFeedMineWorkMoreActionComponent$initViewModel$1(this));
        }
    }
}
