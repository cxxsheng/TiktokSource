package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E4F, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E4F {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final WeakReference<View> LIZLLL;

    public C0E4F() {
        this(null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0E4F)) {
            return false;
        }
        C0E4F c0e4f = (C0E4F) obj;
        return Intrinsics.areEqual(this.LIZ, c0e4f.LIZ) && this.LIZIZ == c0e4f.LIZIZ && this.LIZJ == c0e4f.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0e4f.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        WeakReference<View> weakReference = this.LIZLLL;
        return iHashCode + (weakReference != null ? weakReference.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmallImageReportInfo(sceneTag=");
        sb.append(this.LIZ);
        sb.append(", imageWidth=");
        sb.append(this.LIZIZ);
        sb.append(", imageHeight=");
        sb.append(this.LIZJ);
        sb.append(", view=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0E4F(String str, WeakReference weakReference, int i) {
        str = (i & 1) != 0 ? null : str;
        weakReference = (i & 8) != 0 ? null : weakReference;
        this.LIZ = str;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = weakReference;
    }
}
