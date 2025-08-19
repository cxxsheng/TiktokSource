package com.bytedance.android.livesdk.gift.platform.business.normal.utils;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;

/* loaded from: classes27.dex */
public final class GiftImageFormat {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(149));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(150));

    public static IImageModel LIZ(GiftTrayInfo giftTrayInfo) {
        if (giftTrayInfo == null) {
            return null;
        }
        if (((Boolean) LIZ.getValue()).booleanValue() && giftTrayInfo.getTrayBaseWebpImg() != null) {
            return giftTrayInfo.getTrayBaseWebpImg();
        }
        return giftTrayInfo.getTrayBaseImg();
    }
}
