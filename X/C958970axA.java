package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0axA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958970axA {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C958970axA) && Intrinsics.areEqual(this.LIZ, ((C958970axA) obj).LIZ);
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
        sb.append("HomeLeadingWord(content=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C958970axA() {
        this(null);
    }

    public C958970axA(String str) {
        this.LIZ = str;
    }
}
