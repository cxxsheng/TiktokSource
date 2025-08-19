package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20972083j {

    @SerializedName("tab_id")
    public final String LIZ;

    @SerializedName("play_pct_event")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20972083j)) {
            return false;
        }
        C20972083j c20972083j = (C20972083j) obj;
        return Intrinsics.areEqual(this.LIZ, c20972083j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20972083j.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideButtonResult(tabId=");
        sb.append(this.LIZ);
        sb.append(", playPctEvent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C20972083j() {
        this(null, null);
    }

    public C20972083j(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
