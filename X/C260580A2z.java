package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260580A2z {

    @SerializedName("action_name")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C260580A2z) && Intrinsics.areEqual(this.LIZ, ((C260580A2z) obj).LIZ);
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
        sb.append("PitayaNotifyLandingConfigChangedMessage(actionName=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C260580A2z() {
        this(null);
    }

    public C260580A2z(String str) {
        this.LIZ = str;
    }
}
