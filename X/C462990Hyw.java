package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hyw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462990Hyw {
    public static final /* synthetic */ int LIZJ = 0;
    public final Bitmap LIZ;
    public final String LIZIZ;

    public C462990Hyw() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C462990Hyw)) {
            return false;
        }
        C462990Hyw c462990Hyw = (C462990Hyw) obj;
        return Intrinsics.areEqual(this.LIZ, c462990Hyw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c462990Hyw.LIZIZ);
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        return ((bitmap == null ? 0 : bitmap.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedBadgeBuildConfig(bitmap=");
        sb.append(this.LIZ);
        sb.append(", redBadgeCount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C462990Hyw(Bitmap bitmap, int i) {
        bitmap = (i & 1) != 0 ? null : bitmap;
        String redBadgeCount = (i & 2) != 0 ? "" : null;
        Intrinsics.checkNotNullParameter(redBadgeCount, "redBadgeCount");
        this.LIZ = bitmap;
        this.LIZIZ = redBadgeCount;
    }
}
