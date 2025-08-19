package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iaj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473460Iaj {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C473460Iaj)) {
            return false;
        }
        C473460Iaj c473460Iaj = (C473460Iaj) obj;
        return Intrinsics.areEqual(this.LIZ, c473460Iaj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c473460Iaj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c473460Iaj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c473460Iaj.LIZLLL) && Intrinsics.areEqual(this.LJ, c473460Iaj.LJ) && Intrinsics.areEqual(this.LJFF, c473460Iaj.LJFF);
    }

    public final int hashCode() {
        return (((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScGame(appId='");
        sb.append(this.LIZ);
        sb.append("', appName='");
        sb.append(this.LIZIZ);
        sb.append("', appIcon='");
        sb.append(this.LIZJ);
        sb.append("', version='");
        sb.append(this.LIZLLL);
        sb.append("', versionType='");
        sb.append(this.LJ);
        sb.append("', extra='");
        sb.append(this.LJFF);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C473460Iaj(String appId, String appName, String appIcon, String version, String versionType, String extra) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appIcon, "appIcon");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = appId;
        this.LIZIZ = appName;
        this.LIZJ = appIcon;
        this.LIZLLL = version;
        this.LJ = versionType;
        this.LJFF = extra;
    }
}
