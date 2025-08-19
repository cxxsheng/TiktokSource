package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412750G0g {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C412750G0g) && Intrinsics.areEqual(this.LIZ, ((C412750G0g) obj).LIZ);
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
        sb.append("Text(content=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C412750G0g() {
        this(null);
    }

    public C412750G0g(String str) {
        this.LIZ = str;
    }
}
