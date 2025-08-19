package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS991S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.055m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13383055m extends RecyclerView.Adapter<C13382055l> {
    public final List<? extends User> a;
    public final Function1<User, Unit> b;
    public final int c;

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
        return new C13382055l(parent, new ALambdaS991S0100000_2(this, 14));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        User user;
        SimpleDraweeView simpleDraweeView;
        C13382055l holder = (C13382055l) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends User> list = this.a;
        if (list != null) {
            user = list.get(i);
        } else {
            user = null;
        }
        holder.getClass();
        if (user != null) {
            if (!TextUtils.isEmpty(user.getNickname()) && (simpleDraweeView = holder.b) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("删除");
                sb.append(user.getNickname());
                simpleDraweeView.setContentDescription(StringBuilderCache.release(sb));
            }
            AVFrescoHelper.bindImage(holder.b, user.getAvatarThumb());
        }
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i == getItemCount() - 1) {
            marginLayoutParams.setMargins(this.c, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            marginLayoutParams.setMarginStart(this.c);
        } else {
            marginLayoutParams.setMargins(0, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            marginLayoutParams.setMarginStart(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13383055m(LifecycleOwner owner, List<? extends User> list, Function1<? super User, Unit> function1) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = list;
        this.b = function1;
        this.c = (int) UIUtils.dip2Px((Context) owner, 16.0f);
    }
}
