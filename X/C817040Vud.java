package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelStore;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817040Vud extends AndroidViewModel {
    public static final HashMap<ViewModelStore, Integer> b = new HashMap<>();
    public final ViewModelStore a;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ViewModelStore viewModelStore = this.a;
        HashMap<ViewModelStore, Integer> map = b;
        if (map.containsKey(viewModelStore)) {
            Integer num = map.get(viewModelStore);
            int iIntValue = 0;
            if (num != null && num.intValue() >= 2) {
                Integer num2 = map.get(viewModelStore);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                }
                map.put(viewModelStore, Integer.valueOf(iIntValue - 1));
                return;
            }
        }
        this.a.clear();
        map.remove(this.a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C817040Vud(Application application) {
        this(application, null);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C817040Vud(Application application, ViewModelStore viewModelStore) {
        int iIntValue;
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        viewModelStore = viewModelStore == null ? new ViewModelStore() : viewModelStore;
        this.a = viewModelStore;
        HashMap<ViewModelStore, Integer> map = b;
        Integer num = map.get(viewModelStore);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(viewModelStore, Integer.valueOf(iIntValue + 1));
    }
}
