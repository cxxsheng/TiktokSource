package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS991S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1288704uI extends RecyclerView.Adapter<C1244804nD> {
    public final List<? extends User> a;
    public final Function1<User, Unit> b;
    public final String c;
    public final int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends User> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1244804nD(parent, new ALambdaS991S0100000_2(this, 0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        User user;
        C1244804nD holder = (C1244804nD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ALogger.i("SearchHeadListAdapter", "SearchHeadListAdapter: onBindViewHolder");
        List<? extends User> list = this.a;
        if (list != null && (user = list.get(i)) != null) {
            ImageUtil.LJIIL(holder.b, user.getAvatarThumb());
        } else {
            holder.getClass();
        }
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i == getItemCount() - 1) {
            marginLayoutParams.setMargins(this.d, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            marginLayoutParams.setMarginStart(this.d);
        } else {
            marginLayoutParams.setMargins(0, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            marginLayoutParams.setMarginStart(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1288704uI(LifecycleOwner owner, List<? extends User> list, Function1<? super User, Unit> function1) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = list;
        this.b = function1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchHeadListAdapter[");
        sb.append(hashCode());
        sb.append(']');
        this.c = StringBuilderCache.release(sb);
        this.d = (int) UIUtils.dip2Px((Context) owner, 16.0f);
    }
}
