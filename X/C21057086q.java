package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21057086q {

    @SerializedName("chat_style")
    public final Integer LIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21057086q)) {
            return false;
        }
        C21057086q c21057086q = (C21057086q) obj;
        return Intrinsics.areEqual(this.LIZ, c21057086q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21057086q.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Character(chatStyle=");
        sb.append(this.LIZ);
        sb.append(", description=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C21057086q() {
        this(null, null);
    }

    public C21057086q(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
