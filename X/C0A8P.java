package X;

import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A8P, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A8P {
    public final String LIZ;
    public final IOrderSingMVInfo LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A8P)) {
            return false;
        }
        C0A8P c0a8p = (C0A8P) obj;
        return Intrinsics.areEqual(this.LIZ, c0a8p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0a8p.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        IOrderSingMVInfo iOrderSingMVInfo = this.LIZIZ;
        return iHashCode + (iOrderSingMVInfo != null ? iOrderSingMVInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MvSelectedBean(tabName=");
        sb.append(this.LIZ);
        sb.append(", mvInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0A8P() {
        this(null, null);
    }

    public C0A8P(String str, IOrderSingMVInfo iOrderSingMVInfo) {
        this.LIZ = str;
        this.LIZIZ = iOrderSingMVInfo;
    }
}
