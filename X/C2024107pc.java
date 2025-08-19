package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2024107pc {

    @SerializedName("recent_emoji_list")
    public List<C791050Uto> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2024107pc) && Intrinsics.areEqual(this.LIZ, ((C2024107pc) obj).LIZ);
    }

    public final int hashCode() {
        List<C791050Uto> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentEmojiData(recentEmojiList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C791050Uto> LIZ() {
        return this.LIZ;
    }

    public C2024107pc() {
        this(null);
    }

    public C2024107pc(List<C791050Uto> list) {
        this.LIZ = list;
    }
}
