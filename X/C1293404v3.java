package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04v3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1293404v3 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1293404v3)) {
            return false;
        }
        C1293404v3 c1293404v3 = (C1293404v3) obj;
        return Intrinsics.areEqual(this.LIZ, c1293404v3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1293404v3.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Item(title=");
        sb.append(this.LIZ);
        sb.append(", description=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1293404v3() {
        this(null, null);
    }

    public C1293404v3(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
