package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.vision.model.PageState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199380hCv extends ViewModel {
    public final MutableLiveData<PageState> a;
    public final MutableLiveData b;
    public final MutableLiveData<Float> c;
    public final MutableLiveData d;

    public final boolean Yk1() {
        if (this.a.getValue() == PageState.DEFAULT) {
            return true;
        }
        return false;
    }

    public C1199380hCv() {
        MutableLiveData<PageState> mutableLiveData = new MutableLiveData<>(PageState.DEFAULT);
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        MutableLiveData<Float> mutableLiveData2 = new MutableLiveData<>();
        this.c = mutableLiveData2;
        this.d = mutableLiveData2;
    }

    public final void Zk1(PageState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.a.setValue(state);
    }
}
