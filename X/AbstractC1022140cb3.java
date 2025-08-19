package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1022140cb3 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.LIZ);
        if (this.LIZIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" - ");
            sb2.append(this.LIZIZ);
            sb.append(StringBuilderCache.release(sb2));
        }
        if (this.LIZJ != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" - ");
            sb3.append(this.LIZJ);
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public AbstractC1022140cb3(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
