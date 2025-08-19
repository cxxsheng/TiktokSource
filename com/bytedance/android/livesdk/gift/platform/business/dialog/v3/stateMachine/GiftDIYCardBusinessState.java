package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.InterfaceC21102317bG;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public abstract class GiftDIYCardBusinessState implements InterfaceC21102317bG {

    public static final class Idle extends GiftDIYCardBusinessState {
        public static final Idle INSTANCE = new Idle();
    }

    public static final class DIYSelected extends GiftDIYCardBusinessState {
        public final GiftDIYCardItem diyCard;
        public final long originId;
        public final int position;

        public final GiftDIYCardItem getDiyCard() {
            return this.diyCard;
        }

        public final long getOriginId() {
            return this.originId;
        }

        public final int getPosition() {
            return this.position;
        }

        public DIYSelected(GiftDIYCardItem diyCard, int i, long j) {
            Intrinsics.checkNotNullParameter(diyCard, "diyCard");
            this.diyCard = diyCard;
            this.position = i;
            this.originId = j;
        }
    }
}
