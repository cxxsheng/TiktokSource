package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2510509ls {

    @SerializedName(Constants.APP_ID)
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2510509ls) && Intrinsics.areEqual(this.LIZ, ((C2510509ls) obj).LIZ);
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
        sb.append("PreModifyCheckRequest(appId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2510509ls() {
        this(null);
    }

    public C2510509ls(String str) {
        this.LIZ = str;
    }
}
