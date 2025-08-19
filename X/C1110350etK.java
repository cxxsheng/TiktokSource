package X;

import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110350etK {
    public final AbstractC1110330etI LIZ;
    public final C1110520etb LIZIZ;
    public final C1110340etJ LIZJ;
    public final DesktopRequestData LIZLLL;
    public final C1110200et5 LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1110350etK) {
            return CheckNpe.checkEqual(((C1110350etK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SceneInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1110350etK(C1110420etR c1110420etR, C1110520etb c1110520etb, C1110340etJ c1110340etJ, DesktopRequestData desktopRequestData) {
        this(c1110420etR, c1110520etb, c1110340etJ, desktopRequestData, new C1110200et5(0));
    }

    public C1110350etK(AbstractC1110330etI sceneStrategyConfig, C1110520etb guideConfig, C1110340etJ installConfig, DesktopRequestData requestData, C1110200et5 extraUgCustomMobParams) {
        Intrinsics.checkNotNullParameter(sceneStrategyConfig, "sceneStrategyConfig");
        Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
        Intrinsics.checkNotNullParameter(installConfig, "installConfig");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(extraUgCustomMobParams, "extraUgCustomMobParams");
        this.LIZ = sceneStrategyConfig;
        this.LIZIZ = guideConfig;
        this.LIZJ = installConfig;
        this.LIZLLL = requestData;
        this.LJ = extraUgCustomMobParams;
    }
}
