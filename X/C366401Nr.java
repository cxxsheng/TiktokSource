package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C366401Nr {

    @SerializedName("enable_bigcard")
    public final boolean LIZ;

    @SerializedName("friend_awetype_list")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C366401Nr)) {
            return false;
        }
        C366401Nr c366401Nr = (C366401Nr) obj;
        return this.LIZ == c366401Nr.LIZ && Intrinsics.areEqual(this.LIZIZ, c366401Nr.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<Integer> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AchieveFriendBigCardConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", friendAwetypeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public C366401Nr() {
        this(true, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{229, 232, 231, 235}));
    }

    public C366401Nr(boolean z, List<Integer> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
