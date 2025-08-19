package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Je8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501050Je8 {
    public final String LIZ;
    public final C2226908hE LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C501050Je8)) {
            return false;
        }
        C501050Je8 c501050Je8 = (C501050Je8) obj;
        return Intrinsics.areEqual(this.LIZ, c501050Je8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c501050Je8.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2CopyImgInfo(key=");
        sb.append(this.LIZ);
        sb.append(", imgModel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C501050Je8(C2226908hE imgModel, String str) {
        Intrinsics.checkNotNullParameter(imgModel, "imgModel");
        this.LIZ = str;
        this.LIZIZ = imgModel;
    }
}
