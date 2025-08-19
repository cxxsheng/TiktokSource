package X;

import android.view.DisplayCutout;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CFC, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CFC {
    public final DisplayCutout LIZ;

    public final int hashCode() {
        DisplayCutout displayCutout = this.LIZ;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisplayCutoutCompat{");
        sb.append(this.LIZ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public C1CFC(DisplayCutout displayCutout) {
        this.LIZ = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1CFC.class == obj.getClass()) {
            return C0HKO.LIZ(this.LIZ, ((C1CFC) obj).LIZ);
        }
        return false;
    }
}
