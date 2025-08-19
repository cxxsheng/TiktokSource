package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.param.CustomItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061630dck {

    @SerializedName("tag")
    public String LIZ;
    public final CustomItem LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1061630dck)) {
            return false;
        }
        C1061630dck c1061630dck = (C1061630dck) obj;
        return Intrinsics.areEqual(this.LIZ, c1061630dck.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1061630dck.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CustomItem customItem = this.LIZIZ;
        return iHashCode + (customItem != null ? customItem.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemData(tag=");
        sb.append(this.LIZ);
        sb.append(", customItem=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1061630dck() {
        this("", null);
    }

    public C1061630dck(String str, CustomItem customItem) {
        this.LIZ = str;
        this.LIZIZ = customItem;
    }
}
