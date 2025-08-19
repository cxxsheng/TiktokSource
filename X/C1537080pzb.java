package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537080pzb {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LatchLogModel(level='");
        sb.append(this.LIZIZ);
        sb.append("', tag='");
        sb.append(this.LIZJ);
        sb.append("', message='");
        sb.append(this.LIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1537080pzb(String str, int i, int i2) {
        String str2;
        i = (i2 & 2) != 0 ? 1 : i;
        if ((i2 & 4) != 0) {
            str2 = "Internal";
        } else {
            str2 = null;
        }
        this(str, i, str2);
    }

    public C1537080pzb(String message, int i, String tag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = message;
        this.LIZIZ = i;
        this.LIZJ = tag;
    }
}
