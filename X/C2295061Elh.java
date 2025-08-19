package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Elh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295061Elh {
    public final String LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2295061Elh)) {
            return false;
        }
        C2295061Elh c2295061Elh = (C2295061Elh) obj;
        return Intrinsics.areEqual(this.LIZ, c2295061Elh.LIZ) && this.LIZIZ == c2295061Elh.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CropProcessResult(filePath=");
        sb.append(this.LIZ);
        sb.append(", errorMsgId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2295061Elh(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
