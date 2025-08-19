package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17w9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21231817w9 {
    public static final C21232417wF LIZ(IGift iGift) {
        Intrinsics.checkNotNullParameter(iGift, "<this>");
        return new C21232417wF(iGift.getId(), iGift.getPrimaryEffectId(), iGift.getName(), iGift.getDiamondCount(), iGift.getImage());
    }
}
