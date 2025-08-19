package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0333, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0333 {

    @SerializedName("feed_search_bar_enterfrom_list")
    public final List<String> LIZ;

    @SerializedName("feed_search_bar_defaultword")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0333)) {
            return false;
        }
        AnonymousClass0333 anonymousClass0333 = (AnonymousClass0333) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0333.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0333.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedSearchBarSettingData(enterFromList=");
        sb.append(this.LIZ);
        sb.append(", defaultWord=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public AnonymousClass0333() {
        this(null, null);
    }

    public AnonymousClass0333(List<String> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
