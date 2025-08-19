package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0bUI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979510bUI extends ViewModel {
    public final Map<Fragment, DitoViewModel> a = new LinkedHashMap();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Iterator it = ((LinkedHashMap) this.a).values().iterator();
        while (it.hasNext()) {
            ((DitoViewModel) it.next()).LJIIZILJ();
        }
        super.onCleared();
    }

    public final DitoDataCenter Yk1(DitoFragment ditoFragment) {
        DitoViewModel ditoViewModel;
        if (ditoFragment == null || (ditoViewModel = (DitoViewModel) ((LinkedHashMap) this.a).get(ditoFragment)) == null) {
            return null;
        }
        return ditoViewModel.g;
    }
}
