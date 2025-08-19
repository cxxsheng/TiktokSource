package X;

import Y.AConsumerS116S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0lWH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365140lWH extends HumbleViewModel implements InterfaceC1359800lNf {
    public final Function0<InterfaceC1368210lbE> a;
    public final MutableLiveData<Map<FilterBean, FilterState>> b;
    public List<? extends FilterBean> c;
    public Disposable d;
    public final AConsumerS116S0100000_29 e;

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1359800lNf
    public final MutableLiveData tH() {
        return this.b;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
    }

    @Override // X.InterfaceC1359800lNf
    public final void hN(List<? extends FilterBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.c = list;
        MutableLiveData<Map<FilterBean, FilterState>> mutableLiveData = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (FilterBean filterBean : list) {
            linkedHashMap.put(filterBean, this.a.invoke().LIZLLL(filterBean.getId()));
        }
        mutableLiveData.setValue(linkedHashMap);
        if ((!list.isEmpty()) && !isDestroyed() && this.d == null) {
            this.d = this.a.invoke().LJIL().observeOn(AndroidSchedulers.mainThread()).subscribe(this.e, Functions.LIZLLL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1365140lWH(LifecycleOwner lifecycleOwner, Function0<? extends InterfaceC1368210lbE> repository) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = repository;
        this.b = new MutableLiveData<>();
        this.e = new AConsumerS116S0100000_29(this, 72);
    }
}
