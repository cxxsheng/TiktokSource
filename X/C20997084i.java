package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20997084i {
    public final UrlModel LIZ;
    public final UrlModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20997084i)) {
            return false;
        }
        C20997084i c20997084i = (C20997084i) obj;
        return Intrinsics.areEqual(this.LIZ, c20997084i.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20997084i.LIZIZ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        UrlModel urlModel2 = this.LIZIZ;
        return iHashCode + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherUserData(picUrl=");
        sb.append(this.LIZ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20997084i(UrlModel urlModel, UrlModel urlModel2) {
        this.LIZ = urlModel;
        this.LIZIZ = urlModel2;
    }
}
