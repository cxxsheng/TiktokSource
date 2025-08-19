package com.bytedance.android.ad.sheo.components.custom.live;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.behavior.live.SHLiveBehavior;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHLiveComponent<T extends View> extends SHComponent<View> {
    public final SHLiveBehavior<T> shLiveBehavior;

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public View createView() {
        return this.shLiveBehavior.createView(getMContext());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHLiveComponent(Context context, SHEngine engine, SHLiveBehavior<T> shLiveBehavior) {
        super(context, engine);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(shLiveBehavior, "shLiveBehavior");
        this.shLiveBehavior = shLiveBehavior;
    }
}
