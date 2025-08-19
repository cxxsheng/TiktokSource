package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C369301Ou {

    @SerializedName("text")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C369301Ou) && Intrinsics.areEqual(this.LIZ, ((C369301Ou) obj).LIZ);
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
        sb.append("Label(text=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C369301Ou() {
        this(null);
    }

    public C369301Ou(String str) {
        this.LIZ = str;
    }
}
