package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772090UAi {
    public final boolean LIZ;
    public final List<SlipEffect> LIZIZ;
    public final List<SlipEffect> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C772090UAi)) {
            return false;
        }
        C772090UAi c772090UAi = (C772090UAi) obj;
        return this.LIZ == c772090UAi.LIZ && Intrinsics.areEqual(this.LIZIZ, c772090UAi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c772090UAi.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<SlipEffect> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<SlipEffect> list2 = this.LIZJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OneClickFilmPanelRecommendEvent(success=");
        sb.append(this.LIZ);
        sb.append(", recommendData=");
        sb.append(this.LIZIZ);
        sb.append(", slideData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C772090UAi() {
        this(false, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C772090UAi(boolean z, List<? extends SlipEffect> list, List<? extends SlipEffect> list2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
