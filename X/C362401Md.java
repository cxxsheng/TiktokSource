package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C362401Md {

    @SerializedName("white_list")
    public final List<Integer> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C362401Md) && Intrinsics.areEqual(this.LIZ, ((C362401Md) obj).LIZ);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(whiteList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZ;
    }

    public C362401Md() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C362401Md(List<Integer> list) {
        this.LIZ = list;
    }
}
