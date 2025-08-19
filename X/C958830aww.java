package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958830aww {

    @SerializedName("friend_visible_icon")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C958830aww) && Intrinsics.areEqual(this.LIZ, ((C958830aww) obj).LIZ);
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
        sb.append("UrlConfig(friendVisibleIcon=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C958830aww() {
        this("https://p3.douyinpic.com/aweme-client-static-resource/permission_friend_visible_icon.png~tplv-obj.image");
    }

    public C958830aww(String str) {
        this.LIZ = str;
    }
}
