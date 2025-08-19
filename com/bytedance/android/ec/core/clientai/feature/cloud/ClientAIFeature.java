package com.bytedance.android.ec.core.clientai.feature.cloud;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ClientAIFeature implements Serializable {

    @SerializedName("features")
    public final String features;

    @SerializedName("name")
    public final String name;

    @SerializedName("version")
    public final int version;

    private Object[] getObjects() {
        return new Object[]{this.name, Integer.valueOf(this.version), this.features};
    }

    public final ClientAIFeature copy(String name, int i, String features) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(features, "features");
        return new ClientAIFeature(name, i, features);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClientAIFeature) {
            return CheckNpe.checkEqual(((ClientAIFeature) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ClientAIFeature:%s,%s,%s", getObjects());
    }

    public final String getFeatures() {
        return this.features;
    }

    public final String getName() {
        return this.name;
    }

    public final int getVersion() {
        return this.version;
    }

    public ClientAIFeature(String name, int i, String features) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(features, "features");
        this.name = name;
        this.version = i;
        this.features = features;
    }
}
