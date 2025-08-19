package com.bytedance.android.atm.api.model.trackconfig;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AtpConfigResponse implements Serializable {

    @SerializedName("code")
    public final Integer code;

    @SerializedName("data")
    public final AtpConfig data;

    @SerializedName("message")
    public final String message;

    public final Object[] LIZ() {
        return new Object[]{this.data, this.code, this.message};
    }

    public final AtpConfigResponse copy(AtpConfig atpConfig, Integer num, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new AtpConfigResponse(atpConfig, num, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AtpConfigResponse) {
            return CheckNpe.checkEqual(((AtpConfigResponse) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AtpConfigResponse:%s,%s,%s", LIZ());
    }

    public final Integer getCode() {
        return this.code;
    }

    public final AtpConfig getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public AtpConfigResponse() {
        this(null, null, "");
    }

    public AtpConfigResponse(AtpConfig atpConfig, Integer num, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.data = atpConfig;
        this.code = num;
        this.message = message;
    }
}
