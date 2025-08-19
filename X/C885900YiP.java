package X;

import Y.AObserverS251S0100000_21;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885900YiP implements InterfaceC886880Yjz {
    public final InterfaceC886530YjQ LIZ;
    public C881090Yae LIZIZ;
    public final AObserverS251S0100000_21 LIZJ;

    @Override // X.InterfaceC886930Yk4
    public final void onDetach() {
        ISearchData iSearchData;
        AbstractC881080Yad cardStatusContext;
        QLiveData<C886100Yij> qLiveData;
        Object data = this.LIZ.getData();
        if ((data instanceof ISearchData) && (iSearchData = (ISearchData) data) != null && (cardStatusContext = iSearchData.getCardStatusContext()) != null && (qLiveData = cardStatusContext.LIZIZ) != null) {
            qLiveData.removeObserver(this.LIZJ);
        }
    }

    @Override // X.InterfaceC886930Yk4
    public final void onAttach() {
        ISearchData iSearchData;
        AbstractC881080Yad cardStatusContext;
        QLiveData<C886100Yij> qLiveData;
        Object data = this.LIZ.getData();
        if ((data instanceof ISearchData) && (iSearchData = (ISearchData) data) != null && (cardStatusContext = iSearchData.getCardStatusContext()) != null && (qLiveData = cardStatusContext.LIZIZ) != null) {
            qLiveData.observe(this.LIZ.getFragment(), this.LIZJ);
        }
    }

    public C885900YiP(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
        this.LIZJ = new AObserverS251S0100000_21(this, 19);
    }

    @Override // X.InterfaceC886880Yjz
    public void onEvent(PopularRecommendEvent event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == PopularRecommendEvent.CLICK) {
            if (this.LIZIZ == null) {
                Fragment fragment = this.LIZ.getFragment();
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.LIZIZ = (C881090Yae) ViewModelProviders.of(fragment).get(C881090Yae.class);
            }
            C881090Yae c881090Yae = this.LIZIZ;
            if (c881090Yae != null) {
                int position = this.LIZ.getPosition();
                boolean zIsLogin = AccountProxyService.userService().isLogin();
                c881090Yae.a = position;
                c881090Yae.b = zIsLogin;
            }
        }
    }
}
