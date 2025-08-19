package X;

import com.ss.android.ugc.aweme.shortvideo.publish.Resolution;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314171FbQ {
    public final Resolution LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2314171FbQ) {
            return CheckNpe.checkEqual(((C2314171FbQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompileProbe$tryInitData$createStartProbeSingle$ResAndSettings:%s,%s", LIZ());
    }

    public C2314171FbQ(Resolution resolution, String settings) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.LIZ = resolution;
        this.LIZIZ = settings;
    }
}
