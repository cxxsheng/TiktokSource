package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fmt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404560Fmt {
    public final ArrayList<Long> LIZ;
    public final List<String> LIZIZ;
    public final List<Bitmap> LIZJ;
    public final List<Float> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404560Fmt)) {
            return false;
        }
        C404560Fmt c404560Fmt = (C404560Fmt) obj;
        return Intrinsics.areEqual(this.LIZ, c404560Fmt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404560Fmt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404560Fmt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404560Fmt.LIZLLL);
    }

    public final int hashCode() {
        ArrayList<Long> arrayList = this.LIZ;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Bitmap> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Float> list3 = this.LIZLLL;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetFramesComponentResult(timeStamps=");
        sb.append(this.LIZ);
        sb.append(", bitmapPathList=");
        sb.append(this.LIZIZ);
        sb.append(", bitmapList=");
        sb.append(this.LIZJ);
        sb.append(", scoreList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C404560Fmt() {
        this(null, null, null, null);
    }

    public C404560Fmt(ArrayList<Long> arrayList, List<String> list, List<Bitmap> list2, List<Float> list3) {
        this.LIZ = arrayList;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
    }
}
