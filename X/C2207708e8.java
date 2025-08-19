package X;

import android.text.style.ClickableSpan;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08e8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2207708e8 {
    public final String LIZ;
    public final int LIZIZ;
    public final ClickableSpan LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2207708e8)) {
            return false;
        }
        C2207708e8 c2207708e8 = (C2207708e8) obj;
        return Intrinsics.areEqual(this.LIZ, c2207708e8.LIZ) && this.LIZIZ == c2207708e8.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2207708e8.LIZJ) && this.LIZLLL == c2207708e8.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        ClickableSpan clickableSpan = this.LIZJ;
        return ((iHashCode + (clickableSpan == null ? 0 : clickableSpan.hashCode())) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSpanItem(content=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", click=");
        sb.append(this.LIZJ);
        sb.append(", font=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2207708e8(String content, int i, ClickableSpan clickableSpan, int i2) {
        int i3;
        clickableSpan = (i2 & 4) != 0 ? null : clickableSpan;
        if ((i2 & 8) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = i;
        this.LIZJ = clickableSpan;
        this.LIZLLL = i3;
    }
}
