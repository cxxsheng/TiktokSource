package X;

import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861700XkT extends SearchBasePresenter {
    public boolean i = true;
    public final C861690XkS j = C861690XkS.a;
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, 105);
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 104);

    /* renamed from: m, reason: collision with root package name */
    public SearchVideoPlayer f2448m;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<C868170Xuu> qLiveData;
        QLiveData<C861550XkE> qLiveData2;
        QLiveData<Integer> qLiveData3;
        super.X();
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData3 = c865370XqOU.w) != null) {
            qLiveData3.observe(getQContext().lifecycleOwner(), this.l);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData2 = c865370XqOU2.l) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.j);
        }
        C865370XqO c865370XqOU3 = U();
        if (c865370XqOU3 != null && (qLiveData = c865370XqOU3.f) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.f2448m = C872240Y3n.LIZ(getQContext().activity()).Zk1(getQContext().getUiManager());
    }
}
