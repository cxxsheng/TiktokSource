package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CpsParams implements Serializable {

    @SerializedName("cps_track")
    public final String cpsTrack;

    public final CpsParams copy(String str) {
        return new CpsParams(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CpsParams) && Intrinsics.areEqual(this.cpsTrack, ((CpsParams) obj).cpsTrack);
    }

    public int hashCode() {
        String str = this.cpsTrack;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpsParams(cpsTrack=");
        sb.append(this.cpsTrack);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCpsTrack() {
        return this.cpsTrack;
    }

    public CpsParams() {
        this(null);
    }

    public CpsParams(String str) {
        this.cpsTrack = str;
    }
}
