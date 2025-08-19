package com.bytedance.android.gamecp.base.core.service.depend;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudGameCloseReason {
    public static final Companion Companion = new Companion();
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public final String getFailMsg() {
        return this.LIZLLL;
    }

    public final boolean getForbidTrack() {
        return this.LJ;
    }

    public final String getFrom() {
        return this.LIZIZ;
    }

    public final int getStatus() {
        return this.LIZ;
    }

    public final boolean isOpenGameFail() {
        return this.LIZJ;
    }

    public static final class Companion {
        public final CloudGameCloseReason fromSuc(String from, CloudGameCloseStatus status) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(status, "status");
            return new CloudGameCloseReason(status.getStatus(), from, "", false, false);
        }

        public final CloudGameCloseReason fromFail(String from, CloudGameCloseStatus status, String failMsg, boolean z) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(failMsg, "failMsg");
            return new CloudGameCloseReason(status.getStatus(), from, failMsg, true, z);
        }
    }

    public CloudGameCloseReason(int i, String from, String failMsg, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(failMsg, "failMsg");
        this.LIZ = i;
        this.LIZIZ = from;
        this.LIZJ = z;
        this.LIZLLL = failMsg;
        this.LJ = z2;
    }
}
