package com.bytedance.android.live.core.tetris.template;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class TemplateLogger {
    public static final String LIZ;

    static {
        new TemplateLogger();
        LIZ = "ttlive_template_logger";
    }

    @JvmStatic
    public static final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i(LIZ, msg);
    }
}
