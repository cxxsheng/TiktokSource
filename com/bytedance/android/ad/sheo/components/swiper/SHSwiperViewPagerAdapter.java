package com.bytedance.android.ad.sheo.components.swiper;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sheo.SHComponent;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SHSwiperViewPagerAdapter extends RecyclerView.Adapter<SwiperCommonHolder> {
    public final List<SHComponent<View>> mChildren;

    public final int getRealItemCount() {
        return this.mChildren.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.mChildren.isEmpty()) {
            return 0;
        }
        return (UserPublishActiveness.INVALID_VALUE / this.mChildren.size()) * this.mChildren.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return getRealPosition(i);
    }

    public final int getRealPosition(int i) {
        return i % this.mChildren.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SHSwiperViewPagerAdapter(List<? extends SHComponent<View>> mChildren) {
        Intrinsics.checkNotNullParameter(mChildren, "mChildren");
        this.mChildren = mChildren;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(SwiperCommonHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.unbindView();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(SwiperCommonHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.unbindView();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(SwiperCommonHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int realPosition = getRealPosition(i);
        if (realPosition >= 0 && realPosition < this.mChildren.size()) {
            holder.bindView(this.mChildren.get(realPosition));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SwiperCommonHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "parent.context");
        SwiperItemLayout swiperItemLayout = new SwiperItemLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(swiperItemLayout, new FrameLayout.LayoutParams(-1, -1));
        return new SwiperCommonHolder(swiperItemLayout);
    }
}
