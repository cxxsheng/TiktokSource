package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.InterfaceC21102317bG;

/* loaded from: classes50.dex */
public abstract class GiftGroupItemBusinessState implements InterfaceC21102317bG {

    public static final class Idle extends GiftGroupItemBusinessState {
        public static final Idle INSTANCE = new Idle();
    }

    public static final class GroupCombo extends GiftGroupItemBusinessState {
        public final int comboCount;
        public final int position;

        public final int getComboCount() {
            return this.comboCount;
        }

        public final int getPosition() {
            return this.position;
        }

        public GroupCombo(int i, int i2) {
            this.position = i;
            this.comboCount = i2;
        }
    }
}
