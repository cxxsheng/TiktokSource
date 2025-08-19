package X;

import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeScene;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.TapLikeFeatureLevel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610230rta {
    public final DegradeScene LIZ;
    public final DegradeSceneLevel LIZIZ;
    public final TapLikeFeatureLevel LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1610230rta) {
            return CheckNpe.checkEqual(((C1610230rta) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TapLikeDegradeStrategyV2$TapLikeDegradeProjection:%s,%s,%s", LIZ());
    }

    public C1610230rta(DegradeScene degradeScene, DegradeSceneLevel degradeSceneLevel, TapLikeFeatureLevel degradeFeatureLevel) {
        Intrinsics.checkNotNullParameter(degradeScene, "degradeScene");
        Intrinsics.checkNotNullParameter(degradeSceneLevel, "degradeSceneLevel");
        Intrinsics.checkNotNullParameter(degradeFeatureLevel, "degradeFeatureLevel");
        this.LIZ = degradeScene;
        this.LIZIZ = degradeSceneLevel;
        this.LIZJ = degradeFeatureLevel;
    }
}
