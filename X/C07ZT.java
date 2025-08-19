package X;

import com.bytedance.android.live.broadcast.datalayer.Suggest;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ZT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07ZT {
    public final Text LIZ;
    public final C1586890rHw LIZIZ;
    public final List<Suggest> LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07ZT)) {
            return false;
        }
        C07ZT c07zt = (C07ZT) obj;
        return Intrinsics.areEqual(this.LIZ, c07zt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c07zt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c07zt.LIZJ) && this.LIZLLL == c07zt.LIZLLL;
    }

    public final int hashCode() {
        Text text = this.LIZ;
        int iHashCode = (text == null ? 0 : text.hashCode()) * 31;
        C1586890rHw c1586890rHw = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1586890rHw == null ? 0 : c1586890rHw.hashCode())) * 31;
        List<Suggest> list = this.LIZJ;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestAreaData(suggestText=");
        sb.append(this.LIZ);
        sb.append(", localSuggestText=");
        sb.append(this.LIZIZ);
        sb.append(", suggests=");
        sb.append(this.LIZJ);
        sb.append(", visibility=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07ZT(Text text, C1586890rHw c1586890rHw, List<Suggest> list, int i) {
        this.LIZ = text;
        this.LIZIZ = c1586890rHw;
        this.LIZJ = list;
        this.LIZLLL = i;
    }
}
