package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C360301Li {

    @SerializedName("support_scene")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C360301Li) && Intrinsics.areEqual(this.LIZ, ((C360301Li) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneConfig(list=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C360301Li() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_square", "homepage_search_home"}));
    }

    public C360301Li(List<String> list) {
        this.LIZ = list;
    }
}
