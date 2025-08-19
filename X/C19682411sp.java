package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19682411sp {

    @SerializedName("official_account")
    public final List<C19681011sb> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19682411sp) && Intrinsics.areEqual(this.LIZ, ((C19682411sp) obj).LIZ);
    }

    public final int hashCode() {
        List<C19681011sb> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameOfficialAccountList(officialAccountList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C19681011sb> LIZ() {
        return this.LIZ;
    }

    public C19682411sp() {
        this(null);
    }

    public C19682411sp(List<C19681011sb> list) {
        this.LIZ = list;
    }
}
