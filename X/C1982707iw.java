package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07iw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1982707iw {

    @SerializedName("start_group_text")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1982707iw) && Intrinsics.areEqual(this.LIZ, ((C1982707iw) obj).LIZ);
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
        sb.append("ImMessageCreateGroupString(startGroupText=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1982707iw() {
        this("");
    }

    public C1982707iw(String str) {
        this.LIZ = str;
    }
}
