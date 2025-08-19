package com.bytedance.android.ecom.arch.slice.utils;

import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public final class SlcLogUtil {
    public static final SlcLogUtil INSTANCE = new SlcLogUtil();

    public final void d(Function1<? super SlcLogBuilder, Unit> function1) {
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null) {
            config.log(3, function1);
        }
    }

    public final void e(Function1<? super SlcLogBuilder, Unit> function1) {
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null) {
            config.log(6, function1);
        }
    }
}
