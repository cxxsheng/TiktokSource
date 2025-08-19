package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;

/* renamed from: X.0ZK2, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZK2 implements InterfaceC872300Y3t {
    public final /* synthetic */ SearchGridCommodityFragment a;

    @Override // X.InterfaceC872300Y3t
    public final String getIdentifier() {
        return "key_container_search_live";
    }

    @Override // X.InterfaceC872300Y3t
    public final Object getAdapter() {
        return this.a.RV();
    }

    @Override // X.InterfaceC872300Y3t
    public final Fragment getContainerFragment() {
        SearchGridCommodityFragment searchGridCommodityFragment = this.a;
        searchGridCommodityFragment.qS();
        return searchGridCommodityFragment;
    }

    @Override // X.InterfaceC872300Y3t
    public final boolean isActive() {
        return this.a.isViewValid();
    }

    @Override // X.InterfaceC872300Y3t
    public final Context getContext() {
        FragmentActivity activity = this.a.getActivity();
        if (activity == null) {
            return this.a.getMRecyclerView().getContext();
        }
        return activity;
    }

    @Override // X.InterfaceC872300Y3t
    public final boolean M() {
        if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED && this.a.getUserVisibleHint() && this.a.rX()) {
            return true;
        }
        return false;
    }

    public C0ZK2(SearchGridCommodityFragment searchGridCommodityFragment) {
        this.a = searchGridCommodityFragment;
    }
}
