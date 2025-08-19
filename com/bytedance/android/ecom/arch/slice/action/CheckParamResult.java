package com.bytedance.android.ecom.arch.slice.action;

/* loaded from: classes53.dex */
public final class CheckParamResult<ActionParams> {
    public static final Companion Companion = new Companion();
    public final boolean LIZ;
    public final String LIZIZ;
    public final ActionParams LIZJ;

    public static final class Companion {
        public final <ActionParams> CheckParamResult<ActionParams> errorResult(String str) {
            return new CheckParamResult<>(null, str, false);
        }

        public final <ActionParams> CheckParamResult<ActionParams> normalResult(ActionParams actionparams) {
            return new CheckParamResult<>(actionparams, null, true);
        }

        public final <ActionParams> CheckParamResult<ActionParams> warningResult(String str, ActionParams actionparams) {
            return new CheckParamResult<>(actionparams, str, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CheckParamResult(Object obj, String str, boolean z) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = obj;
    }
}
