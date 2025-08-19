package com.bytedance.android.livesdk.gift.event;

import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GestureGiftGuideEvent {
    public final boolean LIZ;
    public final String LIZIZ;
    public final ILiteGiftProtocol LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GestureGiftGuideEvent)) {
            return false;
        }
        GestureGiftGuideEvent gestureGiftGuideEvent = (GestureGiftGuideEvent) obj;
        return this.LIZ == gestureGiftGuideEvent.LIZ && Intrinsics.areEqual(this.LIZIZ, gestureGiftGuideEvent.LIZIZ) && Intrinsics.areEqual(this.LIZJ, gestureGiftGuideEvent.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        ILiteGiftProtocol iLiteGiftProtocol = this.LIZJ;
        return iHashCode + (iLiteGiftProtocol == null ? 0 : iLiteGiftProtocol.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GestureGiftGuideEvent(show=");
        sb.append(this.LIZ);
        sb.append(", guideSchema=");
        sb.append(this.LIZIZ);
        sb.append(", gift=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ILiteGiftProtocol getGift() {
        return this.LIZJ;
    }

    public GestureGiftGuideEvent(boolean z, String guideSchema, ILiteGiftProtocol iLiteGiftProtocol) {
        Intrinsics.checkNotNullParameter(guideSchema, "guideSchema");
        this.LIZ = z;
        this.LIZIZ = guideSchema;
        this.LIZJ = iLiteGiftProtocol;
    }
}
