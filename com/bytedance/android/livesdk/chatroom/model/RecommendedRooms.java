package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RecommendedRooms {

    @SerializedName("rooms")
    public final List<IRoom> rooms;

    @SerializedName("sources")
    public final Map<Long, Long> sources;

    public final RecommendedRooms copy(Map<Long, Long> map, List<? extends IRoom> list) {
        return new RecommendedRooms(map, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendedRooms)) {
            return false;
        }
        RecommendedRooms recommendedRooms = (RecommendedRooms) obj;
        return Intrinsics.areEqual(this.sources, recommendedRooms.sources) && Intrinsics.areEqual(this.rooms, recommendedRooms.rooms);
    }

    public int hashCode() {
        Map<Long, Long> map = this.sources;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<IRoom> list = this.rooms;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendedRooms(sources=");
        sb.append(this.sources);
        sb.append(", rooms=");
        sb.append(this.rooms);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<IRoom> getRooms() {
        return this.rooms;
    }

    public final Map<Long, Long> getSources() {
        return this.sources;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendedRooms(Map<Long, Long> map, List<? extends IRoom> list) {
        this.sources = map;
        this.rooms = list;
    }
}
