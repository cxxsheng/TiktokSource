package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20028713Ic {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final Aweme LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20028713Ic)) {
            return false;
        }
        C20028713Ic c20028713Ic = (C20028713Ic) obj;
        return this.LIZ == c20028713Ic.LIZ && this.LIZIZ == c20028713Ic.LIZIZ && this.LIZJ == c20028713Ic.LIZJ && Float.compare(this.LIZLLL, c20028713Ic.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c20028713Ic.LJ) && Intrinsics.areEqual(this.LJFF, c20028713Ic.LJFF) && Intrinsics.areEqual(this.LJI, c20028713Ic.LJI) && Intrinsics.areEqual(this.LJII, c20028713Ic.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20028713Ic.LJIIIIZZ);
    }

    public final int hashCode() {
        int iFloatToIntBits = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        Aweme aweme = this.LJ;
        return ((((((((iFloatToIntBits + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InsertAdUnionRequestParam(useInspire=");
        sb.append(this.LIZ);
        sb.append(", rit=");
        sb.append(this.LIZIZ);
        sb.append(", targetProgress=");
        sb.append(this.LIZJ);
        sb.append(", currentSpeed=");
        sb.append(this.LIZLLL);
        sb.append(", currentAweme=");
        sb.append(this.LJ);
        sb.append(", eventType=");
        sb.append(this.LJFF);
        sb.append(", playletScene=");
        sb.append(this.LJI);
        sb.append(", extraParams=");
        sb.append(this.LJII);
        sb.append(", slidePredict=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20028713Ic(boolean z, int i, int i2, float f, Aweme aweme, String eventType, String playletScene, String extraParams, String slidePredict) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(playletScene, "playletScene");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(slidePredict, "slidePredict");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = aweme;
        this.LJFF = eventType;
        this.LJI = playletScene;
        this.LJII = extraParams;
        this.LJIIIIZZ = slidePredict;
    }
}
