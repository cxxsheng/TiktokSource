package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.favorites.auto_group.CollectionRecommendFoldersContainerViewHolder;
import com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10HA, reason: invalid class name */
/* loaded from: classes33.dex */
public class C10HA extends BaseAdapter<FavoritesFolderInfo> implements C18NZ {
    public static boolean C;
    public static boolean D = true;
    public final C10HB A = new InterfaceC1651606Rz() { // from class: X.10HB
        @Override // X.InterfaceC1651606Rz
        public final void LIZ(int i) {
            C10HA.C = true;
            if (this.LIZ.getBasicItemCount() == 0) {
                Fragment fragment = this.LIZ.x;
                if (fragment != null) {
                    C782160UfT c782160UfT = (C782160UfT) ViewModelProviders.of(fragment).get(C782160UfT.class);
                    c782160UfT.e.setValue(CollectionsKt__CollectionsKt.emptyList());
                    c782160UfT.f.setValue(1);
                    return;
                }
                return;
            }
            this.LIZ.notifyItemRemoved(i);
        }
    };
    public final C10HC B = new C10HF() { // from class: X.10HC
        @Override // X.C10HF
        public final void LIZ() {
            int basicItemCount = this.LIZ.getBasicItemCount() - 1;
            C10HA.D = false;
            if (this.LIZ.getBasicItemCount() == 0) {
                Fragment fragment = this.LIZ.x;
                if (fragment != null) {
                    ((C782160UfT) ViewModelProviders.of(fragment).get(C782160UfT.class)).f.setValue(1);
                    return;
                }
                return;
            }
            this.LIZ.notifyItemRemoved(basicItemCount);
        }
    };
    public Fragment x;
    public boolean y;
    public Function0<Unit> z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return super.getBasicItemCount() + (LLLLZIL() ? 1 : 0);
    }

    public final boolean LLLLZIL() {
        if (!this.y || PadCommonServiceImpl.LIZJ().isPad() || !ComplianceServiceProvider.businessService().isPersonalRecommendOn() || C || !D) {
            return false;
        }
        return true;
    }

    @Override // X.C18NZ
    public final void LJJLL(boolean z) {
        if (this.mItems.isEmpty() && !LLLLZIL()) {
            Function0<Unit> function0 = this.z;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (LLLLZIL() && i == getBasicItemCount() - 1) {
            return 1;
        }
        return 0;
    }

    public final void LLLLZLL(List<FavoritesFolderInfo> remoteData, boolean z) {
        Intrinsics.checkNotNullParameter(remoteData, "remoteData");
        if (z) {
            setData(CollectionsKt___CollectionsKt.toMutableList((Collection) remoteData));
            notifyDataSetChanged();
        } else {
            int size = this.mItems.size();
            this.mItems.addAll(remoteData);
            notifyItemRangeInserted(size, remoteData.size());
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i == 1) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d332c, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new CollectionRecommendFoldersContainerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3317, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        FavoritesFolderInfoViewHolderV2 favoritesFolderInfoViewHolderV2 = new FavoritesFolderInfoViewHolderV2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        favoritesFolderInfoViewHolderV2.f9763m = this.y;
        return favoritesFolderInfoViewHolderV2;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        FavoritesFolderInfoViewHolderV2 favoritesFolderInfoViewHolderV2;
        CollectionRecommendFoldersContainerViewHolder collectionRecommendFoldersContainerViewHolder;
        int itemViewType = getItemViewType(i);
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                if ((viewHolder instanceof CollectionRecommendFoldersContainerViewHolder) && (collectionRecommendFoldersContainerViewHolder = (CollectionRecommendFoldersContainerViewHolder) viewHolder) != null) {
                    collectionRecommendFoldersContainerViewHolder.h2(i, this.x);
                    collectionRecommendFoldersContainerViewHolder.f = this.A;
                    collectionRecommendFoldersContainerViewHolder.g = this.B;
                }
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", "personal_homepage");
                eventMapBuilder.appendParam("show_type", "card");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_folder_create_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.auto_group.AutoGroupMobHelper", "com.ss.android.ugc.aweme.favorites.auto_group.AutoGroupMobHelper", "mobRecommendShow", "(Z)V", "0");
                return;
            }
            return;
        }
        if (!(viewHolder instanceof FavoritesFolderInfoViewHolderV2) || (favoritesFolderInfoViewHolderV2 = (FavoritesFolderInfoViewHolderV2) viewHolder) == null) {
            return;
        }
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        FavoritesFolderInfo info = (FavoritesFolderInfo) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        favoritesFolderInfoViewHolderV2.k2(info, i);
        favoritesFolderInfoViewHolderV2.j2(i, String.valueOf(info.getId()));
    }
}
