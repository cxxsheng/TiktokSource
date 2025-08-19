package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideo.utils.LongVideoNetUtils;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.091v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23480091v extends ViewModel implements InterfaceC23475091q {
    public static final /* synthetic */ int e = 0;
    public final LifecycleOwner a;
    public final Lazy b;
    public final CompositeDisposable c;
    public final QLiveData<Pair<String, Boolean>> d;

    @Override // X.InterfaceC23475091q
    public final QLiveData<Pair<String, Boolean>> getCurrentResolution() {
        return this.d;
    }

    @Override // X.InterfaceC23475091q
    public final QLiveData<C23477091s> Lc0() {
        return (QLiveData) this.b.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.clear();
    }

    public C23480091v(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(708));
        this.c = new CompositeDisposable();
        this.d = new QLiveData<>();
    }

    @Override // X.InterfaceC23475091q
    public final Object St(AnonymousClass0945 anonymousClass0945, int i, Continuation<? super Aweme> continuation) {
        return LongVideoNetUtils.LIZ.LIZ(new AnonymousClass0945(anonymousClass0945.LIZ, anonymousClass0945.LIZIZ, anonymousClass0945.LJ, null, null, 1004), i, continuation);
    }
}
