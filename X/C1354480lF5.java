package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lF5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354480lF5 implements C0R7Z {
    public final MutableLiveData<List<FilterBean>> LIZ;
    public final MutableLiveData<List<Pair<EffectCategoryResponse, List<FilterBean>>>> LIZIZ;
    public final MutableLiveData<Map<String, Effect>> LIZJ;
    public final MutableLiveData<List<FilterBean>> LIZLLL;

    @Override // X.C0R7Z
    public final MutableLiveData C9() {
        return this.LIZ;
    }

    @Override // X.C0R7Z
    public final MutableLiveData LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0R7Z
    public final MutableLiveData LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0R7Z
    public final MutableLiveData LIZLLL() {
        return this.LIZLLL;
    }

    public C1354480lF5(int i) {
        List<FilterBean> filterList = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        MutableLiveData<List<FilterBean>> mutableLiveData = new MutableLiveData<>();
        this.LIZ = mutableLiveData;
        MutableLiveData<List<Pair<EffectCategoryResponse, List<FilterBean>>>> mutableLiveData2 = new MutableLiveData<>();
        this.LIZIZ = mutableLiveData2;
        MutableLiveData<Map<String, Effect>> mutableLiveData3 = new MutableLiveData<>();
        this.LIZJ = mutableLiveData3;
        MutableLiveData<List<FilterBean>> mutableLiveData4 = new MutableLiveData<>();
        this.LIZLLL = mutableLiveData4;
        mutableLiveData.setValue(filterList);
        mutableLiveData4.setValue(filterList);
        mutableLiveData2.setValue(CollectionsKt__CollectionsKt.emptyList());
        mutableLiveData3.setValue(MapsKt__MapsKt.emptyMap());
    }
}
