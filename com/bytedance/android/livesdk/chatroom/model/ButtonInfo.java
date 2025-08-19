package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ButtonInfo {

    @SerializedName("toast")
    public final String LIZ;

    @SerializedName("disable")
    public final Boolean LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("click_to_next")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonInfo)) {
            return false;
        }
        ButtonInfo buttonInfo = (ButtonInfo) obj;
        return Intrinsics.areEqual(this.LIZ, buttonInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, buttonInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, buttonInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, buttonInfo.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonInfo(toast=");
        sb.append(this.LIZ);
        sb.append(", disable=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", clickToNext=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getClickToNext() {
        return this.LIZLLL;
    }

    public final Boolean getDisable() {
        return this.LIZIZ;
    }

    public final String getSchema() {
        return this.LIZJ;
    }

    public final String getToast() {
        return this.LIZ;
    }

    public ButtonInfo() {
        this("", Boolean.FALSE, "", Boolean.FALSE);
    }

    public ButtonInfo(String str, Boolean bool, String str2, Boolean bool2) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = str2;
        this.LIZLLL = bool2;
    }
}
