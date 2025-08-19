package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RefreshGiftExtra extends GiftRepoAction {

    @TraceExclude
    public final List<Long> giftIds;
    public final boolean needMarketingAnim;

    public final List<Long> getGiftIds() {
        return this.giftIds;
    }

    public final boolean getNeedMarketingAnim() {
        return this.needMarketingAnim;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshGiftExtra(List<Long> giftIds, boolean z) {
        super("RefreshGiftExtra");
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        this.giftIds = giftIds;
        this.needMarketingAnim = z;
    }
}
