package com.bytedance.android.gamecp.host_api.cloudgame;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class VideoRecord {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public String LJ;
    public long LJFF;
    public int LJI;
    public String LJII;

    public final String getRecordId() {
        return this.LIZ;
    }

    public final long getSize() {
        return this.LJFF;
    }

    public final long getStartRecordTime() {
        return this.LIZIZ;
    }

    public final String getTos() {
        return this.LJ;
    }

    public VideoRecord(String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        this.LIZ = recordId;
        this.LIZIZ = -1L;
        this.LIZJ = -1L;
        this.LJFF = -1L;
    }
}
