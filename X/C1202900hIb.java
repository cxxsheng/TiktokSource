package X;

import Y.ACListenerS50S0100000_13;
import Y.AObserverS256S0100000_26;
import android.view.View;
import android.widget.Button;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import kotlin.Unit;

/* renamed from: X.0hIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202900hIb extends BaseAiInputPresenter {
    public InputMode j;
    public View k;
    public Button l;
    public String i = "";

    /* renamed from: m, reason: collision with root package name */
    public final ACListenerS50S0100000_13 f3065m = new ACListenerS50S0100000_13(this, 237);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        MutableLiveData<String> mutableLiveData;
        this.k = getQuery().findViewByIdFromParent(R.id.w1w);
        this.l = (Button) getQuery().findViewByIdFromParent(R.id.xrz);
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (mutableLiveData = c1202650hICZ.n) != null) {
            mutableLiveData.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 77));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData2 = c1202650hICZ2.s) != null) {
            nextLiveData2.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 78));
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 != null && (nextLiveData = c1202650hICZ3.o) != null) {
            nextLiveData.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 79));
        }
    }
}
