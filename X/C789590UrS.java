package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789590UrS {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<String> LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C789590UrS) {
            return CheckNpe.checkEqual(((C789590UrS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FullSceneInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C789590UrS(String sceneId, String origin, String attachScene, String clientComponent, List<String> fullUrls, int i) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        Intrinsics.checkNotNullParameter(clientComponent, "clientComponent");
        Intrinsics.checkNotNullParameter(fullUrls, "fullUrls");
        this.LIZ = sceneId;
        this.LIZIZ = origin;
        this.LIZJ = attachScene;
        this.LIZLLL = clientComponent;
        this.LJ = fullUrls;
        this.LJFF = i;
    }
}
