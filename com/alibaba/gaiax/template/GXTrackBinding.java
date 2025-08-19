package com.alibaba.gaiax.template;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXTrackBinding {
    public final GXIExpression track;

    private Object[] getObjects() {
        return new Object[]{this.track};
    }

    public final GXTrackBinding copy(GXIExpression track) {
        Intrinsics.checkNotNullParameter(track, "track");
        return new GXTrackBinding(track);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GXTrackBinding) {
            return CheckNpe.checkEqual(((GXTrackBinding) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GXTrackBinding:%s", getObjects());
    }

    public final GXIExpression getTrack() {
        return this.track;
    }

    public GXTrackBinding(GXIExpression track) {
        Intrinsics.checkNotNullParameter(track, "track");
        this.track = track;
    }
}
