package com.bytedance.android.live.platformplayer.subcamera;

/* loaded from: classes34.dex */
public abstract class SubStreamState {
    public final long LIZ;
    public final boolean LIZIZ;

    public /* synthetic */ SubStreamState(long j, boolean z, int i) {
        this(j, z);
    }

    public final long getStreamId() {
        return this.LIZ;
    }

    public final boolean isSubStream() {
        return this.LIZIZ;
    }

    public static final class SubStreamOut extends SubStreamState {
        public static final SubStreamOut INSTANCE = new SubStreamOut();

        /* JADX WARN: Multi-variable type inference failed */
        public SubStreamOut() {
            super(0L, false, 0 == true ? 1 : 0);
        }
    }

    public static final class SubStreamError extends SubStreamState {
        public SubStreamError(long j, boolean z) {
            super(j, z, 0);
        }
    }

    public static final class SubStreamLoading extends SubStreamState {
        public SubStreamLoading(long j, boolean z) {
            super(j, z, 0);
        }
    }

    public static final class SubStreamShowing extends SubStreamState {
        public SubStreamShowing(long j, boolean z) {
            super(j, z, 0);
        }
    }

    public SubStreamState(long j, boolean z) {
        this.LIZ = j;
        this.LIZIZ = z;
    }
}
