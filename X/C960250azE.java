package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960250azE {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960250azE)) {
            return false;
        }
        C960250azE c960250azE = (C960250azE) obj;
        return Intrinsics.areEqual(this.LIZ, c960250azE.LIZ) && this.LIZIZ == c960250azE.LIZIZ && this.LIZJ == c960250azE.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiCloneSwitchEvent(groupId=");
        sb.append(this.LIZ);
        sb.append(", on=");
        sb.append(this.LIZIZ);
        sb.append(", pageHashcode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C960250azE(String str, boolean z, int i) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
