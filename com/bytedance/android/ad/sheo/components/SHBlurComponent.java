package com.bytedance.android.ad.sheo.components;

import android.content.Context;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHEngine;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHBlurComponent extends SHComponent<View> {
    @Override // com.bytedance.android.ad.sheo.SHComponent
    public View createView() {
        return new View(getMContext());
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void renderSelf() {
        super.renderSelf();
        setBackground(ViewCompat.MEASURED_STATE_MASK);
        float f = getFloatProperties()[40];
        if (f > 0.0f && f < 1.0f) {
            getMView().setAlpha(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHBlurComponent(Context context, SHEngine engine) {
        super(context, engine);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
    }
}
