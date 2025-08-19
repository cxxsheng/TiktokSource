package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0InB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481180InB {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final boolean LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C481180InB) {
            return CheckNpe.checkEqual(((C481180InB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppCloudConfig:%s,%s,%s,%s", LIZ());
    }

    public C481180InB(String appId, boolean z, List<String> sceneList, String gameId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(sceneList, "sceneList");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        this.LIZ = appId;
        this.LIZIZ = z;
        this.LIZJ = sceneList;
        this.LIZLLL = gameId;
    }
}
