package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269070AZq {

    @SerializedName("icon_url")
    public final String LIZ;

    @SerializedName("icon_height")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C269070AZq)) {
            return false;
        }
        C269070AZq c269070AZq = (C269070AZq) obj;
        return Intrinsics.areEqual(this.LIZ, c269070AZq.LIZ) && this.LIZIZ == c269070AZq.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetIcon(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", widgetIconHeight=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C269070AZq() {
        this(null, 56);
    }

    public C269070AZq(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
