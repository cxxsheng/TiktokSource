package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554590qRq {
    public final Function0<Unit> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public C1554590qRq() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554590qRq)) {
            return false;
        }
        C1554590qRq c1554590qRq = (C1554590qRq) obj;
        return Intrinsics.areEqual(this.LIZ, c1554590qRq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554590qRq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1554590qRq.LIZJ) && this.LIZLLL == c1554590qRq.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        Function0<Unit> function0 = this.LIZ;
        int iHashCode = (function0 == null ? 0 : function0.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.LIZLLL;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode3 + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WechatData(fallbackFun=");
        sb.append(this.LIZ);
        sb.append(", userName=");
        sb.append((Object) this.LIZIZ);
        sb.append(", path=");
        sb.append((Object) this.LIZJ);
        sb.append(", forbiddenJump=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1554590qRq(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = false;
    }
}
