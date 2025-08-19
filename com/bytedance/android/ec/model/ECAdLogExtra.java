package com.bytedance.android.ec.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECAdLogExtra implements Serializable {

    @SerializedName("ad_extra_data")
    public String adExtraData;

    @SerializedName("creative_id")
    public String creativeId;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("log_extra")
    public String logExtra;

    private Object[] getObjects() {
        return new Object[]{this.creativeId, this.logExtra, this.adExtraData, this.groupId};
    }

    public final ECAdLogExtra copy(String creativeId, String logExtra, String adExtraData, String groupId) {
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        return new ECAdLogExtra(creativeId, logExtra, adExtraData, groupId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECAdLogExtra) {
            return CheckNpe.checkEqual(((ECAdLogExtra) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECAdLogExtra:%s,%s,%s,%s", getObjects());
    }

    public final String getAdExtraData() {
        return this.adExtraData;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public ECAdLogExtra() {
        this("", "", "", "");
    }

    public final void setAdExtraData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.adExtraData = str;
    }

    public final void setCreativeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.creativeId = str;
    }

    public final void setGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupId = str;
    }

    public final void setLogExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logExtra = str;
    }

    public ECAdLogExtra(String creativeId, String logExtra, String adExtraData, String groupId) {
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        this.creativeId = creativeId;
        this.logExtra = logExtra;
        this.adExtraData = adExtraData;
        this.groupId = groupId;
    }
}
