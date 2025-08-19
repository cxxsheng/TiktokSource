package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C968603jl extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public final MutableLiveData<Unit> a = new MutableLiveData<>();
    public final MutableLiveData<Unit> b = new MutableLiveData<>();
    public final MutableLiveData<Unit> c = new MutableLiveData<>();
    public final MutableLiveData<C979603lX<String>> d = new MutableLiveData<>();
    public final QArchLiveData<C969203jr> e = new QArchLiveData<>();
    public final QArchLiveData<C963790b4w> f;

    public C968603jl() {
        new MutableLiveData();
        new MutableLiveData();
        this.f = new QArchLiveData<>();
    }

    public final void Yk1(C1025120cfr lifecycleOwner, Observer observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d.observe(lifecycleOwner, new C852403Ep(new ALambdaS885S0100000_1(observer, (Observer<String>) 82)));
    }
}
