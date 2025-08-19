package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C369201Ot {

    @SerializedName("text")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C369201Ot) && Intrinsics.areEqual(this.LIZ, ((C369201Ot) obj).LIZ);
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
        sb.append("WindowHintTextDTO(text=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C369201Ot() {
        this(null);
    }

    public C369201Ot(String str) {
        this.LIZ = str;
    }
}
