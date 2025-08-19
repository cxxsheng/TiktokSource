package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968290bCC {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968290bCC)) {
            return false;
        }
        C968290bCC c968290bCC = (C968290bCC) obj;
        return Intrinsics.areEqual(this.LIZ, c968290bCC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968290bCC.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaskData(icon=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C968290bCC() {
        this(null, null);
    }

    public C968290bCC(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
