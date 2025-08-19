package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418580GMr {
    public final boolean LIZ;
    public final int LIZIZ;
    public final Function1<Creation, Creation> LIZJ;
    public final Map<String, Object> LIZLLL;

    public C418580GMr() {
        this(false, 0, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418580GMr)) {
            return false;
        }
        C418580GMr c418580GMr = (C418580GMr) obj;
        return this.LIZ == c418580GMr.LIZ && this.LIZIZ == c418580GMr.LIZIZ && Intrinsics.areEqual(this.LIZJ, c418580GMr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c418580GMr.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        Function1<Creation, Creation> function1 = this.LIZJ;
        int iHashCode = (i + (function1 == null ? 0 : function1.hashCode())) * 31;
        Map<String, Object> map = this.LIZLLL;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCUgcFusionAlbumJumperBizData(needShowPortraitBar=");
        sb.append(this.LIZ);
        sb.append(", requestCode=");
        sb.append(this.LIZIZ);
        sb.append(", tryMergeSocialCameraCreation=");
        sb.append(this.LIZJ);
        sb.append(", featuresParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C418580GMr(boolean z, int i, Function1 function1, Map map, int i2) {
        z = (i2 & 1) != 0 ? true : z;
        i = (i2 & 2) != 0 ? 204 : i;
        function1 = (i2 & 4) != 0 ? null : function1;
        map = (i2 & 8) != 0 ? null : map;
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = function1;
        this.LIZLLL = map;
    }
}
