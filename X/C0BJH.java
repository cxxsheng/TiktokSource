package X;

import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.rxutils.rxlifecycle.LifecycleEvent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0BJH, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0BJH extends ViewModel {
    public final CompositeDisposable a = new CompositeDisposable();
    public final BehaviorSubject<LifecycleEvent> b = BehaviorSubject.create();
    public final List<Pair<LiveData, Observer>> c = new ArrayList();

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.a.clear();
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ((LiveData) pair.first).removeObserver((androidx.lifecycle.Observer) pair.second);
        }
        ((ArrayList) this.c).clear();
        this.b.onNext(LifecycleEvent.DESTROY);
    }

    public final void Yk1(Disposable disposable) {
        this.a.add(disposable);
    }
}
