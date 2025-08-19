package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ej7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104020ej7 {

    @SerializedName("scene_name")
    public final String LIZ;

    @SerializedName("enter_from")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104020ej7)) {
            return false;
        }
        C1104020ej7 c1104020ej7 = (C1104020ej7) obj;
        return Intrinsics.areEqual(this.LIZ, c1104020ej7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104020ej7.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1104020ej7() {
        this("", "");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopConfig(sceneName=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1104020ej7(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
