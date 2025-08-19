package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Stz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740200Stz {
    public final boolean LIZ;
    public final C736840SoZ LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C740200Stz)) {
            return false;
        }
        C740200Stz c740200Stz = (C740200Stz) obj;
        return this.LIZ == c740200Stz.LIZ && Intrinsics.areEqual(this.LIZIZ, c740200Stz.LIZIZ) && this.LIZJ == c740200Stz.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C736840SoZ c736840SoZ = this.LIZIZ;
        return ((i + (c736840SoZ == null ? 0 : c736840SoZ.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniTagPanelSceneStates(default=");
        sb.append(this.LIZ);
        sb.append(", editSticker=");
        sb.append(this.LIZIZ);
        sb.append(", isNewCustom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C740200Stz LIZ(C740200Stz c740200Stz, C736840SoZ c736840SoZ) {
        boolean z = c740200Stz.LIZ;
        boolean z2 = c740200Stz.LIZJ;
        c740200Stz.getClass();
        return new C740200Stz(z, c736840SoZ, z2);
    }

    public C740200Stz(boolean z, C736840SoZ c736840SoZ, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = c736840SoZ;
        this.LIZJ = z2;
    }
}
