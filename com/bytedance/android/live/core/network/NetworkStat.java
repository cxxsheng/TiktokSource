package com.bytedance.android.live.core.network;

/* loaded from: classes46.dex */
public class NetworkStat {
    public Status mStatus;
    public Throwable throwable;
    public static final NetworkStat LOADING = new NetworkStat(Status.RUNNING, null);
    public static final NetworkStat LOADED = new NetworkStat(Status.SUCCESS, null);

    public boolean isFailed() {
        if (this.mStatus == Status.FAILED) {
            return true;
        }
        return false;
    }

    public boolean isLoading() {
        if (this.mStatus == Status.RUNNING) {
            return true;
        }
        return false;
    }

    public boolean isSuccess() {
        if (this.mStatus == Status.SUCCESS) {
            return true;
        }
        return false;
    }

    public static NetworkStat error(Throwable th) {
        return new NetworkStat(Status.FAILED, th);
    }

    public NetworkStat(Status status, Throwable th) {
        this.mStatus = status;
        this.throwable = th;
    }

    public enum Status {
        RUNNING(0),
        SUCCESS(1),
        FAILED(-1);

        public final int mStatus;

        Status(int i) {
            this.mStatus = i;
        }
    }
}
