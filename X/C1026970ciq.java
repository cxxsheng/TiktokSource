package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026970ciq {
    public final String LIZ;
    public final CharSequence LIZIZ;
    public final UrlModel LIZJ;
    public final CharSequence LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1026970ciq)) {
            return false;
        }
        C1026970ciq c1026970ciq = (C1026970ciq) obj;
        return Intrinsics.areEqual(this.LIZ, c1026970ciq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1026970ciq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1026970ciq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1026970ciq.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        CharSequence charSequence = this.LIZLLL;
        return iHashCode2 + (charSequence != null ? charSequence.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandGuideUpdateData(aid=");
        sb.append(this.LIZ);
        sb.append(", btnText=");
        sb.append((Object) this.LIZIZ);
        sb.append(", btnIcon=");
        sb.append(this.LIZJ);
        sb.append(", topTipText=");
        sb.append((Object) this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1026970ciq(String aid, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
        this.LIZIZ = "";
        this.LIZJ = null;
        this.LIZLLL = charSequence;
    }
}
