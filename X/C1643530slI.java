package X;

import com.bytedance.android.livesdk.gift.model.IGiftTip;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0slI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643530slI {
    public final IGiftTip LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1643530slI) && Intrinsics.areEqual(this.LIZ, ((C1643530slI) obj).LIZ);
    }

    public final int hashCode() {
        IGiftTip iGiftTip = this.LIZ;
        if (iGiftTip == null) {
            return 0;
        }
        return iGiftTip.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftStructInfo(giftTip=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1643530slI() {
        this(null);
    }

    public C1643530slI(IGiftTip iGiftTip) {
        this.LIZ = iGiftTip;
    }
}
