package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18DU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18DU {

    @SerializedName("location_shake_config")
    public final C21763319zg LIZ;

    @SerializedName("global_shake_black_activity_list")
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18DU)) {
            return false;
        }
        C18DU c18du = (C18DU) obj;
        return Intrinsics.areEqual(this.LIZ, c18du.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18du.LIZIZ);
    }

    public final int hashCode() {
        C21763319zg c21763319zg = this.LIZ;
        int iHashCode = (c21763319zg == null ? 0 : c21763319zg.hashCode()) * 31;
        String[] strArr = this.LIZIZ;
        return iHashCode + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyDogConfig(locationShakeConfig=");
        sb.append(this.LIZ);
        sb.append(", globalShakeBlackActivityList=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public C18DU() {
        this(new C21763319zg(), C15OO.LIZ);
    }

    public C18DU(C21763319zg c21763319zg, String[] strArr) {
        this.LIZ = c21763319zg;
        this.LIZIZ = strArr;
    }
}
