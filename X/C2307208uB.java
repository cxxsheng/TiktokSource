package X;

import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08uB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2307208uB extends LandscapeFragmentBasePresenter {
    public int u;
    public boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307208uB(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!LLJZ().tl1()) {
            return;
        }
        LLL().b.observe(getQContext().lifecycleOwner(), new C1387705Om(new ALambdaS888S0100000_4(this, 413)));
        LLJZIJLIL().F.observe(getQContext().lifecycleOwner(), new C1387705Om(new ALambdaS888S0100000_4(this, 414)));
        LLJZIJLIL().G.observe(getQContext().lifecycleOwner(), new C1387705Om(new ALambdaS888S0100000_4(this, 415)));
        LLJZIJLIL().b.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 115));
    }
}
