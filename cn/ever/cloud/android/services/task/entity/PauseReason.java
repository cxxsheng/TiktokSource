package cn.ever.cloud.android.services.task.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public enum PauseReason {
    Manual { // from class: cn.ever.cloud.android.services.task.entity.PauseReason.Manual
        @Override // cn.ever.cloud.android.services.task.entity.PauseReason
        public boolean isAbleToResumeBy(PauseReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            if (super.isAbleToResumeBy(reason)) {
                return true;
            }
            return false;
        }
    },
    WifiToCell(1),
    Unknown(255);

    public static final Companion Companion = new Companion();
    public final int intVal;

    public final int getIntVal() {
        return this.intVal;
    }

    public boolean isAbleToResumeBy(PauseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason != Manual && reason != this) {
            return false;
        }
        return true;
    }

    public static final class Companion {
        public final PauseReason from(int i) {
            PauseReason pauseReason = PauseReason.Manual;
            if (i != pauseReason.getIntVal()) {
                PauseReason pauseReason2 = PauseReason.WifiToCell;
                if (i != pauseReason2.getIntVal()) {
                    PauseReason pauseReason3 = PauseReason.Unknown;
                    if (i != pauseReason3.getIntVal()) {
                        return null;
                    }
                    return pauseReason3;
                }
                return pauseReason2;
            }
            return pauseReason;
        }
    }

    PauseReason(int i) {
        this.intVal = i;
    }
}
