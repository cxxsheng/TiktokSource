package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C370601Ph {

    @SerializedName("tag_icon")
    public final C370501Pg LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C370601Ph) && Intrinsics.areEqual(this.LIZ, ((C370601Ph) obj).LIZ);
    }

    public final int hashCode() {
        C370501Pg c370501Pg = this.LIZ;
        if (c370501Pg == null) {
            return 0;
        }
        return c370501Pg.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SugExtraInfoDTO(sugTagIconInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C370501Pg LIZ() {
        return this.LIZ;
    }

    public C370601Ph() {
        this(null);
    }

    public C370601Ph(C370501Pg c370501Pg) {
        this.LIZ = c370501Pg;
    }
}
