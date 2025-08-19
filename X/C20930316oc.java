package X;

import Y.AActionS602S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20930316oc extends C1627510sLS {
    public final InterfaceC20901816k1 b;
    public final Function0<Integer> c;
    public final MutableLiveData<Long> d;
    public final MutableLiveData e;
    public Disposable f;
    public final CompositeDisposable g;

    public C20930316oc(InterfaceC20901816k1 interfaceC20901816k1, Function0<Integer> scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.b = interfaceC20901816k1;
        this.c = scene;
        MutableLiveData<Long> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = mutableLiveData;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.g = compositeDisposable;
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 37)), compositeDisposable);
    }
}
