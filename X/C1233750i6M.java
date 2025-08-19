package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0i6M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233750i6M extends ViewModel {
    public final MutableLiveData<String> a;
    public final MutableLiveData<String> b;
    public final MutableLiveData<List<C1636950sag>> c;

    public C1233750i6M() {
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this.b = mutableLiveData2;
        MutableLiveData<List<C1636950sag>> mutableLiveData3 = new MutableLiveData<>();
        this.c = mutableLiveData3;
        mutableLiveData.setValue("");
        mutableLiveData2.setValue("");
        mutableLiveData3.setValue(CollectionsKt__CollectionsKt.emptyList());
    }
}
