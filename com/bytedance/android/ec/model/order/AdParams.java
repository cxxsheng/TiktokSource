package com.bytedance.android.ec.model.order;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AdParams {
    public final String adExtraData;
    public final String cid;
    public final String clickArea;
    public final String logExtra;

    public final AdParams copy(String cid, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        return new AdParams(cid, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdParams)) {
            return false;
        }
        AdParams adParams = (AdParams) obj;
        return Intrinsics.areEqual(this.cid, adParams.cid) && Intrinsics.areEqual(this.logExtra, adParams.logExtra) && Intrinsics.areEqual(this.adExtraData, adParams.adExtraData) && Intrinsics.areEqual(this.clickArea, adParams.clickArea);
    }

    public int hashCode() {
        int iHashCode = this.cid.hashCode() * 31;
        String str = this.logExtra;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.adExtraData;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clickArea;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdParams(cid=");
        sb.append(this.cid);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(", adExtraData=");
        sb.append(this.adExtraData);
        sb.append(", clickArea=");
        sb.append(this.clickArea);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAdExtraData() {
        return this.adExtraData;
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getClickArea() {
        return this.clickArea;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public AdParams() {
        this("", null, null, null);
    }

    public AdParams(String cid, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.cid = cid;
        this.logExtra = str;
        this.adExtraData = str2;
        this.clickArea = str3;
    }
}
