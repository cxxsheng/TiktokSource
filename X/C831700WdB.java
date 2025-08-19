package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831700WdB {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C831700WdB)) {
            return false;
        }
        C831700WdB c831700WdB = (C831700WdB) obj;
        return Intrinsics.areEqual(this.LIZ, c831700WdB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c831700WdB.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntroGameInfo(name=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C831700WdB(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
