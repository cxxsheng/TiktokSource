package com.bytedance.android.livesdk.chatroom.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SyncStreamInfoReqBean {

    @SerializedName("info_list")
    public final List<SyncStreamInfo> info_list;

    @SerializedName("live_id")
    public final int live_id;

    @SerializedName("process_at_sei_time_ms")
    public final long process_at_sei_time_ms;

    @SerializedName("room_id")
    public final long roomId;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.roomId), Integer.valueOf(this.live_id), Long.valueOf(this.process_at_sei_time_ms), this.info_list};
    }

    public final SyncStreamInfoReqBean copy(long j, int i, long j2, List<SyncStreamInfo> info_list) {
        Intrinsics.checkNotNullParameter(info_list, "info_list");
        return new SyncStreamInfoReqBean(j, i, j2, info_list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SyncStreamInfoReqBean) {
            return CheckNpe.checkEqual(((SyncStreamInfoReqBean) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SyncStreamInfoReqBean:%s,%s,%s,%s", getObjects());
    }

    public final List<SyncStreamInfo> getInfo_list() {
        return this.info_list;
    }

    public final int getLive_id() {
        return this.live_id;
    }

    public final long getProcess_at_sei_time_ms() {
        return this.process_at_sei_time_ms;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public SyncStreamInfoReqBean(long j, int i, long j2, List<SyncStreamInfo> info_list) {
        Intrinsics.checkNotNullParameter(info_list, "info_list");
        this.roomId = j;
        this.live_id = i;
        this.process_at_sei_time_ms = j2;
        this.info_list = info_list;
    }
}
