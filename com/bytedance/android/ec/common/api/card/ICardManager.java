package com.bytedance.android.ec.common.api.card;

/* loaded from: classes48.dex */
public interface ICardManager {
    void release();

    void requestHide(CardType cardType, Runnable runnable);

    void requestShow(RequestCardParams requestCardParams);
}
