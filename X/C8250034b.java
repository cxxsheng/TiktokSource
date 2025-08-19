package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.034b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8250034b {

    @SerializedName("feed_card_template_disable")
    public boolean LIZ;

    @SerializedName("feed_card_template_business_black_list")
    public List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8250034b)) {
            return false;
        }
        C8250034b c8250034b = (C8250034b) obj;
        return this.LIZ == c8250034b.LIZ && Intrinsics.areEqual(this.LIZIZ, c8250034b.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(disable=");
        sb.append(this.LIZ);
        sb.append(", businessBlackList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C8250034b() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C8250034b(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
