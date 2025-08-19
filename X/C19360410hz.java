package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.recommenduser.single.RecUserSingleCardViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19360410hz extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final RecUserSingleCardViewModel a;
    public final Fragment b;
    public final Fragment c;
    public final List<C439301ga> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        AbstractC19360510i0 abstractC19360510i0;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.itemView.setRotation(0.0f);
        holder.itemView.setTranslationX(0.0f);
        holder.itemView.setTranslationY(0.0f);
        holder.itemView.setAlpha(1.0f);
        if ((holder instanceof AbstractC19360510i0) && (abstractC19360510i0 = (AbstractC19360510i0) holder) != null) {
            abstractC19360510i0.e = false;
            abstractC19360510i0.j2();
        }
    }

    public final void LLLLIL(List<C439301ga> data) {
        String uid;
        User userLIZIZ;
        User userLIZIZ2;
        Intrinsics.checkNotNullParameter(data, "data");
        final List oldData = CollectionsKt___CollectionsKt.toMutableList((Collection) this.d);
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(data);
        final List<C439301ga> newData = this.d;
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        Intrinsics.checkNotNullParameter(newData, "newData");
        DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.100O
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return newData.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return oldData.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return Intrinsics.areEqual(oldData.get(i), newData.get(i2));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                String uid2;
                User userLIZIZ3;
                User userLIZIZ4;
                C439301ga c439301ga = oldData.get(i);
                String uid3 = null;
                if (c439301ga != null && (userLIZIZ4 = c439301ga.LIZIZ()) != null) {
                    uid2 = userLIZIZ4.getUid();
                } else {
                    uid2 = null;
                }
                C439301ga c439301ga2 = newData.get(i2);
                if (c439301ga2 != null && (userLIZIZ3 = c439301ga2.LIZIZ()) != null) {
                    uid3 = userLIZIZ3.getUid();
                }
                return TextUtils.equals(uid2, uid3);
            }
        }).dispatchUpdatesTo(this);
        if (!this.d.isEmpty()) {
            RecUserSingleCardViewModel recUserSingleCardViewModel = this.a;
            C439301ga c439301ga = (C439301ga) ((ArrayList) this.d).get(0);
            C439301ga value = recUserSingleCardViewModel.c.getValue();
            String uid2 = null;
            if (value != null && (userLIZIZ2 = value.LIZIZ()) != null) {
                uid = userLIZIZ2.getUid();
            } else {
                uid = null;
            }
            if (c439301ga != null && (userLIZIZ = c439301ga.LIZIZ()) != null) {
                uid2 = userLIZIZ.getUid();
            }
            if (!TextUtils.equals(uid, uid2) && c439301ga != null) {
                recUserSingleCardViewModel.d++;
                recUserSingleCardViewModel.c.setValue(c439301ga);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecUserSingleCardViewModel recUserSingleCardViewModel = this.a;
        Fragment fragment = this.b;
        Fragment fragment2 = this.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11d4, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C19360610i1(recUserSingleCardViewModel, fragment, fragment2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        User userLIZIZ;
        String uid;
        String uid2;
        User userLIZIZ2;
        User userLIZIZ3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AbstractC19360510i0 abstractC19360510i0 = (AbstractC19360510i0) holder;
        Object obj = CollectionsKt___CollectionsKt.toList(this.d).get(i);
        Intrinsics.checkNotNull(obj);
        C439301ga data = (C439301ga) obj;
        abstractC19360510i0.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        C439301ga value = abstractC19360510i0.a.c.getValue();
        abstractC19360510i0.d = data;
        abstractC19360510i0.h2(data);
        String uid3 = null;
        if (!Intrinsics.areEqual(abstractC19360510i0.d, value)) {
            if (value != null && (userLIZIZ3 = value.LIZIZ()) != null) {
                uid = userLIZIZ3.getUid();
            } else {
                uid = null;
            }
            C439301ga c439301ga = abstractC19360510i0.d;
            if (c439301ga != null && (userLIZIZ2 = c439301ga.LIZIZ()) != null) {
                uid2 = userLIZIZ2.getUid();
            } else {
                uid2 = null;
            }
            if (!TextUtils.equals(uid, uid2)) {
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind: handleCardAtFirst curAdapterPos= ");
        sb.append(i);
        sb.append(" curLayoutPos ");
        sb.append(abstractC19360510i0.getLayoutPosition());
        sb.append(" curUid = ");
        C439301ga c439301ga2 = abstractC19360510i0.d;
        if (c439301ga2 != null && (userLIZIZ = c439301ga2.LIZIZ()) != null) {
            uid3 = userLIZIZ.getUid();
        }
        sb.append(uid3);
        StringBuilderCache.release(sb);
        C439301ga data2 = abstractC19360510i0.d;
        Intrinsics.checkNotNull(data2);
        Intrinsics.checkNotNullParameter(data2, "data");
        abstractC19360510i0.e = true;
        abstractC19360510i0.i2(data2);
    }

    public C19360410hz(RecUserSingleCardViewModel singleViewModel, Fragment fragment, Fragment fragment2) {
        Intrinsics.checkNotNullParameter(singleViewModel, "singleViewModel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = singleViewModel;
        this.b = fragment;
        this.c = fragment2;
        this.d = new ArrayList();
    }
}
