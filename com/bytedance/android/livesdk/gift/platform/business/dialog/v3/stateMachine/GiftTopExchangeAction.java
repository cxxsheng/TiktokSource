package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class GiftTopExchangeAction extends GiftUIAction {
    public final int giftPanelType;
    public final boolean hideCashExchange;
    public final boolean hideCombineExchange;

    public final int getGiftPanelType() {
        return this.giftPanelType;
    }

    public final boolean getHideCashExchange() {
        return this.hideCashExchange;
    }

    public final boolean getHideCombineExchange() {
        return this.hideCombineExchange;
    }

    public GiftTopExchangeAction() {
        this(false, false, 0);
    }

    public GiftTopExchangeAction(boolean z, boolean z2, int i) {
        super(true, "GiftTopExchangeAction");
        this.hideCombineExchange = z;
        this.hideCashExchange = z2;
        this.giftPanelType = i;
    }
}
