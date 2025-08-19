package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964860b6f {
    public final int LIZ;
    public final UrlModel LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964860b6f)) {
            return false;
        }
        C964860b6f c964860b6f = (C964860b6f) obj;
        return this.LIZ == c964860b6f.LIZ && Intrinsics.areEqual(this.LIZIZ, c964860b6f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964860b6f.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        UrlModel urlModel = this.LIZIZ;
        int iHashCode = (i + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorPublishStruct(type=");
        sb.append(this.LIZ);
        sb.append(", addedIcon=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C964860b6f(int i, UrlModel urlModel, String str) {
        this.LIZ = i;
        this.LIZIZ = urlModel;
        this.LIZJ = str;
    }
}
