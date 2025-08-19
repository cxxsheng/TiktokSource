package com.bytedance.android.livesdk.gift.lynxbanner;

import X.AbstractC1642150sj4;
import X.C1642210sjA;
import X.C1642230sjC;
import android.content.Context;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.NewLynxGiftBannerView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LynxBannerGiftPlugin extends AbsBannerGiftPlugin {
    @Override // com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin, X.AbstractC1642130sj2, X.InterfaceC1642450sjY
    public final C1642230sjC<Boolean> LJIIJJI() {
        return new C1642230sjC<>(this.g, new ALambdaS969S0100000_32(this, 16));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin
    public final boolean LJJ(IGift gift) {
        boolean z;
        Intrinsics.checkNotNullParameter(gift, "gift");
        String bannerScheme = gift.getBannerScheme();
        if (bannerScheme != null && bannerScheme.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxBannerGiftPlugin(Context context, DataCenter dataCenter) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin
    public final AbstractC1642150sj4 LJJIFFI(Context context, DataCenter dataCenter) {
        IGift iGift;
        String bannerScheme;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (context != null && (iGift = this.e) != null && (bannerScheme = iGift.getBannerScheme()) != null && bannerScheme.length() != 0) {
            if (C1642210sjA.LIZ == null) {
                C1642210sjA.LIZ = new NewLynxGiftBannerView(context, dataCenter);
            }
            NewLynxGiftBannerView newLynxGiftBannerView = C1642210sjA.LIZ;
            Intrinsics.checkNotNull(newLynxGiftBannerView);
            return newLynxGiftBannerView;
        }
        return super.LJJIFFI(context, dataCenter);
    }
}
