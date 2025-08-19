package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778950UaI {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("value")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778950UaI)) {
            return false;
        }
        C778950UaI c778950UaI = (C778950UaI) obj;
        return Intrinsics.areEqual(this.LIZ, c778950UaI.LIZ) && this.LIZIZ == c778950UaI.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyOneKeyGuardItem(title=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C778950UaI() {
        this(null, 0);
    }

    public C778950UaI(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
