package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7W, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N7W extends ViewModel {
    public final MutableLiveData<List<MallCategoryTab>> a;
    public final MutableLiveData b;
    public final MutableLiveData<C0N7V> c;
    public final MutableLiveData d;

    public C0N7W() {
        MutableLiveData<List<MallCategoryTab>> mutableLiveData = new MutableLiveData<>(CollectionsKt__CollectionsKt.emptyList());
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        MutableLiveData<C0N7V> mutableLiveData2 = new MutableLiveData<>(null);
        this.c = mutableLiveData2;
        this.d = mutableLiveData2;
    }

    public final void Yk1(EnterPageType enterPageType, String tabId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C0N7V value = this.c.getValue();
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, tabId)) {
            return;
        }
        this.c.setValue(new C0N7V(enterPageType, tabId, z));
    }
}
