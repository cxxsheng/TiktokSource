package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.InterfaceC21102317bG;

/* loaded from: classes50.dex */
public abstract class GiftTabBusinessState implements InterfaceC21102317bG {

    public static final class Idle extends GiftTabBusinessState {
        public static final Idle INSTANCE = new Idle();
    }

    public static final class TabSelected extends GiftTabBusinessState {
        public final int position;

        public final int getPosition() {
            return this.position;
        }

        public TabSelected(int i) {
            this.position = i;
        }
    }
}
