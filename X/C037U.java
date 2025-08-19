package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037U, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037U {

    @SerializedName("hide_new_session_btn")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C037U) && Intrinsics.areEqual(this.LIZ, ((C037U) obj).LIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBar(hideNewSessionBtn=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C037U() {
        this(Boolean.FALSE);
    }

    public C037U(Boolean bool) {
        this.LIZ = bool;
    }
}
