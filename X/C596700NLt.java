package X;

import android.content.Context;
import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.window.shop.holder.presenter.WindowAnchorCardPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596700NLt extends C0NOU<C0NM4> {
    public static final C596730NLw w = new Object() { // from class: X.0NLw
    };

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new WindowAnchorCardPresenter(fragment);
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        return new Rect(C596250NKa.LIZ(12), 0, C596250NKa.LIZ(12), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C596700NLt(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(fragment, IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0f02, null, false, 4, null));
    }
}
