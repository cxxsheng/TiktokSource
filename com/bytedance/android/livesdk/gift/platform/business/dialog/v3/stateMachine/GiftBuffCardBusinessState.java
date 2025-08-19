package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.InterfaceC21102317bG;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public abstract class GiftBuffCardBusinessState implements InterfaceC21102317bG {

    public static final class Idle extends GiftBuffCardBusinessState {
        public static final Idle INSTANCE = new Idle();
    }

    public static final class BuffSelected extends GiftBuffCardBusinessState {
        public final GiftBuffCardItem buffCard;
        public final int position;

        public final GiftBuffCardItem getBuffCard() {
            return this.buffCard;
        }

        public final int getPosition() {
            return this.position;
        }

        public BuffSelected(GiftBuffCardItem buffCard, int i) {
            Intrinsics.checkNotNullParameter(buffCard, "buffCard");
            this.buffCard = buffCard;
            this.position = i;
        }
    }
}
