package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C352701Ik {

    @SerializedName("is_forbidden")
    public final boolean LIZ;

    @SerializedName("fuse_api_list")
    public final List<Integer> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C352701Ik) {
            return CheckNpe.checkEqual(((C352701Ik) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReadPhoneSetting:%s,%s", LIZIZ());
    }

    public final List<Integer> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C352701Ik() {
        this(true, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101600, 101601, 101400, 101900, 102008, 101200, 102002, 104600, 101602, 100912, 102007, 102015, 102049, 102000, 102059, 102035, 102131, 102130, 102012, 102133, 102046, 102006, 102009, 102011, 102126, 102058, 102010}));
    }

    public C352701Ik(boolean z, List<Integer> fuseApiList) {
        Intrinsics.checkNotNullParameter(fuseApiList, "fuseApiList");
        this.LIZ = z;
        this.LIZIZ = fuseApiList;
    }
}
