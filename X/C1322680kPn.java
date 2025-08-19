package X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322680kPn {
    public final Drawable LIZ;
    public final Uri LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1322680kPn)) {
            return false;
        }
        C1322680kPn c1322680kPn = (C1322680kPn) obj;
        return Intrinsics.areEqual(this.LIZ, c1322680kPn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1322680kPn.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Uri uri = this.LIZIZ;
        return iHashCode + (uri == null ? 0 : uri.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Style4BackgroundModel(contentBgDrawable=");
        sb.append(this.LIZ);
        sb.append(", imageBgUri=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1322680kPn(Drawable contentBgDrawable, Uri uri) {
        Intrinsics.checkNotNullParameter(contentBgDrawable, "contentBgDrawable");
        this.LIZ = contentBgDrawable;
        this.LIZIZ = uri;
    }
}
