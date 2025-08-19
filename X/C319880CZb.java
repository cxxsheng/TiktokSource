package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319880CZb {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C319880CZb) && Intrinsics.areEqual(this.LIZ, ((C319880CZb) obj).LIZ);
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
        sb.append("OeVideoCoverInfo(coverStatusTitle=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C319880CZb() {
        this("");
    }

    public C319880CZb(String str) {
        this.LIZ = str;
    }
}
