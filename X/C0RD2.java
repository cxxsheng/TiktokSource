package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RD2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RD2 {
    public final C689040Qtf<Boolean> LIZ;
    public final MutableLiveData<Integer> LIZIZ;

    public C0RD2(FragmentActivity activity, LifecycleOwner lifecycleOwner, C689040Qtf<Boolean> isRecording) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(isRecording, "isRecording");
        this.LIZ = isRecording;
        this.LIZIZ = new MutableLiveData<>();
        C1437905dG c1437905dG = new C1437905dG(activity);
        lifecycleOwner.getLifecycle().addObserver(c1437905dG);
        Observable<Integer> observableHide = c1437905dG.a.hide();
        if (observableHide != null) {
            observableHide.subscribe(new Observer<Integer>() { // from class: X.0RD1
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onNext(Integer num) {
                    int iIntValue = num.intValue();
                    if (!this.a.LIZ.getValue().booleanValue()) {
                        this.a.LIZIZ.setValue(Integer.valueOf(iIntValue));
                    }
                }
            });
        }
    }
}
