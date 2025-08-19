package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332350Cti {
    public static final C332320Ctf LJ = new C332320Ctf();

    @SerializedName("scene_type")
    public final Integer LIZ;

    @SerializedName("action_type")
    public final Integer LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C332670CuE LIZJ;

    @SerializedName("btm_fields")
    public final C330710Cr4 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C332350Cti)) {
            return false;
        }
        C332350Cti c332350Cti = (C332350Cti) obj;
        return Intrinsics.areEqual(this.LIZ, c332350Cti.LIZ) && Intrinsics.areEqual(this.LIZIZ, c332350Cti.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c332350Cti.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c332350Cti.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        C332670CuE c332670CuE = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c332670CuE == null ? 0 : c332670CuE.hashCode())) * 31;
        C330710Cr4 c330710Cr4 = this.LIZLLL;
        return iHashCode3 + (c330710Cr4 != null ? c330710Cr4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenSkuParams(sceneType=");
        sb.append(this.LIZ);
        sb.append(", actionType=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(", btmFields=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final C330710Cr4 LIZJ() {
        return this.LIZLLL;
    }

    public final C332670CuE LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public C332350Cti() {
        this(null, null, null, null);
    }

    public static C332350Cti LIZ(C332350Cti c332350Cti, Integer num, C330710Cr4 c330710Cr4) {
        Integer num2 = c332350Cti.LIZ;
        C332670CuE c332670CuE = c332350Cti.LIZJ;
        c332350Cti.getClass();
        return new C332350Cti(num2, num, c332670CuE, c330710Cr4);
    }

    public C332350Cti(Integer num, Integer num2, C332670CuE c332670CuE, C330710Cr4 c330710Cr4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = c332670CuE;
        this.LIZLLL = c330710Cr4;
    }
}
