package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855020XZh {
    public final UrlModel LIZ;
    public final File LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C855020XZh)) {
            return false;
        }
        C855020XZh c855020XZh = (C855020XZh) obj;
        return Intrinsics.areEqual(this.LIZ, c855020XZh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c855020XZh.LIZIZ) && this.LIZJ == c855020XZh.LIZJ && this.LIZLLL == c855020XZh.LIZLLL;
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        File file = this.LIZIZ;
        return ((((iHashCode + (file != null ? file.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreeColumnPreviewItem(cover=");
        sb.append(this.LIZ);
        sb.append(", file=");
        sb.append(this.LIZIZ);
        sb.append(", isTop=");
        sb.append(this.LIZJ);
        sb.append(", showShadow=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C855020XZh(UrlModel urlModel, File file, boolean z, boolean z2) {
        this.LIZ = urlModel;
        this.LIZIZ = file;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
