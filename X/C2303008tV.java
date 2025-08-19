package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08tV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2303008tV extends LandscapeFragmentBasePresenter {
    public DuxPopover u;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        DuxPopover duxPopover = this.u;
        if (duxPopover != null) {
            duxPopover.LJFF();
        }
        this.u = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2303008tV(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        if (!z) {
            DuxPopover duxPopover = this.u;
            if (duxPopover != null) {
                duxPopover.LJFF();
            }
            this.u = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        LLJZIJLIL().o3.observe(getQContext().lifecycleOwner(), new C2295508sI(new ALambdaS477S0200000_4(this, view, 57)));
        LLJZIJLIL().f1301Y.observe(getQContext().lifecycleOwner(), new C2295508sI(new ALambdaS888S0100000_4(this, 387)));
    }
}
