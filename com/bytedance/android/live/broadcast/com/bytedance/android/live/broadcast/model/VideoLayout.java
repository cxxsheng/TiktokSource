package com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class VideoLayout {
    public final long view_id;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.view_id)};
    }

    public final VideoLayout copy(long j) {
        return new VideoLayout(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoLayout) {
            return CheckNpe.checkEqual(((VideoLayout) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoLayout:%s", getObjects());
    }

    public final long getView_id() {
        return this.view_id;
    }

    public VideoLayout(long j) {
        this.view_id = j;
    }
}
