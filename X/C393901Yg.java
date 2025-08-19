package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Yg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C393901Yg {

    @SerializedName("enter_from_merge")
    public String LIZ;

    @SerializedName("tab_id")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C393901Yg)) {
            return false;
        }
        C393901Yg c393901Yg = (C393901Yg) obj;
        return Intrinsics.areEqual(this.LIZ, c393901Yg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c393901Yg.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandingSceneConfig(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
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

    public C393901Yg() {
        this(null, null);
    }

    public C393901Yg(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
