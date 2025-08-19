package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963380b4H {
    public final String LIZ;
    public final int LIZIZ;
    public final Drawable LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963380b4H)) {
            return false;
        }
        C963380b4H c963380b4H = (C963380b4H) obj;
        return Intrinsics.areEqual(this.LIZ, c963380b4H.LIZ) && this.LIZIZ == c963380b4H.LIZIZ && Intrinsics.areEqual(this.LIZJ, c963380b4H.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c963380b4H.LIZLLL) && Intrinsics.areEqual(this.LJ, c963380b4H.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        Drawable drawable = this.LIZJ;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FastCommentEmojiEvent(groupId=");
        sb.append(this.LIZ);
        sb.append(", posiont=");
        sb.append(this.LIZIZ);
        sb.append(", emojiDrawable=");
        sb.append(this.LIZJ);
        sb.append(", emojiContent=");
        sb.append(this.LIZLLL);
        sb.append(", emojiName=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963380b4H(String str, int i, Drawable drawable, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = drawable;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
