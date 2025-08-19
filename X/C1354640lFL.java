package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354640lFL {
    public final Effect LIZ;
    public final C1355620lGv LIZIZ;
    public final Integer LIZJ;
    public final Exception LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1354640lFL)) {
            return false;
        }
        C1354640lFL c1354640lFL = (C1354640lFL) obj;
        return Intrinsics.areEqual(this.LIZ, c1354640lFL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1354640lFL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1354640lFL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1354640lFL.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Exception exc = this.LIZLLL;
        return iHashCode2 + (exc != null ? exc.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoStickerDownloadEvent(effect=");
        sb.append(this.LIZ);
        sb.append(", info=");
        sb.append(this.LIZIZ);
        sb.append(", progress=");
        sb.append(this.LIZJ);
        sb.append(", exception=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1354640lFL(Effect effect, C1355620lGv info, Integer num, Exception exc) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = effect;
        this.LIZIZ = info;
        this.LIZJ = num;
        this.LIZLLL = exc;
    }
}
