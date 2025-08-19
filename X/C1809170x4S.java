package X;

import com.bytedance.bdp.appbase.service.protocol.external.entity.LaunchAppConstant$ActionWhenNotInstall;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x4S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809170x4S {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final LaunchAppConstant$ActionWhenNotInstall LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;
    public final Boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1809170x4S)) {
            return false;
        }
        C1809170x4S c1809170x4S = (C1809170x4S) obj;
        return Intrinsics.areEqual(this.LIZ, c1809170x4S.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1809170x4S.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1809170x4S.LIZJ) && this.LIZLLL == c1809170x4S.LIZLLL && Intrinsics.areEqual(this.LJ, c1809170x4S.LJ) && this.LJFF == c1809170x4S.LJFF && Intrinsics.areEqual(this.LJI, c1809170x4S.LJI) && Intrinsics.areEqual(this.LJII, c1809170x4S.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJII;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchExternalAppParam(packageName=");
        sb.append(this.LIZ);
        sb.append(", appName=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", actionWhenNotInstall=");
        sb.append(this.LIZLLL);
        sb.append(", downloadUrl=");
        sb.append(this.LJ);
        sb.append(", showDialog=");
        sb.append(this.LJFF);
        sb.append(", description=");
        sb.append(this.LJI);
        sb.append(", hasInstalled=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1809170x4S(String packageName, String appName, String schema, LaunchAppConstant$ActionWhenNotInstall actionWhenNotInstall, String str, boolean z, String str2, Boolean bool, int i) {
        appName = (i & 2) != 0 ? "" : appName;
        actionWhenNotInstall = (i & 8) != 0 ? LaunchAppConstant$ActionWhenNotInstall.DO_NOTHING : actionWhenNotInstall;
        str = (i & 16) != 0 ? null : str;
        z = (i & 32) != 0 ? false : z;
        str2 = (i & 64) != 0 ? null : str2;
        bool = (i & 128) != 0 ? null : bool;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(actionWhenNotInstall, "actionWhenNotInstall");
        this.LIZ = packageName;
        this.LIZIZ = appName;
        this.LIZJ = schema;
        this.LIZLLL = actionWhenNotInstall;
        this.LJ = str;
        this.LJFF = z;
        this.LJI = str2;
        this.LJII = bool;
    }
}
