package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18DJ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18DJ {
    public final String LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18DJ) {
            return CheckNpe.checkEqual(((C18DJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchTopicPublishWrapper$SearchTopicPublishStageUpdateV2Event:%s,%s", LIZ());
    }

    public C18DJ(String currentStage, float f) {
        Intrinsics.checkNotNullParameter(currentStage, "currentStage");
        this.LIZ = currentStage;
        this.LIZIZ = f;
    }
}
