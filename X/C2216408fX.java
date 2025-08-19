package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08fX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2216408fX {

    @SerializedName("toolbar_right_icon")
    public final C2216608fZ LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2216408fX) && Intrinsics.areEqual(this.LIZ, ((C2216408fX) obj).LIZ);
    }

    public final int hashCode() {
        C2216608fZ c2216608fZ = this.LIZ;
        if (c2216608fZ == null) {
            return 0;
        }
        return c2216608fZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRateInfo(toolbarRightIcon=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2216608fZ LIZ() {
        return this.LIZ;
    }

    public C2216408fX() {
        this(null);
    }

    public C2216408fX(C2216608fZ c2216608fZ) {
        this.LIZ = c2216608fZ;
    }
}
