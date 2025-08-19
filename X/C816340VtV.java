package X;

import Y.AObserverS249S0100000_19;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VtV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816340VtV extends FeedKtAsyncPresenter {
    public static boolean r;
    public static String s;

    /* renamed from: t, reason: collision with root package name */
    public static Integer f2350t;
    public static Integer u;
    public static Function0<Unit> v;
    public boolean q;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        if (this.q && C019S.LIZ()) {
            this.q = false;
            C816350VtW.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (this.q && C019S.LIZ()) {
            ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).k.observe(fragment, new AObserverS249S0100000_19(this, 24));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        int iIntValue;
        if (r && C019S.LIZ()) {
            r = false;
            this.q = true;
            String str = s;
            if (str != null && str.length() != 0) {
                C1077180e1p.LIZJ((ViewStub) getQuery().LJIIJ(R.id._4_7_res_0x7f0acab0).LJJIJL());
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) getQuery().LJIIJ(R.id.zee).LJJIJL();
                if (simpleDraweeView != null) {
                    ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
                    if (layoutParams != null) {
                        Integer num = f2350t;
                        int iIntValue2 = -1;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        layoutParams.width = iIntValue;
                        Integer num2 = u;
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        }
                        layoutParams.height = iIntValue2;
                    } else {
                        layoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
                    simpleDraweeView.setImageURI(s);
                }
                getQuery().LJIIJ(R.id._4_6_res_0x7f0acaaf).LJJIJLIJ(0);
                ThreadUtils.LIZJ(60L, new Runnable() { // from class: X.0VtX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function0<Unit> function0 = C816340VtV.v;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                });
            }
        }
    }
}
