package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701120RVj {
    public final Effect LIZ;
    public final boolean LIZIZ;
    public final C700680RTr LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C701120RVj)) {
            return false;
        }
        C701120RVj c701120RVj = (C701120RVj) obj;
        return Intrinsics.areEqual(this.LIZ, c701120RVj.LIZ) && this.LIZIZ == c701120RVj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c701120RVj.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C700680RTr c700680RTr = this.LIZJ;
        return iHashCode + (c700680RTr == null ? 0 : c700680RTr.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerDownloadRequest(effect=");
        sb.append(this.LIZ);
        sb.append(", isAuto=");
        sb.append(this.LIZIZ);
        sb.append(", request=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C701120RVj(Effect effect, boolean z, C700680RTr c700680RTr) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
        this.LIZIZ = z;
        this.LIZJ = c700680RTr;
    }

    public /* synthetic */ C701120RVj(Effect effect, boolean z, C700680RTr c700680RTr, int i) {
        this(effect, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : c700680RTr);
    }
}
