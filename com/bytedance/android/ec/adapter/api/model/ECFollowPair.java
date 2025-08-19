package com.bytedance.android.ec.adapter.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ECFollowPair {
    public final int followStatus;
    public final String roomId;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.followStatus), this.roomId};
    }

    public final ECFollowPair copy(int i, String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return new ECFollowPair(i, roomId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECFollowPair) {
            return CheckNpe.checkEqual(((ECFollowPair) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECFollowPair:%s,%s", getObjects());
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public ECFollowPair(int i, String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.followStatus = i;
        this.roomId = roomId;
    }
}
