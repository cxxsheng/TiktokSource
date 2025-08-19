package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0i88, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234850i88 {
    public static final List<C1234850i88> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new C1234850i88[]{new C1234850i88(1, 0), new C1234850i88(3, 1), new C1234850i88(7, 1), new C1234850i88(14, 1)});

    @SerializedName("frame_loss")
    public final int LIZ;

    @SerializedName("weight")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1234850i88) {
            return CheckNpe.checkEqual(((C1234850i88) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdDropFrameLevel:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1234850i88(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
