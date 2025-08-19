package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849660y7l {

    @SerializedName("update")
    public final long LIZ;

    @SerializedName("coldup_update")
    public final long LIZIZ;

    @SerializedName("frontier_update")
    public final long LIZJ;

    @SerializedName("font_update")
    public final long LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1849660y7l) {
            return CheckNpe.checkEqual(((C1849660y7l) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationFetchFrequencyConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final long LIZ(RelationFetchScene fetchScene) {
        Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
        int i = C1849650y7k.LIZ[fetchScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return 600L;
                    }
                    return this.LIZLLL;
                }
                return this.LIZJ;
            }
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public C1849660y7l(long j, long j2, long j3, long j4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
    }
}
