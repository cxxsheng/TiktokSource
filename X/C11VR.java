package X;

import com.bytedance.android.gamecp.host_api.service.aircompress.AirCompressListener;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11VR, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11VR {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final C11RP LJI;
    public final AirCompressListener LJII;
    public final IAirCompressInterceptCallback LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11VR)) {
            return false;
        }
        C11VR c11vr = (C11VR) obj;
        return Intrinsics.areEqual(this.LIZ, c11vr.LIZ) && this.LIZIZ == c11vr.LIZIZ && this.LIZJ == c11vr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c11vr.LIZLLL) && Intrinsics.areEqual(this.LJ, c11vr.LJ) && this.LJFF == c11vr.LJFF && Intrinsics.areEqual(this.LJI, c11vr.LJI) && Intrinsics.areEqual(this.LJII, c11vr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c11vr.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int iHashCode2 = (((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        C11RP c11rp = this.LJI;
        int iHashCode3 = (iHashCode2 + (c11rp == null ? 0 : c11rp.hashCode())) * 31;
        AirCompressListener airCompressListener = this.LJII;
        int iHashCode4 = (iHashCode3 + (airCompressListener == null ? 0 : airCompressListener.hashCode())) * 31;
        IAirCompressInterceptCallback iAirCompressInterceptCallback = this.LJIIIIZZ;
        return iHashCode4 + (iAirCompressInterceptCallback != null ? iAirCompressInterceptCallback.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACRestoreModel(gameName=");
        sb.append(this.LIZ);
        sb.append(", curTime=");
        sb.append(this.LIZIZ);
        sb.append(", restoreFrom=");
        sb.append(this.LIZJ);
        sb.append(", sourceApk=");
        sb.append(this.LIZLLL);
        sb.append(", targetApk=");
        sb.append(this.LJ);
        sb.append(", isForceRestore=");
        sb.append(this.LJFF);
        sb.append(", downloadShortInfo=");
        sb.append(this.LJI);
        sb.append(", airCompressListener=");
        sb.append(this.LJII);
        sb.append(", callback=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11VR() {
        this("", 0L, 0, "", "", false, null, null, null);
    }

    public C11VR(String gameName, long j, int i, String sourceApk, String targetApk, boolean z, C11RP c11rp, AirCompressListener airCompressListener, IAirCompressInterceptCallback iAirCompressInterceptCallback) {
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(sourceApk, "sourceApk");
        Intrinsics.checkNotNullParameter(targetApk, "targetApk");
        this.LIZ = gameName;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = sourceApk;
        this.LJ = targetApk;
        this.LJFF = z;
        this.LJI = c11rp;
        this.LJII = airCompressListener;
        this.LJIIIIZZ = iAirCompressInterceptCallback;
    }
}
