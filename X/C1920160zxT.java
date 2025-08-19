package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920160zxT {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C1920150zxS LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1920160zxT) && Intrinsics.areEqual(this.LIZ, ((C1920160zxT) obj).LIZ);
    }

    public final int hashCode() {
        C1920150zxS c1920150zxS = this.LIZ;
        if (c1920150zxS == null) {
            return 0;
        }
        return c1920150zxS.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawData(extra=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1920150zxS LIZ() {
        return this.LIZ;
    }

    public C1920160zxT() {
        this(null);
    }

    public C1920160zxT(C1920150zxS c1920150zxS) {
        this.LIZ = c1920150zxS;
    }
}
