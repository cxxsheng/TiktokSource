package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVA {
    public final Map<String, String> LIZ;
    public final Map<String, String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UVA) {
            return CheckNpe.checkEqual(((C0UVA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrackCommentParams:%s,%s", LIZ());
    }

    public C0UVA(Map<String, String> lunaCommonData, Map<String, String> playCommonData) {
        Intrinsics.checkNotNullParameter(lunaCommonData, "lunaCommonData");
        Intrinsics.checkNotNullParameter(playCommonData, "playCommonData");
        this.LIZ = lunaCommonData;
        this.LIZIZ = playCommonData;
    }
}
