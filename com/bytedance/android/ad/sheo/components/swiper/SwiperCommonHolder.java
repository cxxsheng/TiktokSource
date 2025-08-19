package com.bytedance.android.ad.sheo.components.swiper;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ad.sheo.SHComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SwiperCommonHolder extends RecyclerView.ViewHolder {
    public final SwiperItemLayout swiperItemLayout;

    public final void unbindView() {
        this.swiperItemLayout.unbindView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiperCommonHolder(SwiperItemLayout swiperItemLayout) {
        super(swiperItemLayout);
        Intrinsics.checkNotNullParameter(swiperItemLayout, "swiperItemLayout");
        this.swiperItemLayout = swiperItemLayout;
    }

    public final void bindView(SHComponent<View> shComponent) {
        Intrinsics.checkNotNullParameter(shComponent, "shComponent");
        this.swiperItemLayout.bindView(shComponent);
    }
}
