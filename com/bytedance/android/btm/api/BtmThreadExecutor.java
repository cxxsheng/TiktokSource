package com.bytedance.android.btm.api;

/* loaded from: classes47.dex */
public interface BtmThreadExecutor {
    void submitCPUTask(Runnable runnable, boolean z);

    void submitIOTask(Runnable runnable, boolean z);

    void submitScheduledTask(Runnable runnable, long j);

    public static final class DefaultImpls {
        public static /* synthetic */ void submitCPUTask$default(BtmThreadExecutor btmThreadExecutor, Runnable runnable, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                btmThreadExecutor.submitCPUTask(runnable, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitCPUTask");
        }

        public static /* synthetic */ void submitIOTask$default(BtmThreadExecutor btmThreadExecutor, Runnable runnable, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                btmThreadExecutor.submitIOTask(runnable, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitIOTask");
        }
    }
}
