package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ShowEventTrack implements Serializable {

    @SerializedName("show_service_code")
    public final String showServiceCode;

    public final ShowEventTrack copy(String str) {
        return new ShowEventTrack(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShowEventTrack) && Intrinsics.areEqual(this.showServiceCode, ((ShowEventTrack) obj).showServiceCode);
    }

    public int hashCode() {
        String str = this.showServiceCode;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowEventTrack(showServiceCode=");
        sb.append(this.showServiceCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getShowServiceCode() {
        return this.showServiceCode;
    }

    public ShowEventTrack() {
        this(null);
    }

    public ShowEventTrack(String str) {
        this.showServiceCode = str;
    }
}
