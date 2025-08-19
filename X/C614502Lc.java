package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C614502Lc {

    @SerializedName("conditions")
    public final List<C2046907tI> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C614502Lc) && Intrinsics.areEqual(this.LIZ, ((C614502Lc) obj).LIZ);
    }

    public final int hashCode() {
        List<C2046907tI> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniGameLotteryInfo(conditions=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2046907tI> LIZ() {
        return this.LIZ;
    }

    public C614502Lc() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C614502Lc(List<C2046907tI> list) {
        this.LIZ = list;
    }
}
