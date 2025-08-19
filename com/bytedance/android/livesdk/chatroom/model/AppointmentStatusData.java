package com.bytedance.android.livesdk.chatroom.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AppointmentStatusData {

    @SerializedName("has_subscribe")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppointmentStatusData) {
            return CheckNpe.checkEqual(((AppointmentStatusData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppointmentStatusData:%s", LIZ());
    }

    public AppointmentStatusData() {
        this(false);
    }

    public AppointmentStatusData(boolean z) {
        this.LIZ = z;
    }
}
