package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185721AZj {
    public final C2310931FQy LIZ;
    public final Bitmap LIZIZ;
    public final Bitmap LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2185721AZj)) {
            return false;
        }
        C2185721AZj c2185721AZj = (C2185721AZj) obj;
        return Intrinsics.areEqual(this.LIZ, c2185721AZj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2185721AZj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2185721AZj.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Bitmap bitmap = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.LIZJ;
        return iHashCode2 + (bitmap2 != null ? bitmap2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalPopupSettingWrapper(setting=");
        sb.append(this.LIZ);
        sb.append(", backgroundBitmap=");
        sb.append(this.LIZIZ);
        sb.append(", primaryBtnBitmap=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2185721AZj(C2310931FQy setting, Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        this.LIZ = setting;
        this.LIZIZ = bitmap;
        this.LIZJ = bitmap2;
    }
}
