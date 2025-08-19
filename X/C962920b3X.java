package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962920b3X {

    @SerializedName("desc")
    public final List<TagDesc> LIZ;

    @SerializedName("jump_schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962920b3X)) {
            return false;
        }
        C962920b3X c962920b3X = (C962920b3X) obj;
        return Intrinsics.areEqual(this.LIZ, c962920b3X.LIZ) && Intrinsics.areEqual(this.LIZIZ, c962920b3X.LIZIZ);
    }

    public final int hashCode() {
        List<TagDesc> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoMoreBottomBar(desc=");
        sb.append(this.LIZ);
        sb.append(", jumpSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TagDesc> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C962920b3X() {
        this(null, null);
    }

    public C962920b3X(List<TagDesc> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
