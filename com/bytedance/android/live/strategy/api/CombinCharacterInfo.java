package com.bytedance.android.live.strategy.api;

import X.C923810a2S;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CombinCharacterInfo implements Serializable {
    public static final C923810a2S Companion = new Object() { // from class: X.0a2S
    };
    public static final long serialVersionUID = 1;

    @SerializedName(MiPushMessage.KEY_ALIAS)
    public final String alias;

    @SerializedName("ch_name")
    public final String chName;

    @SerializedName("ch_type")
    public final String chType;

    @SerializedName("ch_value")
    public final Object chValue;

    @SerializedName("check_interval")
    public final long checkInterval;

    @SerializedName("op")
    public final String op;

    public final CombinCharacterInfo copy(String str, String str2, Object obj, String str3, long j, String str4) {
        return new CombinCharacterInfo(str, str2, obj, str3, j, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombinCharacterInfo)) {
            return false;
        }
        CombinCharacterInfo combinCharacterInfo = (CombinCharacterInfo) obj;
        return Intrinsics.areEqual(this.chName, combinCharacterInfo.chName) && Intrinsics.areEqual(this.chType, combinCharacterInfo.chType) && Intrinsics.areEqual(this.chValue, combinCharacterInfo.chValue) && Intrinsics.areEqual(this.op, combinCharacterInfo.op) && this.checkInterval == combinCharacterInfo.checkInterval && Intrinsics.areEqual(this.alias, combinCharacterInfo.alias);
    }

    public int hashCode() {
        String str = this.chName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.chType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.chValue;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str3 = this.op;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        long j = this.checkInterval;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.alias;
        return i + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombinCharacterInfo(chName=");
        sb.append(this.chName);
        sb.append(", chType=");
        sb.append(this.chType);
        sb.append(", chValue=");
        sb.append(this.chValue);
        sb.append(", op=");
        sb.append(this.op);
        sb.append(", checkInterval=");
        sb.append(this.checkInterval);
        sb.append(", alias=");
        sb.append(this.alias);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAlias() {
        return this.alias;
    }

    public final String getChName() {
        return this.chName;
    }

    public final String getChType() {
        return this.chType;
    }

    public final Object getChValue() {
        return this.chValue;
    }

    public final long getCheckInterval() {
        return this.checkInterval;
    }

    public final String getOp() {
        return this.op;
    }

    public CombinCharacterInfo() {
        this("", "", null, "", 0L, "");
    }

    public CombinCharacterInfo(String str, String str2, Object obj, String str3, long j, String str4) {
        this.chName = str;
        this.chType = str2;
        this.chValue = obj;
        this.op = str3;
        this.checkInterval = j;
        this.alias = str4;
    }
}
