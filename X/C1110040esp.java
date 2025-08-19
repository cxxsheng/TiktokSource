package X;

import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0esp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110040esp {
    public final long LIZ;
    public final long LIZIZ;
    public final SceneStrategyData LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1110040esp) {
            return CheckNpe.checkEqual(((C1110040esp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SceneStrategyDataDecorator:%s,%s,%s", LIZ());
    }

    public C1110040esp(long j, long j2, SceneStrategyData sceneStrategyData) {
        Intrinsics.checkNotNullParameter(sceneStrategyData, "sceneStrategyData");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = sceneStrategyData;
    }
}
