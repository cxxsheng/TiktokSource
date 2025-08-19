package X;

import Y.AConsumerS280S0200000_29;
import android.util.SparseArray;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lWJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365160lWJ extends HumbleViewModel implements IFilterListViewSelectionViewModel {
    public final Function0<InterfaceC1368210lbE> a;
    public final InterfaceC1366800lYx b;
    public final MutableLiveData<C1359830lNi> c;
    public FilterBean d;
    public Disposable e;
    public final SparseArray<Long> f;
    public final ArrayList<Function1<FilterBean, Boolean>> g;

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel
    public final LiveData<C1359830lNi> zj1() {
        return this.c;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1365160lWJ(LifecycleOwner lifecycleOwner, Function0<? extends InterfaceC1368210lbE> repository, InterfaceC1366800lYx interfaceC1366800lYx) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = repository;
        this.b = interfaceC1366800lYx;
        this.c = new MutableLiveData<>();
        this.f = new SparseArray<>();
        this.g = new ArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel
    public final void rX0(FilterBean filterBean, long j, IFilterListViewSelectionViewModel.FilterSelectReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (filterBean == null) {
            Yk1(j, null, false, reason);
        } else if (C0SYF.LJIIJJI(filterBean, this.a.invoke())) {
            Yk1(j, filterBean, true, reason);
        } else {
            this.d = filterBean;
            ArrayList<Function1<FilterBean, Boolean>> arrayList = this.g;
            if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                this.f.put(filterBean.getId(), Long.valueOf(j));
                this.a.invoke().LJIIZILJ(filterBean);
            } else {
                Iterator<Function1<FilterBean, Boolean>> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (it.next().invoke(filterBean).booleanValue()) {
                        break;
                    }
                }
                this.f.put(filterBean.getId(), Long.valueOf(j));
                this.a.invoke().LJIIZILJ(filterBean);
            }
        }
        if (this.d != null && !isDestroyed() && this.e == null) {
            this.e = this.a.invoke().LJIL().buffer(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS280S0200000_29(this, reason, 1), Functions.LIZLLL);
        }
    }

    public final void Yk1(long j, FilterBean filterBean, boolean z, IFilterListViewSelectionViewModel.FilterSelectReason reason) {
        InterfaceC1366800lYx interfaceC1366800lYx;
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.d = null;
        this.c.setValue(new C1359830lNi(j, filterBean, z, reason));
        if (filterBean != null && (interfaceC1366800lYx = this.b) != null) {
            interfaceC1366800lYx.LIZJ(filterBean, null);
        }
    }
}
