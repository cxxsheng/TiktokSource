package com.bytedance.android.ad.sheo.components;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHEngine;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHFrameLayoutComponent extends SHComponent<FrameLayout> {
    @Override // com.bytedance.android.ad.sheo.SHComponent
    public FrameLayout createView() {
        return new FrameLayout(getMContext());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHFrameLayoutComponent(Context context, SHEngine engine) {
        super(context, engine);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
    }
}
