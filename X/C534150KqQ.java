package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534150KqQ {

    @SerializedName("forbid_shoot_way")
    public final List<String> LIZ;

    @SerializedName("forbid_activity_video_type")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534150KqQ)) {
            return false;
        }
        C534150KqQ c534150KqQ = (C534150KqQ) obj;
        return Intrinsics.areEqual(this.LIZ, c534150KqQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534150KqQ.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Integer> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPageGenericTemplateSettings(forbidShootWays=");
        sb.append(this.LIZ);
        sb.append(", forbidActivityVideoTypes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C534150KqQ() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"comment_page", "shopping_comment", "add_comment_video_page"}), CollectionsKt__CollectionsKt.emptyList());
    }

    public C534150KqQ(List<String> list, List<Integer> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
