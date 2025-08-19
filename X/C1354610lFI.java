package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354610lFI {
    public final InfoStickerEffect LIZ;
    public final C1355600lGt LIZIZ;
    public final Integer LIZJ;
    public final Exception LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1354610lFI)) {
            return false;
        }
        C1354610lFI c1354610lFI = (C1354610lFI) obj;
        return Intrinsics.areEqual(this.LIZ, c1354610lFI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1354610lFI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1354610lFI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1354610lFI.LIZLLL);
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
        sb.append("InfoStickerEffectDownloadEvent(sticker=");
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

    public C1354610lFI(InfoStickerEffect sticker, C1355600lGt info, Integer num, Exception exc) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = sticker;
        this.LIZIZ = info;
        this.LIZJ = num;
        this.LIZLLL = exc;
    }
}
