package com.bytedance.android.ec.common.impl.sku.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ExtraAttribute implements Serializable {

    @SerializedName("match_spec_id")
    public final String matchSpecId;

    @SerializedName("user_device_name")
    public final String userDeviceName;

    public final ExtraAttribute copy(String str, String str2) {
        return new ExtraAttribute(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtraAttribute)) {
            return false;
        }
        ExtraAttribute extraAttribute = (ExtraAttribute) obj;
        return Intrinsics.areEqual(this.userDeviceName, extraAttribute.userDeviceName) && Intrinsics.areEqual(this.matchSpecId, extraAttribute.matchSpecId);
    }

    public int hashCode() {
        String str = this.userDeviceName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.matchSpecId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraAttribute(userDeviceName=");
        sb.append(this.userDeviceName);
        sb.append(", matchSpecId=");
        sb.append(this.matchSpecId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMatchSpecId() {
        return this.matchSpecId;
    }

    public final String getUserDeviceName() {
        return this.userDeviceName;
    }

    public ExtraAttribute() {
        this(null, null);
    }

    public ExtraAttribute(String str, String str2) {
        this.userDeviceName = str;
        this.matchSpecId = str2;
    }
}
