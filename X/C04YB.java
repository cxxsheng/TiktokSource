package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04YB, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04YB {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04YB)) {
            return false;
        }
        C04YB c04yb = (C04YB) obj;
        return this.LIZ == c04yb.LIZ && Intrinsics.areEqual(this.LIZIZ, c04yb.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WelcomeInfo(type=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C04YB() {
        this(0, null);
    }

    public C04YB(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
