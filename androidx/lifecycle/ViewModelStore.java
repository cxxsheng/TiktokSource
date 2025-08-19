package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ViewModelStore {
    public final Map<String, ViewModel> map = new LinkedHashMap();

    public final void clear() {
        androidx_lifecycle_ViewModelStore_com_ss_android_ugc_aweme_lancet_ViewModelStoreLancet_clear(this);
    }

    public final ViewModel get(String str) {
        return androidx_lifecycle_ViewModelStore_com_ss_android_ugc_aweme_lancet_ViewModelStoreLancet_get(this, str);
    }

    public final void put(String str, ViewModel viewModel) {
        androidx_lifecycle_ViewModelStore_com_ss_android_ugc_aweme_lancet_ViewModelStoreLancet_put(this, str, viewModel);
    }

    public final Set<String> keys() {
        return new HashSet(this.map.keySet());
    }

    public final void androidx_lifecycle_ViewModelStore__clear$___twin___() {
        Iterator<ViewModel> it = this.map.values().iterator();
        while (it.hasNext()) {
            it.next().clear$lifecycle_viewmodel_release();
        }
        this.map.clear();
    }

    public static void androidx_lifecycle_ViewModelStore_com_ss_android_ugc_aweme_lancet_ViewModelStoreLancet_clear(ViewModelStore viewModelStore) {
        synchronized (viewModelStore) {
            viewModelStore.androidx_lifecycle_ViewModelStore__clear$___twin___();
        }
    }

    public final ViewModel androidx_lifecycle_ViewModelStore__get$___twin___(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.map.get(key);
    }

    public static ViewModel androidx_lifecycle_ViewModelStore_com_ss_android_ugc_aweme_lancet_ViewModelStoreLancet_get(ViewModelStore viewModelStore, String str) {
        ViewModel viewModelAndroidx_lifecycle_ViewModelStore__get$___twin___;
        synchronized (viewModelStore) {
            viewModelAndroidx_lifecycle_ViewModelStore__get$___twin___ = viewModelStore.androidx_lifecycle_ViewModelStore__get$___twin___(str);
        }
        return viewModelAndroidx_lifecycle_ViewModelStore__get$___twin___;
    }

    public final void androidx_lifecycle_ViewModelStore__put$___twin___(String key, ViewModel viewModel) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ViewModel viewModelPut = this.map.put(key, viewModel);
        if (viewModelPut != null) {
            viewModelPut.clear$lifecycle_viewmodel_release();
        }
    }

    public static void androidx_lifecycle_ViewModelStore_com_ss_android_ugc_aweme_lancet_ViewModelStoreLancet_put(ViewModelStore viewModelStore, String str, ViewModel viewModel) {
        synchronized (viewModelStore) {
            viewModelStore.androidx_lifecycle_ViewModelStore__put$___twin___(str, viewModel);
        }
    }
}
