package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes50.dex */
public final class CardStatus {
    public static final CardStatus INSTANCE = new CardStatus();
    public static final int LOCK = 1;
    public static final int UNLOCK = 0;

    public final int getLOCK() {
        return LOCK;
    }

    public final int getUNLOCK() {
        return UNLOCK;
    }
}
