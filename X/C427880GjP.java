package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427880GjP {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final Bitmap LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C427880GjP)) {
            return false;
        }
        C427880GjP c427880GjP = (C427880GjP) obj;
        return Intrinsics.areEqual(this.LIZ, c427880GjP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c427880GjP.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Bitmap bitmap = this.LIZIZ;
        return iHashCode + (bitmap != null ? bitmap.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCoverLoadResult(coverPath=");
        sb.append(this.LIZ);
        sb.append(", bitmap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C427880GjP(Bitmap bitmap, String str) {
        this.LIZ = str;
        this.LIZIZ = bitmap;
    }
}
