package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.common.view.ECAISearchEditView;

/* renamed from: X.0gjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181180gjZ extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public final MutableLiveData<ECAISearchEditView.ViewVersion> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b = new MutableLiveData<>(8);
    public final MutableLiveData<Boolean> c = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>(Boolean.TRUE);

    public final void Yk1() {
        this.e.setValue(Boolean.TRUE);
    }
}
