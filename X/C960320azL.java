package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0azL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960320azL implements InterfaceC941860aVZ {
    public final float LIZ;
    public final float LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960320azL) {
            return CheckNpe.checkEqual(((C960320azL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GridFillBannerConfig:%s,%s,%s", LIZ());
    }

    @Override // X.InterfaceC941860aVZ
    public final float getTitleTextSize() {
        return this.LIZ;
    }

    public /* synthetic */ C960320azL(float f, float f2) {
        this(f, f2, UserPublishActiveness.INVALID_VALUE);
    }

    public C960320azL(float f, float f2, int i) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
    }
}
