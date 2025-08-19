package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2000907ls {

    @SerializedName("gold_num")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2000907ls) && Intrinsics.areEqual(this.LIZ, ((C2000907ls) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendDiggPanelExtra(goldNum=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C2000907ls() {
        this(null);
    }

    public C2000907ls(String str) {
        this.LIZ = str;
    }
}
