package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463180HzF {

    @SerializedName("widget_name")
    public final String LIZ;

    @SerializedName("widget_source")
    public final String LIZIZ;

    @SerializedName("add_time")
    public final long LIZJ;

    @SerializedName("last_update_time")
    public long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C463180HzF)) {
            return false;
        }
        C463180HzF c463180HzF = (C463180HzF) obj;
        return Intrinsics.areEqual(this.LIZ, c463180HzF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c463180HzF.LIZIZ) && this.LIZJ == c463180HzF.LIZJ && this.LIZLLL == c463180HzF.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetStoreInfo(widgetName=");
        sb.append(this.LIZ);
        sb.append(", widgetSource=");
        sb.append((Object) this.LIZIZ);
        sb.append(", addTime=");
        sb.append(this.LIZJ);
        sb.append(", lastUpdateTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final void LIZJ(long j) {
        this.LIZLLL = j;
    }

    public C463180HzF(String widgetName, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        this.LIZ = widgetName;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
