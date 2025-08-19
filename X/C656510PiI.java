package X;

import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656510PiI {
    public final IOrderSingMVInfo LIZ;
    public boolean LIZIZ;
    public int LIZJ;

    public C656510PiI() {
        this(null, 0, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C656510PiI)) {
            return false;
        }
        C656510PiI c656510PiI = (C656510PiI) obj;
        return Intrinsics.areEqual(this.LIZ, c656510PiI.LIZ) && this.LIZIZ == c656510PiI.LIZIZ && this.LIZJ == c656510PiI.LIZJ;
    }

    public final int hashCode() {
        IOrderSingMVInfo iOrderSingMVInfo = this.LIZ;
        return ((((iOrderSingMVInfo == null ? 0 : iOrderSingMVInfo.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSingMvPanel(mvInfo=");
        sb.append(this.LIZ);
        sb.append(", isSelected=");
        sb.append(this.LIZIZ);
        sb.append(", playStatus=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C656510PiI(IOrderSingMVInfo iOrderSingMVInfo, int i, int i2) {
        iOrderSingMVInfo = (i2 & 1) != 0 ? null : iOrderSingMVInfo;
        i = (i2 & 4) != 0 ? 0 : i;
        this.LIZ = iOrderSingMVInfo;
        this.LIZIZ = false;
        this.LIZJ = i;
    }
}
