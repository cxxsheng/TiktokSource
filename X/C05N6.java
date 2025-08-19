package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05N6, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05N6 {
    public final String LIZ;
    public final Uri LIZIZ;

    public C05N6() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05N6)) {
            return false;
        }
        C05N6 c05n6 = (C05N6) obj;
        return Intrinsics.areEqual(this.LIZ, c05n6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c05n6.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Uri uri = this.LIZIZ;
        return iHashCode + (uri != null ? uri.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChildData(title=");
        sb.append(this.LIZ);
        sb.append(", imageUri=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C05N6(int i) {
        this("", Uri.EMPTY);
    }

    public C05N6(String str, Uri uri) {
        this.LIZ = str;
        this.LIZIZ = uri;
    }
}
