package X;

import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2345391Gkg extends QStateViewModel<C2345151GkI> implements IDisposableScope, InterfaceC2344811Gjk {
    public final IDisposableScope d;
    public boolean e;
    public final C980220bVR f;
    public final ECEventHistoryMap g;
    public final List<Runnable> h;

    public AbstractC2345391Gkg() {
        this(0);
    }

    public abstract List<AbstractC2345681Gl9> Zk1();

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        return this.d.add(disposable);
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.d.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.d.compositeDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.d.remove(disposable);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        clearDisposable();
        Iterator<T> it = Zk1().iterator();
        while (it.hasNext()) {
            ((AbstractC2345681Gl9) it.next()).LIZ();
        }
        this.f.LIZ();
        this.g.clear(null);
        ((CopyOnWriteArrayList) this.h).clear();
    }

    public AbstractC2345391Gkg(int i) {
        DisposableScope disposableScope = new DisposableScope();
        super(new C2345151GkI(0));
        this.d = disposableScope;
        this.f = new C980220bVR();
        this.g = new ECEventHistoryMap();
        this.h = new CopyOnWriteArrayList();
    }

    @Override // X.InterfaceC2344811Gjk
    public final void ia(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.e) {
            runnable.run();
            while (!((CopyOnWriteArrayList) this.h).isEmpty()) {
                ((Runnable) ((CopyOnWriteArrayList) this.h).remove(0)).run();
            }
            return;
        }
        ((CopyOnWriteArrayList) this.h).add(runnable);
    }
}
