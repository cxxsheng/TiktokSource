package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QrE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687530QrE {
    public final CameraShootMode LIZ;
    public final CameraShootMode LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C687530QrE)) {
            return false;
        }
        C687530QrE c687530QrE = (C687530QrE) obj;
        return this.LIZ == c687530QrE.LIZ && this.LIZIZ == c687530QrE.LIZIZ && this.LIZJ == c687530QrE.LIZJ && this.LIZLLL == c687530QrE.LIZLLL;
    }

    public final int hashCode() {
        CameraShootMode cameraShootMode = this.LIZ;
        return ((((((cameraShootMode == null ? 0 : cameraShootMode.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootModeSwitchState(from=");
        sb.append(this.LIZ);
        sb.append(", to=");
        sb.append(this.LIZIZ);
        sb.append(", updateUI=");
        sb.append(this.LIZJ);
        sb.append(", changeType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        if (this.LIZ == null) {
            return true;
        }
        return false;
    }

    public /* synthetic */ C687530QrE(CameraShootMode cameraShootMode, CameraShootMode cameraShootMode2, int i, int i2) {
        this(cameraShootMode, cameraShootMode2, false, (i2 & 8) != 0 ? 0 : i);
    }

    public C687530QrE(CameraShootMode cameraShootMode, CameraShootMode to, boolean z, int i) {
        Intrinsics.checkNotNullParameter(to, "to");
        this.LIZ = cameraShootMode;
        this.LIZIZ = to;
        this.LIZJ = z;
        this.LIZLLL = i;
    }
}
