package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kG4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316650kG4 {

    @SerializedName("daily_alert")
    public final C1322240kP5 LIZ;

    @SerializedName("mask_ui_config")
    public final C1316630kG2 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1316650kG4)) {
            return false;
        }
        C1316650kG4 c1316650kG4 = (C1316650kG4) obj;
        return Intrinsics.areEqual(this.LIZ, c1316650kG4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1316650kG4.LIZIZ);
    }

    public final int hashCode() {
        C1322240kP5 c1322240kP5 = this.LIZ;
        int iHashCode = (c1322240kP5 == null ? 0 : c1322240kP5.hashCode()) * 31;
        C1316630kG2 c1316630kG2 = this.LIZIZ;
        return iHashCode + (c1316630kG2 != null ? c1316630kG2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionUiConfig(halfPopupStyleConfig=");
        sb.append(this.LIZ);
        sb.append(", maskStyleConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1322240kP5 LIZ() {
        return this.LIZ;
    }

    public final C1316630kG2 LIZIZ() {
        return this.LIZIZ;
    }

    public C1316650kG4() {
        this(null, null);
    }

    public C1316650kG4(C1322240kP5 c1322240kP5, C1316630kG2 c1316630kG2) {
        this.LIZ = c1322240kP5;
        this.LIZIZ = c1316630kG2;
    }
}
