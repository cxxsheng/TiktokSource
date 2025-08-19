package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Jp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1375005Jp {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Drawable LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1375005Jp)) {
            return false;
        }
        C1375005Jp c1375005Jp = (C1375005Jp) obj;
        return this.LIZ == c1375005Jp.LIZ && Intrinsics.areEqual(this.LIZIZ, c1375005Jp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1375005Jp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1375005Jp.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Drawable drawable = this.LIZLLL;
        return iHashCode + (drawable == null ? 0 : drawable.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishBtnParams(icon=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", contentDescription=");
        sb.append(this.LIZJ);
        sb.append(", background=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1375005Jp(int i, String title, String contentDescription) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.LIZ = i;
        this.LIZIZ = title;
        this.LIZJ = contentDescription;
        this.LIZLLL = null;
    }
}
