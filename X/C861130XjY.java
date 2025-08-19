package X;

import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861130XjY extends SearchBasePresenter {
    public final AObjectS159S0100000_21 i = new AObjectS159S0100000_21(this, 81);
    public final AObjectS159S0100000_21 j = new AObjectS159S0100000_21(this, 80);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        QLiveData<C860990XjK> qLiveData;
        QLiveData<C860990XjK> qLiveData2;
        Intrinsics.checkNotNullParameter(model, "model");
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.h) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.i);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.e) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.j);
        }
    }
}
