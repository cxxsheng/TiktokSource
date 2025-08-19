package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C369401Ov {

    @SerializedName("text")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C369401Ov) && Intrinsics.areEqual(this.LIZ, ((C369401Ov) obj).LIZ);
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
        sb.append("PoiSuppmentTailBtn(text=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C369401Ov() {
        this(null);
    }

    public C369401Ov(String str) {
        this.LIZ = str;
    }
}
