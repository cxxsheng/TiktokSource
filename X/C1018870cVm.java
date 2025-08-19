package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018870cVm {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName("action_params")
    public final String LIZIZ;

    @SerializedName("action_type")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1018870cVm)) {
            return false;
        }
        C1018870cVm c1018870cVm = (C1018870cVm) obj;
        return Intrinsics.areEqual(this.LIZ, c1018870cVm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1018870cVm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1018870cVm.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarItem(icon=");
        sb.append(this.LIZ);
        sb.append(", actionParams=");
        sb.append(this.LIZIZ);
        sb.append(", actionType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1018870cVm() {
        this(null, null, null);
    }

    public C1018870cVm(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
