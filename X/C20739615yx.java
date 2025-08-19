package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiSpu;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15yx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20739615yx {
    public final Aweme LIZ;
    public final PoiSpu LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Context LJFF;
    public final PoiBundle LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public C20739615yx() {
        this(null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20739615yx)) {
            return false;
        }
        C20739615yx c20739615yx = (C20739615yx) obj;
        return Intrinsics.areEqual(this.LIZ, c20739615yx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20739615yx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20739615yx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20739615yx.LIZLLL) && Intrinsics.areEqual(this.LJ, c20739615yx.LJ) && Intrinsics.areEqual(this.LJFF, c20739615yx.LJFF) && Intrinsics.areEqual(this.LJI, c20739615yx.LJI) && Intrinsics.areEqual(this.LJII, c20739615yx.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20739615yx.LJIIIIZZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        PoiSpu poiSpu = this.LIZIZ;
        int iHashCode2 = (iHashCode + (poiSpu == null ? 0 : poiSpu.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Context context = this.LJFF;
        int iHashCode6 = (iHashCode5 + (context == null ? 0 : context.hashCode())) * 31;
        PoiBundle poiBundle = this.LJI;
        int iHashCode7 = (iHashCode6 + (poiBundle == null ? 0 : poiBundle.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiEnterServicePageParams(aweme=");
        sb.append(this.LIZ);
        sb.append(", poiSpu=");
        sb.append(this.LIZIZ);
        sb.append(", productId=");
        sb.append(this.LIZJ);
        sb.append(", platformSource=");
        sb.append(this.LIZLLL);
        sb.append(", productType=");
        sb.append(this.LJ);
        sb.append(", context=");
        sb.append(this.LJFF);
        sb.append(", poiBundle=");
        sb.append(this.LJI);
        sb.append(", anchorItemId=");
        sb.append(this.LJII);
        sb.append(", url=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20739615yx(Aweme aweme, PoiSpu poiSpu, String str, Integer num, Integer num2, Context context, PoiBundle poiBundle, String str2, int i) {
        aweme = (i & 1) != 0 ? null : aweme;
        poiSpu = (i & 2) != 0 ? null : poiSpu;
        str = (i & 4) != 0 ? null : str;
        num = (i & 8) != 0 ? null : num;
        num2 = (i & 16) != 0 ? null : num2;
        context = (i & 32) != 0 ? null : context;
        poiBundle = (i & 64) != 0 ? null : poiBundle;
        str2 = (i & 256) != 0 ? null : str2;
        this.LIZ = aweme;
        this.LIZIZ = poiSpu;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = context;
        this.LJI = poiBundle;
        this.LJII = null;
        this.LJIIIIZZ = str2;
    }
}
