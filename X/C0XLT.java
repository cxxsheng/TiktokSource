package X;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XLT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XLT extends C0XLU {
    public String A;

    @Override // X.C0XLU
    public final int LLLLZIL() {
        return 0;
    }

    public C0XLT(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.A = "";
    }

    @Override // X.C0XLU, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.group.viewHolder.FollowingGroupSelectViewHolder");
        C851400XLj c851400XLj = (C851400XLj) viewHolder;
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        c851400XLj.h2((IMUser) obj, 0, this.A);
        c851400XLj.b = this.y;
    }
}
