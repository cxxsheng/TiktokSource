package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08s8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2294508s8 extends LandscapeFragmentBasePresenter {
    public boolean u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2294508s8(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof LandscapeFeedItem) && !C1D7C.LIZ() && CastUtils.LJFF(qModel)) {
            LLJZIJLIL().v.observe(getQContext().lifecycleOwner(), new C1172304bW(new ALambdaS227S0300000_4(this, view, qModel, 24)));
        }
    }
}
