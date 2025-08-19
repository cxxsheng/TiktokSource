package com.bytedance.android.btm.api.inner;

import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public interface IALogWriter {
    void log(String str, boolean z, Function0<? extends Object> function0, Integer num);

    void logAsync(String str, boolean z, Function0<? extends Object> function0);

    public static final class DefaultImpls {
        public static /* synthetic */ void log$default(IALogWriter iALogWriter, String str, boolean z, Function0 function0, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    num = null;
                }
                iALogWriter.log(str, z, function0, num);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
    }
}
