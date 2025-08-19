package X;

import android.text.TextPaint;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577590r2w {
    public final String LIZ;
    public final TextPaint LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1577590r2w)) {
            return false;
        }
        C1577590r2w c1577590r2w = (C1577590r2w) obj;
        return Intrinsics.areEqual(this.LIZ, c1577590r2w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1577590r2w.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextPaint textPaint = this.LIZIZ;
        return iHashCode + (textPaint != null ? textPaint.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAIMarkdownLynxExtraBundle(content=");
        sb.append(this.LIZ);
        sb.append(", paint=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1577590r2w(TextPaint textPaint, String str) {
        this.LIZ = str;
        this.LIZIZ = textPaint;
    }
}
