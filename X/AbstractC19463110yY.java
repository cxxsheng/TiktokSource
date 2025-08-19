package X;

import Y.AObjectS144S0100000_4;
import Y.AObjectS175S0100000_38;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19463110yY extends BaseAdapter<Object> {
    public final Map<String, String> A;
    public final Lazy B;
    public View C;
    public RecyclerView D;
    public final FragmentActivity x;
    public final LifecycleOwner y;
    public final boolean z;

    public abstract void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder);

    public abstract void LLLLZLLIL(Object obj, RecyclerView.ViewHolder viewHolder, int i);

    public abstract RecyclerView.ViewHolder LLLLZLLLI(ViewGroup viewGroup, String str);

    public abstract RecyclerView.ViewHolder LLLZ(ViewGroup viewGroup, String str);

    public abstract void LLLZI(int i);

    public final int LLLLZIL() {
        if (this.C == null) {
            return 0;
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        if (super.getBasicItemCount() == 0) {
            return 0;
        }
        return super.getBasicItemCount() + LLLLZIL();
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.D = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.D = null;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof AbstractC19463610yd) {
            ((AbstractC19463610yd) holder).h2();
        } else {
            if (!(holder instanceof C1334180kiL)) {
                return;
            }
            ((C1334180kiL) holder).bind();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i < LLLLZIL()) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        Object obj = this.mItems.get(i - LLLLZIL());
        if (obj instanceof C01G7) {
            return ((C01G7) obj).LIZ;
        }
        if (obj instanceof AnonymousClass1106) {
            return ((AnonymousClass1106) obj).LIZ;
        }
        if (obj instanceof C0XKX) {
            return ((C0XKX) obj).LIZ;
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public void setData(List<Object> list) {
        Parcelable parcelableOnSaveInstanceState;
        RecyclerView.LayoutManager layoutManager;
        RecyclerView.LayoutManager layoutManager2;
        if (list != null && !list.isEmpty()) {
            Collection collectionEmptyList = this.mItems;
            if (collectionEmptyList == null) {
                collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.mItems = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            if (collectionEmptyList != null && !collectionEmptyList.isEmpty()) {
                final List mutableList = CollectionsKt___CollectionsKt.toMutableList(collectionEmptyList);
                final List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                if (this.C != null) {
                    mutableList.add(0, "0");
                    mutableList2.add(0, "0");
                }
                DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(mutableList, mutableList2) { // from class: X.0912
                    public final List<Object> a;
                    public final List<Object> b;

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getNewListSize() {
                        return this.b.size();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getOldListSize() {
                        return this.a.size();
                    }

                    {
                        Intrinsics.checkNotNullParameter(mutableList, "oldList");
                        Intrinsics.checkNotNullParameter(mutableList2, "newList");
                        this.a = mutableList;
                        this.b = mutableList2;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areContentsTheSame(int i, int i2) {
                        Object obj = this.a.get(i);
                        Object obj2 = this.b.get(i2);
                        if ((obj instanceof AnonymousClass1106) && (obj2 instanceof AnonymousClass1106)) {
                            return Intrinsics.areEqual(((AnonymousClass1106) obj).LIZIZ, ((AnonymousClass1106) obj2).LIZIZ);
                        }
                        return Intrinsics.areEqual(obj, obj2);
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areItemsTheSame(int i, int i2) {
                        Object obj = this.a.get(i);
                        Object obj2 = this.b.get(i2);
                        if ((obj instanceof AnonymousClass1106) && (obj2 instanceof AnonymousClass1106)) {
                            return Intrinsics.areEqual(((AnonymousClass1106) obj).LIZIZ.getUid(), ((AnonymousClass1106) obj2).LIZIZ.getUid());
                        }
                        return Intrinsics.areEqual(obj, obj2);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                RecyclerView recyclerView = this.D;
                if (SettingsManager.getInstance().getBooleanValue("diff_util_save_state_switch", true)) {
                    if (recyclerView != null && (layoutManager2 = recyclerView.getLayoutManager()) != null) {
                        parcelableOnSaveInstanceState = layoutManager2.onSaveInstanceState();
                    } else {
                        parcelableOnSaveInstanceState = null;
                    }
                    diffResultCalculateDiff.dispatchUpdatesTo(this);
                    if (parcelableOnSaveInstanceState != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                        layoutManager.onRestoreInstanceState(parcelableOnSaveInstanceState);
                        return;
                    }
                    return;
                }
                diffResultCalculateDiff.dispatchUpdatesTo(this);
                return;
            }
            notifyDataSetChanged();
            return;
        }
        notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLZI(i);
        int iLLLLZIL = i - LLLLZIL();
        int basicItemViewType = getBasicItemViewType(i);
        if (basicItemViewType != 1) {
            if (basicItemViewType != 8 && basicItemViewType != 16 && basicItemViewType != 10 && basicItemViewType != 11) {
                return;
            }
            Object obj = this.mItems.get(iLLLLZIL);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.RelationStatusItem");
            ((C0XKV) holder).j2((C0XKX) obj);
            return;
        }
        LLLLZLL(i, holder);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        String str;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1299610joa c1299610joa = ((C19454010x5) this.B.getValue()).f;
        if (c1299610joa == null || (str = c1299610joa.LIZ) == null) {
            str = "";
        }
        if (i != 1) {
            if (i != 8 && i != 16) {
                if (i != Integer.MAX_VALUE) {
                    if (i != 10 && i != 11) {
                        return LLLLZLLLI(parent, str);
                    }
                } else {
                    final View view = this.C;
                    Intrinsics.checkNotNull(view);
                    return new RecyclerView.ViewHolder(view) { // from class: X.10yq
                    };
                }
            }
            return new C0XKV(parent);
        }
        return LLLZ(parent, str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        for (Object obj : payloads) {
            if ((obj instanceof String) && obj != null && getBasicItemViewType(i) == 1) {
                LLLLZLLIL(obj, holder, i);
            }
        }
    }

    public AbstractC19463110yY(FragmentActivity activity, FollowerRelationFragment parent, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = parent;
        this.z = z;
        this.A = new LinkedHashMap();
        this.B = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 261));
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 415));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(c08cqLIZ, new AObjectS144S0100000_4(this, 78));
        iUserService.LJJIIJ(c08cqLIZ, new AObjectS175S0100000_38(this, 71));
        iUserService.LJJIZ(c08cqLIZ, new AObjectS144S0100000_4(this, 79));
    }
}
