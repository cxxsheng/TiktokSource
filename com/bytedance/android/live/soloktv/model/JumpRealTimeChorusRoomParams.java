package com.bytedance.android.live.soloktv.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class JumpRealTimeChorusRoomParams {

    @SerializedName("jump_rooms")
    public final String jumpRooms;

    @SerializedName("jump_scene")
    public final Integer jumpScene;

    public final JumpRealTimeChorusRoomParams copy(Integer num, String str) {
        return new JumpRealTimeChorusRoomParams(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JumpRealTimeChorusRoomParams)) {
            return false;
        }
        JumpRealTimeChorusRoomParams jumpRealTimeChorusRoomParams = (JumpRealTimeChorusRoomParams) obj;
        return Intrinsics.areEqual(this.jumpScene, jumpRealTimeChorusRoomParams.jumpScene) && Intrinsics.areEqual(this.jumpRooms, jumpRealTimeChorusRoomParams.jumpRooms);
    }

    public int hashCode() {
        Integer num = this.jumpScene;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.jumpRooms;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JumpRealTimeChorusRoomParams(jumpScene=");
        sb.append(this.jumpScene);
        sb.append(", jumpRooms=");
        sb.append(this.jumpRooms);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpRooms() {
        return this.jumpRooms;
    }

    public final Integer getJumpScene() {
        return this.jumpScene;
    }

    public JumpRealTimeChorusRoomParams() {
        this(Integer.valueOf(JumpScene.Unknown.getValue()), null);
    }

    public JumpRealTimeChorusRoomParams(Integer num, String str) {
        this.jumpScene = num;
        this.jumpRooms = str;
    }
}
