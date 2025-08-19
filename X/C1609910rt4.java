package X;

import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeDimension;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeScene;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rt4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609910rt4 {
    public final DegradeScene LIZ;
    public final DegradeSceneLevel LIZIZ;
    public final DegradeDimension LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1609910rt4) {
            return CheckNpe.checkEqual(((C1609910rt4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DegradeRequest:%s,%s,%s", LIZ());
    }

    public C1609910rt4(DegradeScene degradeScene, DegradeSceneLevel degradeLevel, DegradeDimension degradeDimension) {
        Intrinsics.checkNotNullParameter(degradeScene, "degradeScene");
        Intrinsics.checkNotNullParameter(degradeLevel, "degradeLevel");
        Intrinsics.checkNotNullParameter(degradeDimension, "degradeDimension");
        this.LIZ = degradeScene;
        this.LIZIZ = degradeLevel;
        this.LIZJ = degradeDimension;
    }
}
