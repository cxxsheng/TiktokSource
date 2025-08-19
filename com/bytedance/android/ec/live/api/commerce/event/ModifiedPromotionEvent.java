package com.bytedance.android.ec.live.api.commerce.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class ModifiedPromotionEvent {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ModifiedPromotionEvent) {
            return CheckNpe.checkEqual(((ModifiedPromotionEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ModifiedPromotionEvent:%s", LIZ());
    }

    public final int getNum() {
        return this.LIZ;
    }

    public ModifiedPromotionEvent() {
        this(0);
    }

    public ModifiedPromotionEvent(int i) {
        this.LIZ = i;
    }
}
