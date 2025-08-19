package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A9G, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A9G {

    @SerializedName("nick_name")
    public final String LIZ;

    @SerializedName("avatar_list")
    public final List<UrlStruct> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A9G)) {
            return false;
        }
        C0A9G c0a9g = (C0A9G) obj;
        return Intrinsics.areEqual(this.LIZ, c0a9g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0a9g.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<UrlStruct> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowedUserStruct(nickName=");
        sb.append(this.LIZ);
        sb.append(", avatarList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0A9G() {
        this("", null);
    }

    public C0A9G(String str, List<UrlStruct> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
