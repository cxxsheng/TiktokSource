package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2562709uI {

    @SerializedName("title_text")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2562709uI) && Intrinsics.areEqual(this.LIZ, ((C2562709uI) obj).LIZ);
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
        sb.append("WindowHotLiveTitleDTO(titleText=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C2562709uI() {
        this(null);
    }

    public C2562709uI(String str) {
        this.LIZ = str;
    }
}
