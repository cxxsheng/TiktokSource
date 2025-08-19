package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Epu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380950Epu {
    public final StringBuilder LIZ = new StringBuilder("");

    public final void LIZ(String condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        if (this.LIZ.length() == 0) {
            StringBuilder sb = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(' ');
            sb2.append(condition);
            sb.append(StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = this.LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(" and ");
        sb4.append(condition);
        sb3.append(StringBuilderCache.release(sb4));
    }
}
