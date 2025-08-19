package com.bytedance.android.ec.common.api.abilities;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BuyNowUnKnowInfo {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BuyNowUnKnowInfo)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final String getBaseVerifiedCategory() {
        return null;
    }

    public final String getCardStatus() {
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    public final String isAuthenticInsure() {
        return null;
    }

    public final String isReplay() {
        return null;
    }

    public final String isWithVideo() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyNowUnKnowInfo(baseVerifiedCategory=");
        sb.append((String) null);
        sb.append(", isReplay=");
        sb.append((String) null);
        sb.append(", cardStatus=");
        sb.append((String) null);
        sb.append(", isWithVideo=");
        sb.append((String) null);
        sb.append(", isAuthenticInsure=");
        sb.append((String) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
