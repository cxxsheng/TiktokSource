package com.bytedance.android.live.broadcast.category.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CategoryViewHolder extends RecyclerView.ViewHolder {
    public final PreviewCategoryViewModel a;
    public final CategoryScene b;
    public final boolean c;
    public final Lazy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryViewHolder(PreviewCategoryViewModel previewCategoryViewModel, CategoryScene scene, View itemView, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(previewCategoryViewModel, "previewCategoryViewModel");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = previewCategoryViewModel;
        this.b = scene;
        this.c = z;
        this.d = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 26));
    }
}
