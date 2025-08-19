package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811970VmS {

    @SerializedName("scene_name")
    public final String LIZ;

    @SerializedName("enter_from")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C811970VmS)) {
            return false;
        }
        C811970VmS c811970VmS = (C811970VmS) obj;
        return Intrinsics.areEqual(this.LIZ, c811970VmS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c811970VmS.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopCheckSettingRequestData(sceneName=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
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

    public C811970VmS(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
