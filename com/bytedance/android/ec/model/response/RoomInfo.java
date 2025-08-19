package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class RoomInfo {

    @SerializedName("ecom_linkmic_room_ids")
    public final List<Long> LIZ;

    public final RoomInfo copy(List<Long> list) {
        return new RoomInfo(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RoomInfo) && Intrinsics.areEqual(this.LIZ, ((RoomInfo) obj).LIZ);
    }

    public final int hashCode() {
        List<Long> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomInfo(ecomLinkmicRoomIds=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Long> getEcomLinkmicRoomIds() {
        return this.LIZ;
    }

    public RoomInfo() {
        this(null);
    }

    public RoomInfo(List<Long> list) {
        this.LIZ = list;
    }
}
