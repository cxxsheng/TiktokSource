package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2003407mH implements InterfaceC807002yn {

    @SerializedName("entrance_offline")
    public final C2003207mF LIZ;

    @SerializedName("lottie_offline")
    public final C2003307mG LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2003407mH)) {
            return false;
        }
        C2003407mH c2003407mH = (C2003407mH) obj;
        return Intrinsics.areEqual(this.LIZ, c2003407mH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2003407mH.LIZIZ);
    }

    public final int hashCode() {
        C2003207mF c2003207mF = this.LIZ;
        int iHashCode = (c2003207mF == null ? 0 : c2003207mF.hashCode()) * 31;
        C2003307mG c2003307mG = this.LIZIZ;
        return iHashCode + (c2003307mG != null ? c2003307mG.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarOfflineConfig(entranceOffline=");
        sb.append(this.LIZ);
        sb.append(", lottieOffline=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2003207mF LIZ() {
        return this.LIZ;
    }

    public final C2003307mG LIZIZ() {
        return this.LIZIZ;
    }

    public C2003407mH() {
        this(null, null);
    }

    public C2003407mH(C2003207mF c2003207mF, C2003307mG c2003307mG) {
        this.LIZ = c2003207mF;
        this.LIZIZ = c2003307mG;
    }
}
