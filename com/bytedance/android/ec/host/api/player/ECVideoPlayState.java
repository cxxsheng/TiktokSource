package com.bytedance.android.ec.host.api.player;

/* loaded from: classes53.dex */
public final class ECVideoPlayState {
    public final boolean LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final long getProgressMs() {
        return this.LIZIZ;
    }

    public final String getVideoId() {
        return this.LIZJ;
    }

    public final boolean isPlaying() {
        return this.LIZ;
    }

    public ECVideoPlayState(boolean z, long j, String str) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = str;
    }
}
