package com.bytedance.android.bst.impl.exception;

import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.btm.api.BtmHostDependManager;
import kotlin.jvm.internal.ALambdaS137S1000000_50;

/* loaded from: classes47.dex */
public final class PipelineExceptionKt {
    public static final void LIZ(String str) {
        if (!BtmHostDependManager.INSTANCE.getDebug()) {
            ExtKt.LIZJ("PipelineException", new ALambdaS137S1000000_50(str, 3));
            return;
        }
        throw new PipelineException(str);
    }
}
