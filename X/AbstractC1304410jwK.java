package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1304410jwK extends C1304650jwi {
    public final MutableLiveData<String> u = new MutableLiveData<>();
    public final MutableLiveData<String> v = new MutableLiveData<>();
    public final MutableLiveData<C1305130jxU<Aweme>> w = new MutableLiveData<>();
    public long x;
    public Disposable y;

    public abstract void Zk1();

    public abstract void al1();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final List<Aweme> Yk1() {
        List<Aweme> list;
        C1305130jxU<Aweme> value = this.w.getValue();
        if (value == null || (list = value.LIZIZ) == null) {
            return new ArrayList();
        }
        return list;
    }

    public final void bl1(C1305130jxU<Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.w.setValue(data);
    }
}
