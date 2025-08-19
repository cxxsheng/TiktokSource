package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RuG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714890RuG {
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"cut", "music", "text", "sticker", "effect", "filter"});

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("adv_edit_bottom_bar_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C714890RuG)) {
            return false;
        }
        C714890RuG c714890RuG = (C714890RuG) obj;
        return this.LIZ == c714890RuG.LIZ && Intrinsics.areEqual(this.LIZIZ, c714890RuG.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ADVEditorBottomBarConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", bottomBarList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public C714890RuG() {
        this(true, LIZJ);
    }

    public C714890RuG(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
