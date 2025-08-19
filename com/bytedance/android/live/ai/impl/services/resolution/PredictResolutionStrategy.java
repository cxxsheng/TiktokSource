package com.bytedance.android.live.ai.impl.services.resolution;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PredictResolutionStrategy {

    @SerializedName("is_changed")
    public final int is_changed;

    @SerializedName("predict_resolution")
    public final String predict_resolution;

    @SerializedName("room_id")
    public final String room_id;

    @SerializedName("type")
    public final int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), this.room_id, this.predict_resolution, Integer.valueOf(this.is_changed)};
    }

    public final PredictResolutionStrategy copy(int i, String room_id, String predict_resolution, int i2) {
        Intrinsics.checkNotNullParameter(room_id, "room_id");
        Intrinsics.checkNotNullParameter(predict_resolution, "predict_resolution");
        return new PredictResolutionStrategy(i, room_id, predict_resolution, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PredictResolutionStrategy) {
            return CheckNpe.checkEqual(((PredictResolutionStrategy) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PredictResolutionStrategy:%s,%s,%s,%s", getObjects());
    }

    public final String getPredict_resolution() {
        return this.predict_resolution;
    }

    public final String getRoom_id() {
        return this.room_id;
    }

    public final int getType() {
        return this.type;
    }

    public final int is_changed() {
        return this.is_changed;
    }

    public PredictResolutionStrategy() {
        this(0, "", "", 0);
    }

    public PredictResolutionStrategy(int i, String room_id, String predict_resolution, int i2) {
        Intrinsics.checkNotNullParameter(room_id, "room_id");
        Intrinsics.checkNotNullParameter(predict_resolution, "predict_resolution");
        this.type = i;
        this.room_id = room_id;
        this.predict_resolution = predict_resolution;
        this.is_changed = i2;
    }
}
