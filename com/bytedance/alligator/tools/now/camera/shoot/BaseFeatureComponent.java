package com.bytedance.alligator.tools.now.camera.shoot;

import X.C0HHW;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class BaseFeatureComponent {
    public final Context LIZ;
    public final Lazy LIZIZ;

    public final boolean LIZ() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.LIZIZ.getValue();
        if (accessibilityManager != null) {
            return C0HHW.LIZ(accessibilityManager);
        }
        return false;
    }

    public BaseFeatureComponent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 52));
    }
}
