package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08bK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2190308bK {
    public final Context LIZ;
    public final Bitmap LIZIZ;
    public final List<Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2190308bK)) {
            return false;
        }
        C2190308bK c2190308bK = (C2190308bK) obj;
        return Intrinsics.areEqual(this.LIZ, c2190308bK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2190308bK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2190308bK.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        List<Integer> list = this.LIZJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuildConfig(context=");
        sb.append(this.LIZ);
        sb.append(", bitmap=");
        sb.append(this.LIZIZ);
        sb.append(", margin=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2190308bK(Context context, Bitmap bitmap, List<Integer> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ = context;
        this.LIZIZ = bitmap;
        this.LIZJ = list;
    }
}
