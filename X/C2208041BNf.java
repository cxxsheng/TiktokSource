package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.RelatedVideoHotspotInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208041BNf {
    public final boolean LIZ;
    public final RelatedVideoHotspotInfo LIZIZ;
    public final List<C2Model> LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2208041BNf)) {
            return false;
        }
        C2208041BNf c2208041BNf = (C2208041BNf) obj;
        return this.LIZ == c2208041BNf.LIZ && Intrinsics.areEqual(this.LIZIZ, c2208041BNf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2208041BNf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2208041BNf.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        RelatedVideoHotspotInfo relatedVideoHotspotInfo = this.LIZIZ;
        int iHashCode = (((i + (relatedVideoHotspotInfo == null ? 0 : relatedVideoHotspotInfo.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotResponseModel(hasMore=");
        sb.append(this.LIZ);
        sb.append(", videoHotSpot=");
        sb.append(this.LIZIZ);
        sb.append(", list=");
        sb.append(this.LIZJ);
        sb.append(", imprId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2208041BNf() {
        this(false, null, CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public static C2208041BNf LIZ(C2208041BNf c2208041BNf, List list, int i) {
        boolean z;
        RelatedVideoHotspotInfo relatedVideoHotspotInfo;
        if ((i & 1) != 0) {
            z = c2208041BNf.LIZ;
        } else {
            z = false;
        }
        String str = null;
        if ((i & 2) != 0) {
            relatedVideoHotspotInfo = c2208041BNf.LIZIZ;
        } else {
            relatedVideoHotspotInfo = null;
        }
        if ((i & 4) != 0) {
            list = c2208041BNf.LIZJ;
        }
        if ((i & 8) != 0) {
            str = c2208041BNf.LIZLLL;
        }
        Intrinsics.checkNotNullParameter(list, "list");
        return new C2208041BNf(z, relatedVideoHotspotInfo, list, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2208041BNf(boolean z, RelatedVideoHotspotInfo relatedVideoHotspotInfo, List<? extends C2Model> list, String str) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = z;
        this.LIZIZ = relatedVideoHotspotInfo;
        this.LIZJ = list;
        this.LIZLLL = str;
    }
}
