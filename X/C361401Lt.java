package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C361401Lt {

    @SerializedName("ad_item")
    public List<Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C361401Lt) && Intrinsics.areEqual(this.LIZ, ((C361401Lt) obj).LIZ);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongVideoAdData(adItemList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C361401Lt() {
        this(new ArrayList());
    }

    public C361401Lt(List<Object> list) {
        this.LIZ = list;
    }
}
