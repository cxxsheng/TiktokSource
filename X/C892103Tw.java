package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C892103Tw {

    @SerializedName("avatar")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C892103Tw) && Intrinsics.areEqual(this.LIZ, ((C892103Tw) obj).LIZ);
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
        sb.append("PopupExtra(avatar=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C892103Tw() {
        this(null);
    }

    public C892103Tw(String str) {
        this.LIZ = str;
    }
}
