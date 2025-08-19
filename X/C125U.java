package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.125U, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C125U {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final Object LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C125U)) {
            return false;
        }
        C125U c125u = (C125U) obj;
        return Intrinsics.areEqual(this.LIZ, c125u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c125u.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c125u.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.LIZJ;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewXplayMsg(bizType=");
        sb.append(this.LIZ);
        sb.append(", msgType=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C125U(String str, String str2, Object obj) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = obj;
    }
}
