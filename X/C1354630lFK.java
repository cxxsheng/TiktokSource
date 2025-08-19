package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354630lFK {
    public final InfoStickerEffect LIZ;
    public final C1355610lGu LIZIZ;
    public final Integer LIZJ;
    public final Exception LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1354630lFK)) {
            return false;
        }
        C1354630lFK c1354630lFK = (C1354630lFK) obj;
        return Intrinsics.areEqual(this.LIZ, c1354630lFK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1354630lFK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1354630lFK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1354630lFK.LIZLLL);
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
        sb.append("InfoStickerNewDownloadEvent(effect=");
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

    public C1354630lFK(InfoStickerEffect effect, C1355610lGu info, Integer num, Exception exc) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = effect;
        this.LIZIZ = info;
        this.LIZJ = num;
        this.LIZLLL = exc;
    }
}
