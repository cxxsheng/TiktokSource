package com.bytedance.android.ec.hybrid.list.view;

import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public final class ECHybridRecyclerView$firstPageVisibilityChangeCompensate$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Ref.BooleanRef $compensated;
    public final /* synthetic */ ECHybridRecyclerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECHybridRecyclerView$firstPageVisibilityChangeCompensate$1(Ref.BooleanRef booleanRef, ECHybridRecyclerView eCHybridRecyclerView) {
        super(0);
        this.$compensated = booleanRef;
        this.this$0 = eCHybridRecyclerView;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        if (!this.$compensated.element && Intrinsics.areEqual(this.this$0.s, Boolean.TRUE)) {
            this.$compensated.element = true;
            this.this$0.LJJJ((AnonymousClass1) new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$firstPageVisibilityChangeCompensate$1.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder) {
                    BaseViewHolder it = baseViewHolder;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.onPageVisibleChange(true, "page", "top_tab");
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }
}
