package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OsI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637230OsI {
    public final Bitmap LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C637230OsI)) {
            return false;
        }
        C637230OsI c637230OsI = (C637230OsI) obj;
        return Intrinsics.areEqual(this.LIZ, c637230OsI.LIZ) && this.LIZIZ == c637230OsI.LIZIZ && this.LIZJ == c637230OsI.LIZJ;
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        return ((((bitmap == null ? 0 : bitmap.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EyeRemindFrameBean(bitmap=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C637230OsI(Bitmap bitmap, int i, int i2) {
        this.LIZ = bitmap;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
