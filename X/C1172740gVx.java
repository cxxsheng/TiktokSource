package X;

import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchExperiment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172740gVx {
    public final String LIZ;
    public final VoiceSearchExperiment.AvailableSceneConfig LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1172740gVx) {
            return CheckNpe.checkEqual(((C1172740gVx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VosScene:%s,%s", LIZ());
    }

    public C1172740gVx(String name, VoiceSearchExperiment.AvailableSceneConfig config) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = name;
        this.LIZIZ = config;
    }
}
