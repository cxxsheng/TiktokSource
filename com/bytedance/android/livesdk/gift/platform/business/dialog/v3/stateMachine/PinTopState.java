package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes27.dex */
public final class PinTopState {
    public static final Companion Companion = new Companion();
    public static final PinTopState DEFAULT_PIN_TOP_STATE = new PinTopState(0, false, false);
    public final boolean disableSwitchToPinTop;
    public final boolean isSwitching;
    public final int pinStrategy;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.pinStrategy), Boolean.valueOf(this.disableSwitchToPinTop), Boolean.valueOf(this.isSwitching)};
    }

    public final PinTopState copy(int i, boolean z, boolean z2) {
        return new PinTopState(i, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PinTopState) {
            return CheckNpe.checkEqual(((PinTopState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PinTopState:%s,%s,%s", getObjects());
    }

    /* loaded from: classes39.dex */
    public static final class Companion {
        public final PinTopState getDEFAULT_PIN_TOP_STATE() {
            return PinTopState.DEFAULT_PIN_TOP_STATE;
        }
    }

    public final boolean getDisableSwitchToPinTop() {
        return this.disableSwitchToPinTop;
    }

    public final int getPinStrategy() {
        return this.pinStrategy;
    }

    public final boolean isSwitching() {
        return this.isSwitching;
    }

    public PinTopState(int i, boolean z, boolean z2) {
        this.pinStrategy = i;
        this.disableSwitchToPinTop = z;
        this.isSwitching = z2;
    }
}
