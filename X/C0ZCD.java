package X;

import Y.AObjectS77S0200000_21;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZCD extends BaseModule {
    public CachalotFeedViewModule d;
    public C0Z4H<C898510Z6o> e;
    public AbstractC887860YlZ<Object> f;
    public final C0ZCE g = new C0ZCE(this);
    public boolean h;

    public final VosViewModel I0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return (VosViewModel) ViewModelProviders.of(fragmentActivity).get(VosViewModel.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        VosViewModel vosViewModelI0;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        VosViewModel vosViewModelI02 = I0();
        if ((vosViewModelI02 == null || (nextLiveData2 = vosViewModelI02.F) == null || !Intrinsics.areEqual(Boolean.valueOf(z), nextLiveData2.getValue())) && (vosViewModelI0 = I0()) != null && (nextLiveData = vosViewModelI0.F) != null) {
            nextLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof CachalotFeedViewModule)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof CachalotFeedViewModule)) {
            next = null;
        }
        this.d = (CachalotFeedViewModule) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0Z4H)) {
            next2 = null;
        }
        this.e = (C0Z4H) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof AbstractC887860YlZ)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (next3 instanceof AbstractC887860YlZ) {
            obj = next3;
        }
        this.f = (AbstractC887860YlZ) obj;
        C0Z4H<C898510Z6o> c0z4h = this.e;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 45));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        CachalotFeedViewModule cachalotFeedViewModule = this.d;
        View viewLJJIJL = null;
        if (cachalotFeedViewModule != null) {
            viewLJJIJL = cachalotFeedViewModule.LJJIJL();
        }
        if ((viewLJJIJL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null) {
            recyclerView.addOnScrollListener(this.g);
        }
    }
}
