package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C780402uV {

    @SerializedName("fans_group")
    public final List<C19691911uM> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C780402uV) && Intrinsics.areEqual(this.LIZ, ((C780402uV) obj).LIZ);
    }

    public final int hashCode() {
        List<C19691911uM> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameFansGroupList(fansGroupList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C19691911uM> LIZ() {
        return this.LIZ;
    }

    public C780402uV() {
        this(null);
    }

    public C780402uV(List<C19691911uM> list) {
        this.LIZ = list;
    }
}
