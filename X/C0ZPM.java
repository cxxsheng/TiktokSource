package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPM, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPM {
    public final C0ZPO LIZ;
    public final C0ZPO LIZIZ;
    public final C0ZPO LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public C0ZPM() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZPM)) {
            return false;
        }
        C0ZPM c0zpm = (C0ZPM) obj;
        return Intrinsics.areEqual(this.LIZ, c0zpm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0zpm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0zpm.LIZJ) && this.LIZLLL == c0zpm.LIZLLL && this.LJ == c0zpm.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C0ZPO c0zpo = this.LIZJ;
        return ((((iHashCode + (c0zpo == null ? 0 : c0zpo.hashCode())) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerGameExtraRenderSeiInfo(gameAreaInfo=");
        sb.append(this.LIZ);
        sb.append(", cameraAreaInfo=");
        sb.append(this.LIZIZ);
        sb.append(", cameraHorizontalPosition=");
        sb.append(this.LIZJ);
        sb.append(", cameraHorizontalType=");
        sb.append(this.LIZLLL);
        sb.append(", cameraHidden=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0ZPM(int i) {
        this(new C0ZPO(0.0f, 0.0f, 0.0f, 0.0f), new C0ZPO(0.0f, 0.0f, 0.0f, 0.0f), null, 0, false);
    }

    public C0ZPM(C0ZPO gameAreaInfo, C0ZPO cameraAreaInfo, C0ZPO c0zpo, int i, boolean z) {
        Intrinsics.checkNotNullParameter(gameAreaInfo, "gameAreaInfo");
        Intrinsics.checkNotNullParameter(cameraAreaInfo, "cameraAreaInfo");
        this.LIZ = gameAreaInfo;
        this.LIZIZ = cameraAreaInfo;
        this.LIZJ = c0zpo;
        this.LIZLLL = i;
        this.LJ = z;
    }
}
