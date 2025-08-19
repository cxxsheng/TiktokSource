package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.UserItem;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NC {

    @SerializedName("uid")
    public final String LIZ;

    @SerializedName("item_list")
    public final List<UserItem> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01NC)) {
            return false;
        }
        C01NC c01nc = (C01NC) obj;
        return Intrinsics.areEqual(this.LIZ, c01nc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01nc.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<UserItem> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserItemStruct(uid=");
        sb.append(this.LIZ);
        sb.append(", userItemList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<UserItem> LIZ() {
        return this.LIZIZ;
    }

    public C01NC() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public C01NC(String str, List<UserItem> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
