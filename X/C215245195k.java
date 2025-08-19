package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.195k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215245195k {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final String LJII;
    public final long LJIIIIZZ;
    public final String LJIIIZ;
    public Map<String, ? extends Object> LJIIJ;

    public C215245195k() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C215245195k)) {
            return false;
        }
        C215245195k c215245195k = (C215245195k) obj;
        return Intrinsics.areEqual(this.LIZ, c215245195k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c215245195k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c215245195k.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c215245195k.LIZLLL) && Intrinsics.areEqual(this.LJ, c215245195k.LJ) && Intrinsics.areEqual(this.LJFF, c215245195k.LJFF) && this.LJI == c215245195k.LJI && Intrinsics.areEqual(this.LJII, c215245195k.LJII) && this.LJIIIIZZ == c215245195k.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c215245195k.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c215245195k.LJIIJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((((((((((((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31;
        long j = this.LJIIIIZZ;
        return ((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("label=");
        sb.append(this.LIZIZ);
        sb.append(", refer=");
        sb.append(this.LIZJ);
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        if (this.LIZLLL.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", showFailReason=");
            sb3.append(this.LIZLLL);
            sb2.append(StringBuilderCache.release(sb3));
        }
        if (this.LJ.length() > 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", cardType=");
            sb4.append(this.LJ);
            sb2.append(StringBuilderCache.release(sb4));
        }
        if (this.LJFF.length() > 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(", status=");
            sb5.append(this.LJFF);
            sb2.append(StringBuilderCache.release(sb5));
        }
        if (this.LJIIIZ.length() > 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(", contentType=");
            sb6.append(this.LJIIIZ);
            sb2.append(StringBuilderCache.release(sb6));
        }
        if (this.LIZ != null) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(", aweme_id=");
            sb7.append(this.LIZ.getAid());
            sb2.append(StringBuilderCache.release(sb7));
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(", is_preload=");
        sb8.append(this.LJI);
        sb2.append(StringBuilderCache.release(sb8));
        if (this.LJII.length() > 0) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(", anchor_id=");
            sb9.append(this.LJI);
            sb2.append(StringBuilderCache.release(sb9));
        }
        if (this.LJIIIIZZ != 0) {
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(", room_id=");
            sb10.append(this.LJI);
            sb2.append(StringBuilderCache.release(sb10));
        }
        if (!this.LJIIJ.isEmpty()) {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(", ad_extra_data=");
            sb11.append(this.LJIIJ);
            sb2.append(StringBuilderCache.release(sb11));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C215245195k(Aweme aweme, String str, String str2, String str3, String str4, String str5, boolean z, String str6, long j, String str7, Map map) {
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = z;
        this.LJII = str6;
        this.LJIIIIZZ = j;
        this.LJIIIZ = str7;
        this.LJIIJ = map;
    }
}
