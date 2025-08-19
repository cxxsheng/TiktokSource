package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.C07VH;
import X.C1651840syh;
import X.C1651970syu;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListRepository;
import kotlin.Unit;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftDefaultLocationInfoDataStore implements C07VH {
    public final LocateGiftInfo a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public GiftDefaultLocationInfoDataStore(LocateGiftInfo locationGiftInfo, GiftListRepository giftListRepository) {
        Intrinsics.checkNotNullParameter(locationGiftInfo, "locationGiftInfo");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        new C1651840syh(locationGiftInfo, (GiftDefaultLocationInfoDataStore$defaultSelectHelper$1) new Function8<C1651970syu<GiftVerticalState>, GiftVerticalState, Integer, Integer, Integer, Integer, String, Boolean, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDefaultLocationInfoDataStore$defaultSelectHelper$1
            @Override // kotlin.jvm.functions.Function8
            public /* bridge */ /* synthetic */ Unit invoke(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, Integer num, Integer num2, Integer num3, Integer num4, String str, Boolean bool) {
                C1651970syu<GiftVerticalState> GiftDefaultSelectHelper = c1651970syu;
                GiftVerticalState state = giftVerticalState;
                num.intValue();
                num2.intValue();
                num3.intValue();
                num4.intValue();
                String source = str;
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(GiftDefaultSelectHelper, "$this$GiftDefaultSelectHelper");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(source, "source");
                return Unit.INSTANCE;
            }
        });
        this.a = C1651840syh.LIZIZ(locationGiftInfo, giftListRepository.e);
    }
}
