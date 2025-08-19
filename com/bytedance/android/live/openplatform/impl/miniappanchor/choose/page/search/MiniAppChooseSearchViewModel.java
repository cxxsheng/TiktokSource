package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search;

import X.AbstractC1472900oK5;
import X.AbstractC1473190oKY;
import X.C1468990oDm;
import X.C1473170oKW;
import X.C268930AZc;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.respository.MiniAppChooseSearchRepository;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import io.reactivex.Observable;
import java.util.LinkedList;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;

/* loaded from: classes25.dex */
public final class MiniAppChooseSearchViewModel extends AbstractC1472900oK5 {
    public MiniAppChooseSearchRepository c;
    public final MutableLiveData<LinkedList<String>> d = new MutableLiveData<>();
    public final MutableLiveData<C1473170oKW<AbstractC1473190oKY>> e = new MutableLiveData<>();

    @Override // X.AbstractC1472900oK5, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C268930AZc.LIZJ("choose_search", "on choose search vm cleared");
    }

    @Override // X.AbstractC1472900oK5
    public final void Yk1() {
        MiniAppChooseSearchRepository miniAppChooseSearchRepository;
        MiniAppChooseScope miniAppChooseScope = this.b;
        Observable<LinkedList<String>> observable = null;
        if (miniAppChooseScope != null) {
            miniAppChooseSearchRepository = (MiniAppChooseSearchRepository) C1468990oDm.LIZIZ(miniAppChooseScope, MiniAppChooseSearchRepository.class);
        } else {
            miniAppChooseSearchRepository = null;
        }
        this.c = miniAppChooseSearchRepository;
        MutableLiveData<LinkedList<String>> mutableLiveData = this.d;
        if (miniAppChooseSearchRepository != null) {
            observable = miniAppChooseSearchRepository.b.LIZJ;
        }
        Zk1(mutableLiveData, observable, AFLambdaS356S0000000_4.get$arr$(72));
    }
}
