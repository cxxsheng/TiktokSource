package X;

import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524750pfi {
    public final C1524760pfj LIZ;
    public final IPermissionConfigProvider LIZIZ;
    public final C967470bAs LIZJ;
    public final Application LIZLLL;
    public final InterfaceC522600KUt LJ;
    public final InterfaceC1524720pff LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524750pfi)) {
            return false;
        }
        C1524750pfi c1524750pfi = (C1524750pfi) obj;
        return Intrinsics.areEqual(this.LIZ, c1524750pfi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1524750pfi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1524750pfi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1524750pfi.LIZLLL) && Intrinsics.areEqual(this.LJ, c1524750pfi.LJ) && Intrinsics.areEqual(this.LJFF, c1524750pfi.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IPermissionConfigProvider iPermissionConfigProvider = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (iPermissionConfigProvider == null ? 0 : iPermissionConfigProvider.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        Application application = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (application == null ? 0 : application.hashCode())) * 31;
        InterfaceC522600KUt interfaceC522600KUt = this.LJ;
        int iHashCode4 = (iHashCode3 + (interfaceC522600KUt == null ? 0 : interfaceC522600KUt.hashCode())) * 31;
        InterfaceC1524720pff interfaceC1524720pff = this.LJFF;
        return iHashCode4 + (interfaceC1524720pff != null ? interfaceC1524720pff.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArgusInitConfig(hostConfig=");
        sb.append(this.LIZ);
        sb.append(", permissionConfigProvider=");
        sb.append(this.LIZIZ);
        sb.append(", env=");
        sb.append(this.LIZJ);
        sb.append(", application=");
        sb.append(this.LIZLLL);
        sb.append(", uploadSignFailedLynxDepend=");
        sb.append(this.LJ);
        sb.append(", lifeCycleDepend=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1524750pfi(C1524760pfj hostConfig, IPermissionConfigProvider iPermissionConfigProvider, C967470bAs env, Application application, C522590KUs c522590KUs, C1524900pfx c1524900pfx) {
        Intrinsics.checkNotNullParameter(hostConfig, "hostConfig");
        Intrinsics.checkNotNullParameter(env, "env");
        this.LIZ = hostConfig;
        this.LIZIZ = iPermissionConfigProvider;
        this.LIZJ = env;
        this.LIZLLL = application;
        this.LJ = c522590KUs;
        this.LJFF = c1524900pfx;
    }
}
