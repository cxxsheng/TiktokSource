package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910510Zh0 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C910510Zh0)) {
            return false;
        }
        C910510Zh0 c910510Zh0 = (C910510Zh0) obj;
        return Intrinsics.areEqual(this.LIZ, c910510Zh0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c910510Zh0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c910510Zh0.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareFissionFeedShareDoneRequestParams(inviteToken=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(", videoAuthorUid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C910510Zh0() {
        this(null, null, null);
    }

    public C910510Zh0(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
