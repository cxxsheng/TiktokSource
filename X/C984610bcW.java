package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import kotlin.Lazy;

/* renamed from: X.0bcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984610bcW extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public final MutableLiveData<Integer> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public RecyclerView d;
    public C986330bfI e;
    public NearbyC2FeedPrerenderPoolManager f;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C986330bfI c986330bfI = this.e;
        if (c986330bfI != null) {
            c986330bfI.clear();
        }
        this.e = null;
        NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager = this.f;
        if (nearbyC2FeedPrerenderPoolManager != null) {
            nearbyC2FeedPrerenderPoolManager.LIZIZ();
        }
        this.f = null;
        this.d = null;
    }

    public final NearbyC2FeedPrerenderPoolManager Yk1(RecyclerView.RecycledViewPool recycledViewPool) {
        if (this.f == null) {
            Lazy lazy = NearbyC2FeedPreRenderExp.LIZ;
            if (NearbyC2FeedPreRenderExp.LJIIIZ) {
                this.f = new NearbyC2FeedPrerenderPoolManager(recycledViewPool);
            }
        }
        return this.f;
    }

    public final C986330bfI Zk1(RecyclerView recyclerView) {
        C986330bfI c986330bfI;
        this.d = recyclerView;
        if (this.e == null) {
            RecyclerView.RecycledViewPool recycledViewPool = recyclerView.getRecycledViewPool();
            if (recycledViewPool != null) {
                c986330bfI = new C986330bfI(recycledViewPool, Yk1(recycledViewPool), new InterfaceC985790beQ() { // from class: X.0bdF
                    @Override // X.InterfaceC985790beQ
                    public final RecyclerView.LayoutManager getLayoutManager() {
                        RecyclerView recyclerView2 = this.LIZ.d;
                        if (recyclerView2 != null) {
                            return recyclerView2.getLayoutManager();
                        }
                        return null;
                    }
                });
            } else {
                c986330bfI = new C986330bfI();
            }
            this.e = c986330bfI;
            c986330bfI.LJI = NearbyC2MultiTabOptExperiment.LIZJ().LJII();
        }
        return this.e;
    }
}
