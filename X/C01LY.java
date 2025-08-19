package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LY {

    @SerializedName("gecko_low_space_down_white_list")
    public final List<C364101Mu> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LY) && Intrinsics.areEqual(this.LIZ, ((C01LY) obj).LIZ);
    }

    public final int hashCode() {
        List<C364101Mu> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArrayWhiteList(whiteList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C364101Mu> LIZ() {
        return this.LIZ;
    }

    public C01LY() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C01LY(List<C364101Mu> list) {
        this.LIZ = list;
    }
}
