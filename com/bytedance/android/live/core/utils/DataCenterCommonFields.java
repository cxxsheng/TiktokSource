package com.bytedance.android.live.core.utils;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DataCenterCommonFields {
    public final IRoom LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataCenterCommonFields)) {
            return false;
        }
        DataCenterCommonFields dataCenterCommonFields = (DataCenterCommonFields) obj;
        return Intrinsics.areEqual(this.LIZ, dataCenterCommonFields.LIZ) && this.LIZIZ == dataCenterCommonFields.LIZIZ && this.LIZJ == dataCenterCommonFields.LIZJ;
    }

    public final int hashCode() {
        IRoom iRoom = this.LIZ;
        return ((((iRoom == null ? 0 : iRoom.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataCenterCommonFields(room=");
        sb.append(this.LIZ);
        sb.append(", isPortrait=");
        sb.append(this.LIZIZ);
        sb.append(", isAnchor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IRoom getRoom() {
        return this.LIZ;
    }

    public final boolean isAnchor() {
        return this.LIZJ;
    }

    public final boolean isPortrait() {
        return this.LIZIZ;
    }

    public DataCenterCommonFields(IRoom iRoom, boolean z, boolean z2) {
        this.LIZ = iRoom;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
