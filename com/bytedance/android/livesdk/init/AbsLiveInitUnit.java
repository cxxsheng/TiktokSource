package com.bytedance.android.livesdk.init;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class AbsLiveInitUnit {
    public final ReentrantLock initLock = new ReentrantLock();
    public volatile LiveInitStatus initStatus = LiveInitStatus.NOT_INIT;

    public abstract LiveInitUnitKey getUnitKey();

    public abstract LiveInitPoint initPoint();

    public abstract void initialize();

    public long postDelayTime() {
        return 0L;
    }

    public final ReentrantLock getInitLock() {
        return this.initLock;
    }

    public final LiveInitStatus getInitStatus() {
        return this.initStatus;
    }

    public InitThread lazyInitThread() {
        return InitThread.MAIN;
    }

    public final boolean needBlock() {
        if (initPoint() != LiveInitPoint.PRE_INIT && initPoint() != LiveInitPoint.COMPLETE_INIT) {
            return false;
        }
        return true;
    }

    public final void setInitStatus(LiveInitStatus liveInitStatus) {
        Intrinsics.checkNotNullParameter(liveInitStatus, "<set-?>");
        this.initStatus = liveInitStatus;
    }

    public final InitThread getInitThreadWithConfig(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return InitThread.WITH_CALLER;
                }
                return InitThread.WITH_CALLER;
            }
            return InitThread.MAIN;
        }
        return InitThread.BACK_GROUND;
    }
}
