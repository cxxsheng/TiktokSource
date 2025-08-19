package com.bytedance.android.live.strategy.api;

import X.C923780a2P;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CombbineFactorInfo implements Serializable {
    public static final C923780a2P Companion = new Object() { // from class: X.0a2P
    };
    public static final long serialVersionUID = 1;

    @SerializedName("fa_name")
    public final String faName;

    @SerializedName("fa_type")
    public final String faType;

    @SerializedName("fa_value")
    public final Object faValue;

    public final CombbineFactorInfo copy(String str, String str2, Object obj) {
        return new CombbineFactorInfo(str, str2, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombbineFactorInfo)) {
            return false;
        }
        CombbineFactorInfo combbineFactorInfo = (CombbineFactorInfo) obj;
        return Intrinsics.areEqual(this.faName, combbineFactorInfo.faName) && Intrinsics.areEqual(this.faType, combbineFactorInfo.faType) && Intrinsics.areEqual(this.faValue, combbineFactorInfo.faValue);
    }

    public int hashCode() {
        String str = this.faName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.faType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.faValue;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombbineFactorInfo(faName=");
        sb.append(this.faName);
        sb.append(", faType=");
        sb.append(this.faType);
        sb.append(", faValue=");
        sb.append(this.faValue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFaName() {
        return this.faName;
    }

    public final String getFaType() {
        return this.faType;
    }

    public final Object getFaValue() {
        return this.faValue;
    }

    public CombbineFactorInfo() {
        this("", "", null);
    }

    public CombbineFactorInfo(String str, String str2, Object obj) {
        this.faName = str;
        this.faType = str2;
        this.faValue = obj;
    }
}
