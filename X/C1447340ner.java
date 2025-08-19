package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesource.broadcast.preview.widget.focus.ScrollerItemType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ner, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447340ner {
    public final ScrollerItemType LIZ;
    public IImageModel LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1447340ner)) {
            return false;
        }
        C1447340ner c1447340ner = (C1447340ner) obj;
        return this.LIZ == c1447340ner.LIZ && Intrinsics.areEqual(this.LIZIZ, c1447340ner.LIZIZ) && this.LIZJ == c1447340ner.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IImageModel iImageModel = this.LIZIZ;
        return ((iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollerItem(type=");
        sb.append(this.LIZ);
        sb.append(", imageModel=");
        sb.append(this.LIZIZ);
        sb.append(", placeHolder=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1447340ner(ScrollerItemType type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = null;
        this.LIZJ = i;
    }
}
