package com.bytedance.android.ad.sheo.behavior.live;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.sheo.behavior.live.SHLiveBehavior;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHLiveBehaviorWrapper<T extends View> implements SHLiveBehavior<T> {
    public final SHLiveBehavior<T> behavior;

    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public void release() {
        this.behavior.release();
    }

    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public void onViewCreated(T t2) {
        SHLiveBehavior.DefaultImpls.onViewCreated(this, t2);
    }

    public SHLiveBehaviorWrapper(SHLiveBehavior<T> behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.behavior = behavior;
    }

    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public T createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.behavior.createView(context);
    }
}
