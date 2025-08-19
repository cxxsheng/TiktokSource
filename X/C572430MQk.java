package X;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.picker.rips.list.decoration.SectionPickerDecoration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572430MQk {
    public final RecyclerView.ItemDecoration LIZ;
    public final Drawable LIZIZ;
    public final RectF LIZJ;

    public C572430MQk() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C572430MQk)) {
            return false;
        }
        C572430MQk c572430MQk = (C572430MQk) obj;
        return Intrinsics.areEqual(this.LIZ, c572430MQk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c572430MQk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c572430MQk.LIZJ);
    }

    public final int hashCode() {
        RecyclerView.ItemDecoration itemDecoration = this.LIZ;
        int iHashCode = (itemDecoration == null ? 0 : itemDecoration.hashCode()) * 31;
        Drawable drawable = this.LIZIZ;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        RectF rectF = this.LIZJ;
        return iHashCode2 + (rectF != null ? rectF.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PickerPageStyleParams(itemDecoration=");
        sb.append(this.LIZ);
        sb.append(", bgDrawable=");
        sb.append(this.LIZIZ);
        sb.append(", marginRectF=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C572430MQk(SectionPickerDecoration sectionPickerDecoration, Drawable drawable, RectF rectF, int i) {
        sectionPickerDecoration = (i & 1) != 0 ? null : sectionPickerDecoration;
        drawable = (i & 2) != 0 ? null : drawable;
        rectF = (i & 4) != 0 ? null : rectF;
        this.LIZ = sectionPickerDecoration;
        this.LIZIZ = drawable;
        this.LIZJ = rectF;
    }
}
