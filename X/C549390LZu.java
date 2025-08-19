package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549390LZu extends ViewModel implements InterfaceC2208141BNp {
    public final QLiveData<MixStruct> a = new QLiveData<>();
    public final QLiveData<Aweme> b = new QLiveData<>();
    public final QLiveData<Aweme> c = new QLiveData<>();
    public final QLiveData<Aweme> d = new QLiveData<>();
    public final QLiveData<Boolean> e = new QLiveData<>();

    @Override // X.InterfaceC2208141BNp
    public final boolean hasNext() {
        return false;
    }

    @Override // X.InterfaceC2208141BNp
    public final Observable<Aweme> next() {
        Observable<Aweme> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    public C549390LZu() {
        new MutableLiveData();
    }
}
