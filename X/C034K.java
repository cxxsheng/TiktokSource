package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.034K, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C034K {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("first_tab_type")
    public final int LIZIZ;

    @SerializedName("emoji_panel_sort")
    public final List<Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C034K)) {
            return false;
        }
        C034K c034k = (C034K) obj;
        return this.LIZ == c034k.LIZ && this.LIZIZ == c034k.LIZIZ && Intrinsics.areEqual(this.LIZJ, c034k.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        List<Integer> list = this.LIZJ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmojiSortConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", firstTab=");
        sb.append(this.LIZIZ);
        sb.append(", emojiPanelSort=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C034K() {
        this(false, 1, null);
    }

    public C034K(boolean z, int i, List<Integer> list) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
