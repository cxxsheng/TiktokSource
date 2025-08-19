package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C432301fS {

    @SerializedName("need_remove_at_msg_list")
    public final List<Integer> LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C432301fS)) {
            return false;
        }
        C432301fS c432301fS = (C432301fS) obj;
        return Intrinsics.areEqual(this.LIZ, c432301fS.LIZ) && this.LIZIZ == c432301fS.LIZIZ;
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMergeReferenceSupportBlackData(msgTypes=");
        sb.append(this.LIZ);
        sb.append(", enable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZ;
    }

    public C432301fS() {
        this(CollectionsKt__CollectionsJVMKt.listOf(7), true);
    }

    public C432301fS(List<Integer> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
