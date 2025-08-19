package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789600UrT {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C789600UrT) {
            return CheckNpe.checkEqual(((C789600UrT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SceneDbManager$SceneBasicInfo:%s,%s,%s,%s", LIZ());
    }

    public C789600UrT(String origin, String attachScene, String clientComponent, int i) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        Intrinsics.checkNotNullParameter(clientComponent, "clientComponent");
        this.LIZ = origin;
        this.LIZIZ = attachScene;
        this.LIZJ = clientComponent;
        this.LIZLLL = i;
    }
}
