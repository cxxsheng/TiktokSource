package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0XGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC850240XGx<K, V> extends EzListViewModel<K, V> {
    public String d;
    public String e;
    public int f;
    public int g;
    public int h;

    public abstract boolean bl1(int i);

    public abstract void cl1(FragmentActivity fragmentActivity, boolean z);

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel, com.bytedance.ies.ezviewmodel.EzViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        getData().clear();
    }

    public AbstractC850240XGx() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
        this.h = -1;
    }
}
