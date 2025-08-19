package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.model.interact.OrderSingItemAction;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CIO, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CIO {
    public final String LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final IBaseUser LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CIO)) {
            return false;
        }
        C0CIO c0cio = (C0CIO) obj;
        return Intrinsics.areEqual(this.LIZ, c0cio.LIZ) && this.LIZIZ == c0cio.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0cio.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cio.LIZLLL) && Intrinsics.areEqual(this.LJ, c0cio.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        IBaseUser iBaseUser = this.LJ;
        return iHashCode3 + (iBaseUser != null ? iBaseUser.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("userId:");
        sb.append(this.LIZ);
        sb.append(",gold:");
        sb.append(this.LIZIZ);
        sb.append(",action:");
        sb.append(this.LIZJ);
        sb.append(",increase:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C0CIO(String str, int i, Integer num, Integer num2, IBaseUser iBaseUser, int i2) {
        num = (i2 & 4) != 0 ? Integer.valueOf(OrderSingItemAction.ORDER_SING_ACTION_UNKNOWN.getValue()) : num;
        num2 = (i2 & 8) != 0 ? 0 : num2;
        iBaseUser = (i2 & 16) != 0 ? null : iBaseUser;
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = iBaseUser;
    }
}
