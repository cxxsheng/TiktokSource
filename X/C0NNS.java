package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNS, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NNS extends AbstractC596540NLd {

    /* renamed from: t, reason: collision with root package name */
    public Integer f1834t;
    public int u;

    public C0NNS(Fragment fragment) {
        super(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g5r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.s = viewGroup;
        d0().n4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 153), false);
    }
}
