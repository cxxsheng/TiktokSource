package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087T, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087T {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("main_btn")
    public C2064607w9 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C087T)) {
            return false;
        }
        C087T c087t = (C087T) obj;
        return Intrinsics.areEqual(this.LIZ, c087t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c087t.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C2064607w9 c2064607w9 = this.LIZIZ;
        return iHashCode + (c2064607w9 != null ? c2064607w9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Popup(title=");
        sb.append(this.LIZ);
        sb.append(", button=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2064607w9 LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C087T() {
        this(null, null);
    }

    public C087T(String str, C2064607w9 c2064607w9) {
        this.LIZ = str;
        this.LIZIZ = c2064607w9;
    }
}
