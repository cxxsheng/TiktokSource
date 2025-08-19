package X;

import android.graphics.Bitmap;
import android.widget.PopupWindow;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06pM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1767706pM {
    public final Bitmap LIZ;
    public final PopupWindow LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1767706pM)) {
            return false;
        }
        C1767706pM c1767706pM = (C1767706pM) obj;
        return Intrinsics.areEqual(this.LIZ, c1767706pM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1767706pM.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        PopupWindow popupWindow = this.LIZIZ;
        return iHashCode + (popupWindow == null ? 0 : popupWindow.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogInfo(bitmap=");
        sb.append(this.LIZ);
        sb.append(", dialog=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1767706pM(Bitmap bitmap, PopupWindow popupWindow) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ = bitmap;
        this.LIZIZ = popupWindow;
    }
}
