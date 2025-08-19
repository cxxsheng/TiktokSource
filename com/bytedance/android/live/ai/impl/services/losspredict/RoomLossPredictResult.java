package com.bytedance.android.live.ai.impl.services.losspredict;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RoomLossPredictResult {
    public final int code;

    @SerializedName("is_exit")
    public final Boolean isExit;
    public final String message;

    @SerializedName("room_id")
    public final Long roomId;
    public final LossStrategy strategy;

    public final RoomLossPredictResult copy(int i, String message, LossStrategy lossStrategy, Boolean bool, Long l) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new RoomLossPredictResult(i, message, lossStrategy, bool, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomLossPredictResult)) {
            return false;
        }
        RoomLossPredictResult roomLossPredictResult = (RoomLossPredictResult) obj;
        return this.code == roomLossPredictResult.code && Intrinsics.areEqual(this.message, roomLossPredictResult.message) && Intrinsics.areEqual(this.strategy, roomLossPredictResult.strategy) && Intrinsics.areEqual(this.isExit, roomLossPredictResult.isExit) && Intrinsics.areEqual(this.roomId, roomLossPredictResult.roomId);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        LossStrategy lossStrategy = this.strategy;
        int iHashCode2 = (iHashCode + (lossStrategy == null ? 0 : lossStrategy.hashCode())) * 31;
        Boolean bool = this.isExit;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.roomId;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomLossPredictResult(code=");
        sb.append(this.code);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", strategy=");
        sb.append(this.strategy);
        sb.append(", isExit=");
        sb.append(this.isExit);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final LossStrategy getStrategy() {
        return this.strategy;
    }

    public final Boolean isExit() {
        return this.isExit;
    }

    public RoomLossPredictResult() {
        this(0, "", null, null, null);
    }

    public RoomLossPredictResult(int i, String message, LossStrategy lossStrategy, Boolean bool, Long l) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = lossStrategy;
        this.isExit = bool;
        this.roomId = l;
    }
}
