package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399830FfG {

    @SerializedName("version")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C399830FfG) && Intrinsics.areEqual(this.LIZ, ((C399830FfG) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailStructureConfigStruct(version=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C399830FfG() {
        this(null);
    }

    public C399830FfG(String str) {
        this.LIZ = str;
    }
}
