package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ExperimentBinding;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGood;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodsCollectFragment;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20627715gu extends JediBaseSingleTypeAdapter<CollectionGood> {
    public final String A;
    public final InterfaceC20626815gl B;
    public final String C;
    public final Set<CollectionGood> D;
    public Fragment E;
    public boolean F;
    public final Fragment z;

    @Override // com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        if (this.y.getItemCount() == 0) {
            return LLLLLZ();
        }
        return this.y.getItemCount() + LLLLLZ();
    }

    @Override // X.C0DXG, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.D.clear();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onShowFooterChanged(boolean z) {
        if (z) {
            notifyItemInserted(getItemCount() - 1);
        } else {
            notifyItemRemoved(getItemCount());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter
    public final JediViewHolder LLLLZ(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (ExperimentBinding.collectGoodPageConfig() != 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0728, parent, false);
            ProfileDarkBgExp.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
            return new C20627015gn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.A, this.z.getFragmentManager(), this.B, this.D, this.C, this.E);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0727, parent, false);
        ProfileDarkBgExp.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "apply(...)");
        return new C20626915gm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.A, this.z.getFragmentManager(), this.B, this.D, this.C, this.E);
    }

    @Override // com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter, com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(List<CollectionGood> list, Function0<Unit> function0) {
        GoodsCollectFragment goodsCollectFragment;
        GoodsCollectFragment goodsCollectFragment2;
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.isEmpty()) {
            DiffableAdapter.DefaultImpls.submitList(this, list, function0);
            this.F = false;
            Fragment fragment = this.E;
            if ((fragment instanceof GoodsCollectFragment) && (goodsCollectFragment2 = (GoodsCollectFragment) fragment) != null) {
                goodsCollectFragment2.HV(list.isEmpty());
                return;
            }
            return;
        }
        if (!this.F) {
            return;
        }
        this.F = false;
        DiffableAdapter.DefaultImpls.submitList(this, list, function0);
        Fragment fragment2 = this.E;
        if (!(fragment2 instanceof GoodsCollectFragment) || (goodsCollectFragment = (GoodsCollectFragment) fragment2) == null) {
            return;
        }
        goodsCollectFragment.HV(list.isEmpty());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20627715gu(Fragment parentFragment, String str, ListMiddleware listMiddleware, C20627915gw listener, String str2) {
        super(parentFragment, new DiffUtil.ItemCallback<CollectionGood>() { // from class: X.15gr
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(CollectionGood collectionGood, CollectionGood collectionGood2) {
                CollectionGood p0 = collectionGood;
                CollectionGood p1 = collectionGood2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0.getItemId(), p1.getItemId());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(CollectionGood collectionGood, CollectionGood collectionGood2) {
                CollectionGood p0 = collectionGood;
                CollectionGood p1 = collectionGood2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0.getItemId(), p1.getItemId());
            }
        }, listMiddleware);
        Intrinsics.checkNotNullParameter(parentFragment, "parentFragment");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.z = parentFragment;
        this.A = str;
        this.B = listener;
        this.C = str2;
        this.D = new LinkedHashSet();
    }
}
