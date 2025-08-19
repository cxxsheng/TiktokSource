package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0h80, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196330h80 {
    public final String LIZ = "search_result";
    public final String LIZIZ = "goods_search";

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1196330h80) {
            return CheckNpe.checkEqual(((C1196330h80) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeelGoodMobParams:%s,%s", LIZ());
    }
}
