package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963460b4P {

    @SerializedName("top_groupon_tab_guide")
    public final C980970bWe LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963460b4P) && Intrinsics.areEqual(this.LIZ, ((C963460b4P) obj).LIZ);
    }

    public final int hashCode() {
        C980970bWe c980970bWe = this.LIZ;
        if (c980970bWe == null) {
            return 0;
        }
        return c980970bWe.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFloatTopGrouponTabGuideNodeInfo(topGrouponTabGuide=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C980970bWe LIZ() {
        return this.LIZ;
    }

    public C963460b4P() {
        this(null);
    }

    public C963460b4P(C980970bWe c980970bWe) {
        this.LIZ = c980970bWe;
    }
}
