package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318960CVn {
    public final Integer LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318960CVn)) {
            return false;
        }
        C318960CVn c318960CVn = (C318960CVn) obj;
        return Intrinsics.areEqual(this.LIZ, c318960CVn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c318960CVn.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoStickerDownloadInfo(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318960CVn() {
        this(null, null);
    }

    public C318960CVn(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
