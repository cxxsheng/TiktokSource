package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969720bEV {
    public static final C969720bEV LIZLLL = new C969720bEV(0);
    public final String LIZ;
    public final List<C346901Ge> LIZIZ;
    public final int LIZJ;

    public C969720bEV() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969720bEV)) {
            return false;
        }
        C969720bEV c969720bEV = (C969720bEV) obj;
        return Intrinsics.areEqual(this.LIZ, c969720bEV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969720bEV.LIZIZ) && this.LIZJ == c969720bEV.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C346901Ge> list = this.LIZIZ;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CurrentSendTogetherInfo(sendTogetherId=");
        sb.append(this.LIZ);
        sb.append(", slotList=");
        sb.append(this.LIZIZ);
        sb.append(", currentCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C969720bEV(int i) {
        this(null, null, 0);
    }

    public C969720bEV(String str, List<C346901Ge> list, int i) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = i;
    }
}
