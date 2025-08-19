package X;

import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18N5, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18N5 {
    public final String LIZ;
    public final LogLevel LIZIZ;
    public final Throwable LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18N5)) {
            return false;
        }
        C18N5 c18n5 = (C18N5) obj;
        return Intrinsics.areEqual(this.LIZ, c18n5.LIZ) && this.LIZIZ == c18n5.LIZIZ && Intrinsics.areEqual(this.LIZJ, c18n5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c18n5.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Throwable th = this.LIZJ;
        int iHashCode2 = (iHashCode + (th == null ? 0 : th.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseLogModel(tag=");
        sb.append(this.LIZ);
        sb.append(", level=");
        sb.append(this.LIZIZ);
        sb.append(", throwable=");
        sb.append(this.LIZJ);
        sb.append(", msg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18N5(String tag, LogLevel level, Throwable th, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(level, "level");
        this.LIZ = tag;
        this.LIZIZ = level;
        this.LIZJ = th;
        this.LIZLLL = str;
    }

    public /* synthetic */ C18N5(String str, LogLevel logLevel, Throwable th, String str2, int i) {
        this(str, logLevel, (i & 4) != 0 ? null : th, (i & 8) != 0 ? null : str2);
    }
}
