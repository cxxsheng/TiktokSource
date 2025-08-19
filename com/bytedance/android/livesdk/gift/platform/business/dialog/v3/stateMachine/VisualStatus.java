package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes50.dex */
public final class VisualStatus {
    public static final int IDLE = 0;
    public static final VisualStatus INSTANCE = new VisualStatus();
    public static final int LOCK = 1;
    public static final int DISABLE = 2;
    public static final int BAN = 4;
    public static final int LOCK_NORMAL = 8;

    public final int getBAN() {
        return BAN;
    }

    public final int getDISABLE() {
        return DISABLE;
    }

    public final int getIDLE() {
        return IDLE;
    }

    public final int getLOCK() {
        return LOCK;
    }

    public final int getLOCK_NORMAL() {
        return LOCK_NORMAL;
    }
}
