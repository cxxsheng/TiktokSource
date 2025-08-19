package com.bytedance.android.ad.sheo.behavior.live;

import android.view.View;
import com.bytedance.android.ad.sheo.behavior.SHBehavior;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public interface SHLiveBehavior<T extends View> extends SHBehavior<T> {

    public static final class DefaultImpls {
        public static <T extends View> void onViewCreated(SHLiveBehavior<T> sHLiveBehavior, T view) {
            Intrinsics.checkNotNullParameter(view, "view");
            SHBehavior.DefaultImpls.onViewCreated(sHLiveBehavior, view);
        }
    }
}
