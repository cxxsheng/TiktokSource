package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b16, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961410b16 {
    public final String LIZ;
    public final boolean LIZIZ = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961410b16)) {
            return false;
        }
        C961410b16 c961410b16 = (C961410b16) obj;
        return Intrinsics.areEqual(this.LIZ, c961410b16.LIZ) && this.LIZIZ == c961410b16.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostScriptPannelUIData(text=");
        sb.append(this.LIZ);
        sb.append(", markTimeChecked=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961410b16(String str) {
        this.LIZ = str;
    }
}
