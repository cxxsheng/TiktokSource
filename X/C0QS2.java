package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QS2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QS2 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Drawable LIZJ;
    public final C0QS1 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QS2)) {
            return false;
        }
        C0QS2 c0qs2 = (C0QS2) obj;
        return Intrinsics.areEqual(this.LIZ, c0qs2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0qs2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0qs2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0qs2.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Drawable drawable = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        C0QS1 c0qs1 = this.LIZLLL;
        return iHashCode3 + (c0qs1 != null ? c0qs1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSpeechActionMenuItem(text=");
        sb.append(this.LIZ);
        sb.append(", icRes=");
        sb.append(this.LIZIZ);
        sb.append(", icDrawable=");
        sb.append(this.LIZJ);
        sb.append(", eventCallback=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0QS2(String text, Integer num, C0QS1 c0qs1) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = num;
        this.LIZJ = null;
        this.LIZLLL = c0qs1;
    }
}
