package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462770Hya {

    @SerializedName("widget_ids")
    public final int[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C462770Hya) && Intrinsics.areEqual(this.LIZ, ((C462770Hya) obj).LIZ);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetPayloadInfo(widgetIds=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int[] LIZ() {
        return this.LIZ;
    }

    public C462770Hya(int[] widgetIds) {
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        this.LIZ = widgetIds;
    }
}
