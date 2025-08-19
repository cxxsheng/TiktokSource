package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07FK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07FK {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final String LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Boolean.valueOf(this.LJI), this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C07FK) {
            return CheckNpe.checkEqual(((C07FK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfitOpenGameCenterItemModel:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C07FK(String appId, String name, String iconUrl, String version, String config, String desc, String gameCategory, boolean z) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
        this.LIZ = appId;
        this.LIZIZ = name;
        this.LIZJ = iconUrl;
        this.LIZLLL = version;
        this.LJ = config;
        this.LJFF = desc;
        this.LJI = z;
        this.LJII = gameCategory;
    }
}
