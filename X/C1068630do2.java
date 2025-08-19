package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DeleteItemParam;
import com.ss.android.ugc.aweme.feed.presenter.ItemDeletePresenter;
import com.ss.android.ugc.aweme.flowfeed.service.FlowFeedCommonService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0do2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068630do2 implements InterfaceC2238708j8<C21629419e5> {
    public final /* synthetic */ C1068620do1 a;

    public C1068630do2(C1068620do1 c1068620do1) {
        this.a = c1068620do1;
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        Integer numValueOf;
        Aweme aweme;
        DeleteItemParam deleteItemParam;
        if (c21629419e5 != null && (numValueOf = Integer.valueOf(c21629419e5.LIZ)) != null) {
            if (numValueOf.intValue() == 2) {
                if (!NetworkUtils.isNetworkAvailable(this.a.a)) {
                    DuxToast.showText(this.a.a, R.string.network_unavailable);
                    return;
                }
                Object obj = c21629419e5.LIZIZ;
                if (obj instanceof DeleteItemParam) {
                    deleteItemParam = (DeleteItemParam) obj;
                } else {
                    deleteItemParam = null;
                }
                C1068620do1 c1068620do1 = this.a;
                if (deleteItemParam != null) {
                    C0LNP c0lnpLIZLLL = deleteItemParam.LIZLLL();
                    if (deleteItemParam.LIZJ() != null) {
                        if (c1068620do1.f == null) {
                            ItemDeletePresenter itemDeletePresenter = new ItemDeletePresenter();
                            c1068620do1.f = itemDeletePresenter;
                            itemDeletePresenter.bindModel(new C1068580dnx());
                            ItemDeletePresenter itemDeletePresenter2 = c1068620do1.f;
                            if (itemDeletePresenter2 != null) {
                                itemDeletePresenter2.LJJ(c1068620do1.n);
                            }
                        }
                        c1068620do1.g = c21629419e5;
                        ItemDeletePresenter itemDeletePresenter3 = c1068620do1.f;
                        if (itemDeletePresenter3 != null) {
                            itemDeletePresenter3.sendRequest(deleteItemParam.LIZJ().getAid(), c0lnpLIZLLL);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 1) {
                if (!NetworkUtils.isNetworkAvailable(this.a.a)) {
                    DuxToast.showText(this.a.a, R.string.network_unavailable);
                    return;
                }
                Object obj2 = c21629419e5.LIZIZ;
                if ((obj2 instanceof Aweme) && (aweme = (Aweme) obj2) != null && aweme.getAuthor() != null && this.a.e != null) {
                    FlowFeedCommonService flowFeedCommonServiceLIZ = C0Z1W.LIZ();
                    FragmentActivity fragmentActivityRequireActivity = this.a.b.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    flowFeedCommonServiceLIZ.showReportDialog(aweme, fragmentActivityRequireActivity, "school_detail");
                }
            }
        }
    }
}
