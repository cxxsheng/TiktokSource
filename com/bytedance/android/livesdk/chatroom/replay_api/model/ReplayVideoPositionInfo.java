package com.bytedance.android.livesdk.chatroom.replay_api.model;

import X.C072K;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class ReplayVideoPositionInfo {
    public static final C072K Companion = new C072K();
    public final boolean highlightFirst;
    public final boolean standardHighlight;
    public final long startHighlight;
    public final long startPosition;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.startPosition), Long.valueOf(this.startHighlight), Boolean.valueOf(this.standardHighlight), Boolean.valueOf(this.highlightFirst)};
    }

    public final ReplayVideoPositionInfo copy(long j, long j2, boolean z, boolean z2) {
        return new ReplayVideoPositionInfo(j, j2, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ReplayVideoPositionInfo) {
            return CheckNpe.checkEqual(((ReplayVideoPositionInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ReplayVideoPositionInfo:%s,%s,%s,%s", getObjects());
    }

    public final boolean getHighlightFirst() {
        return this.highlightFirst;
    }

    public final boolean getStandardHighlight() {
        return this.standardHighlight;
    }

    public final long getStartHighlight() {
        return this.startHighlight;
    }

    public final long getStartPosition() {
        return this.startPosition;
    }

    public ReplayVideoPositionInfo(long j, long j2, boolean z, boolean z2) {
        this.startPosition = j;
        this.startHighlight = j2;
        this.standardHighlight = z;
        this.highlightFirst = z2;
    }
}
