package X;

import Y.AConsumerS100S0100000_13;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568010M9k extends HumbleViewModel implements InterfaceC568410MAy {
    public final C0M9D a;
    public final CompositeDisposable b;
    public final MutableLiveData<List<C0M99>> c;

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC568410MAy
    public final LiveData<List<C0M99>> getCategory() {
        return this.c;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b.clear();
    }

    @Override // X.InterfaceC568410MAy
    public final void hg1() {
        Disposable disposableSubscribe = this.a.LIZIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13(this, 18), C567970M9g.LIZ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.b.add(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C568010M9k(LifecycleOwner lifecycleOwner, C0M9D mediaRepository) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mediaRepository, "mediaRepository");
        this.a = mediaRepository;
        this.b = new CompositeDisposable();
        this.c = new MutableLiveData<>();
    }
}
