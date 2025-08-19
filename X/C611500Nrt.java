package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.WindowPlayableProductHolder;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBaseFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nrt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611500Nrt extends ECWindowHolderBaseFragmentPresenter {
    public C611550Nry d;
    public final /* synthetic */ WindowPlayableProductHolder e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.d = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C611550Nry c611550Nry;
        if (qModel instanceof C611550Nry) {
            c611550Nry = (C611550Nry) qModel;
        } else {
            c611550Nry = null;
        }
        this.d = c611550Nry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C611500Nrt(WindowPlayableProductHolder windowPlayableProductHolder, Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = windowPlayableProductHolder;
    }
}
