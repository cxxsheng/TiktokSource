package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ulJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720420ulJ {
    public final boolean LIZ;
    public final UrlModel LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1720420ulJ)) {
            return false;
        }
        C1720420ulJ c1720420ulJ = (C1720420ulJ) obj;
        return this.LIZ == c1720420ulJ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1720420ulJ.LIZIZ) && this.LIZJ == c1720420ulJ.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        UrlModel urlModel = this.LIZIZ;
        return ((i + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImportantMsgTipsAvatar(isUrlModel=");
        sb.append(this.LIZ);
        sb.append(", urlModel=");
        sb.append(this.LIZIZ);
        sb.append(", resId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1720420ulJ(boolean z, UrlModel urlModel, int i) {
        this.LIZ = z;
        this.LIZIZ = urlModel;
        this.LIZJ = i;
    }
}
