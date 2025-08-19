package com.bytedance.android.ad.sheo.behavior.live.p001default;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.sheo.behavior.live.SHLiveBehavior;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHDefaultLiveBehavior implements SHLiveBehavior<View> {
    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public void release() {
    }

    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public void onViewCreated(View view) {
        SHLiveBehavior.DefaultImpls.onViewCreated(this, view);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public View createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new View(context);
    }
}
