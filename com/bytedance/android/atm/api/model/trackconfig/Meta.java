package com.bytedance.android.atm.api.model.trackconfig;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class Meta implements Serializable {

    @SerializedName("version")
    public final String version;

    public final Meta copy(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return new Meta(version);
    }

    public final String getVersion() {
        return this.version;
    }

    public Meta() {
        this("");
    }

    public int hashCode() {
        return Objects.hash(this.version);
    }

    public String toString() {
        return CheckNpe.toStringFormat("Meta:%s", this.version);
    }

    public Meta(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.version = version;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Meta)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((Meta) obj).version}, new Object[]{this.version});
    }
}
