package com.bytedance.android.atm.api.model.trackconfig;

import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AtpConfig implements Serializable {

    @SerializedName("atmConfigJson")
    public final String atmConfigJson;

    @SerializedName(MetaBox.TYPE)
    public final Meta meta;

    public final Object[] LIZ() {
        return new Object[]{this.meta, this.atmConfigJson};
    }

    public final AtpConfig copy(Meta meta, String atmConfigJson) {
        Intrinsics.checkNotNullParameter(atmConfigJson, "atmConfigJson");
        return new AtpConfig(meta, atmConfigJson);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AtpConfig) {
            return CheckNpe.checkEqual(((AtpConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AtpConfig:%s,%s", LIZ());
    }

    public final String getAtmConfigJson() {
        return this.atmConfigJson;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public AtpConfig() {
        this(null, "");
    }

    public AtpConfig(Meta meta, String atmConfigJson) {
        Intrinsics.checkNotNullParameter(atmConfigJson, "atmConfigJson");
        this.meta = meta;
        this.atmConfigJson = atmConfigJson;
    }
}
