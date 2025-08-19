package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640330sg8 {
    public final String LIZ;
    public final ILiteGiftProtocol LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1640330sg8)) {
            return false;
        }
        C1640330sg8 c1640330sg8 = (C1640330sg8) obj;
        return Intrinsics.areEqual(this.LIZ, c1640330sg8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1640330sg8.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ILiteGiftProtocol iLiteGiftProtocol = this.LIZIZ;
        return iHashCode + (iLiteGiftProtocol == null ? 0 : iLiteGiftProtocol.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CurrentGiftEffect(type=");
        sb.append(this.LIZ);
        sb.append(", gift=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1640330sg8(String type, IGift iGift) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = iGift;
    }
}
