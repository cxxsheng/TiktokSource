package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdEggData;
import com.ss.android.ugc.aweme.commercialize.search.viewmodel.SearchAdEggViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YXO, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YXO extends BaseModule {
    public C0Z4H<C898510Z6o> d;
    public SearchAdEggViewModel e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 631));

    public final void I0(SearchAdEggData searchAdEggData) {
        if (this.e == null) {
            SearchAdEggViewModel searchAdEggViewModel = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ((Fragment) this.f.getValue(), null, true);
            if (viewModelProviderLIZ != null) {
                searchAdEggViewModel = (SearchAdEggViewModel) viewModelProviderLIZ.get(SearchAdEggViewModel.class);
            }
            this.e = searchAdEggViewModel;
        }
        C0YOZ.LJFF(searchAdEggData);
        SearchAdEggViewModel searchAdEggViewModel2 = this.e;
        if (searchAdEggViewModel2 != null) {
            searchAdEggViewModel2.c = (Fragment) this.f.getValue();
        }
        SearchAdEggViewModel searchAdEggViewModel3 = this.e;
        if (searchAdEggViewModel3 != null) {
            searchAdEggViewModel3.Yk1(searchAdEggData, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0Z4H)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        this.d = (C0Z4H) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof AbstractC887860YlZ)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        boolean z = next2 instanceof AbstractC887860YlZ;
        C0Z4H<C898510Z6o> c0z4h = this.d;
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 244));
        }
    }
}
