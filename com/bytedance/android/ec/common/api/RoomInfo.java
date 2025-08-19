package com.bytedance.android.ec.common.api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class RoomInfo {
    public final String LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomInfo)) {
            return false;
        }
        RoomInfo roomInfo = (RoomInfo) obj;
        return Intrinsics.areEqual(this.LIZ, roomInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, roomInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, roomInfo.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomInfo(roomId=");
        sb.append(this.LIZ);
        sb.append(", anchorId=");
        sb.append(this.LIZIZ);
        sb.append(", isEcLive=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAnchorId() {
        return this.LIZIZ;
    }

    public final String getRoomId() {
        return this.LIZ;
    }

    public final Boolean isEcLive() {
        return this.LIZJ;
    }

    public RoomInfo(String str, String str2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
    }
}
