package X;

import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961760b1f {
    public final String LIZ;
    public final Text LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961760b1f)) {
            return false;
        }
        C961760b1f c961760b1f = (C961760b1f) obj;
        return Intrinsics.areEqual(this.LIZ, c961760b1f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c961760b1f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c961760b1f.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Text text = this.LIZIZ;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioCommentInfo(content=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", rtfContent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961760b1f(String str, Text text, String str2) {
        this.LIZ = str;
        this.LIZIZ = text;
        this.LIZJ = str2;
    }
}
