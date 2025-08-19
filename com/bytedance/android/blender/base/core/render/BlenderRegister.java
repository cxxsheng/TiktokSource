package com.bytedance.android.blender.base.core.render;

import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;

/* loaded from: classes7.dex */
public final class BlenderRegister {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZ() {
        if (!LIZ.compareAndSet(false, true)) {
            return;
        }
        SliceRender sliceRender = SliceRender.INSTANCE;
        sliceRender.registerCustomElement("BlenderView", AFLambdaS359S0000000_7.get$arr$(0));
        sliceRender.registerCustomElement("BlenderLynxView", AFLambdaS368S0000000_14.get$arr$(0));
        sliceRender.registerCustomElement("BlenderLynxAir", AFLambdaS368S0000000_14.get$arr$(1));
    }
}
