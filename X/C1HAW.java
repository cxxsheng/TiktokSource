package X;

import rx.Scheduler;

/* renamed from: X.1HAW, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAW extends Scheduler {
    public static final C1HAW a = new C1HAW();

    @Override // rx.Scheduler
    public final C1HAL createWorker() {
        return new C1HAP();
    }
}
