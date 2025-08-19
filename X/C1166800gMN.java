package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gMN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166800gMN {
    public final int LIZ;
    public final C1166630gM6 LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1166800gMN)) {
            return false;
        }
        C1166800gMN c1166800gMN = (C1166800gMN) obj;
        return this.LIZ == c1166800gMN.LIZ && Intrinsics.areEqual(this.LIZIZ, c1166800gMN.LIZIZ) && this.LIZJ == c1166800gMN.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1166800gMN.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1166630gM6 c1166630gM6 = this.LIZIZ;
        return ((((i + (c1166630gM6 == null ? 0 : c1166630gM6.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinData(code=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", fromTouchPrefetch=");
        sb.append(this.LIZJ);
        sb.append(", scene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1166800gMN(int i, C1166630gM6 c1166630gM6, boolean z, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = i;
        this.LIZIZ = c1166630gM6;
        this.LIZJ = z;
        this.LIZLLL = scene;
    }
}
