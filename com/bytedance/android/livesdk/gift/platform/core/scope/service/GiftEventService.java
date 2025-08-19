package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C1139804Rd;
import X.C1480090oVg;
import X.C1639700sf7;
import X.C1644670sn8;
import X.C1647600srr;
import X.C1649330sue;
import X.C2080307yg;
import X.InterfaceC1162704Zy;
import X.InterfaceC1642330sjM;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.chatroom.event.WannaSendGiftEvent;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftEventService implements C07VH {
    public final GiftReceiverRepoService a;
    public final C1647600srr b;
    public final DataCenter c;
    public final InterfaceC1642330sjM d;
    public final CompositeDisposable e;
    public boolean f;
    public final NextLiveData<C1639700sf7> g;

    public final void onEvent(C2080307yg c2080307yg) {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.e.dispose();
    }

    @Override // X.C07VH
    public final void onStart() {
        LIZIZ(WannaSendGiftEvent.class);
        LIZIZ(C1480090oVg.class);
        LIZIZ(C2080307yg.class);
        LIZIZ(C1139804Rd.class);
    }

    public final void onEvent(C1139804Rd c1139804Rd) {
        int i = c1139804Rd.LIZIZ;
        if (i == 3) {
            this.f = true;
        } else {
            if (i != 4) {
                return;
            }
            this.f = false;
        }
    }

    public final <T> void LIZIZ(Class<T> cls) {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(cls).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 422), 229)), this.e);
    }

    public final void onEvent(C1480090oVg c1480090oVg) {
        int i = c1480090oVg.LIZ;
        if (i == 2) {
            if (c1480090oVg.LIZIZ == 1) {
                C1649330sue.LJJIIZI(true);
                return;
            }
        } else if (i != 2) {
            return;
        }
        if (c1480090oVg.LIZIZ != 2) {
            return;
        }
        C1649330sue.LJJIIZI(false);
    }

    public final void onEvent(C1639700sf7 c1639700sf7) {
        if (c1639700sf7 == null) {
            return;
        }
        this.g.setValue(c1639700sf7);
    }

    public final IBaseUser LIZ(String str) {
        String idString;
        IBaseUser owner = null;
        if (str == null) {
            return null;
        }
        IBaseUser owner2 = this.d.k6().getOwner();
        if (owner2 != null && (idString = owner2.getIdString()) != null && Intrinsics.areEqual(idString, str)) {
            owner = this.d.k6().getOwner();
        }
        for (IBaseUser iBaseUser : this.a.LJII().LIZ) {
            if (Intrinsics.areEqual(iBaseUser.getIdString(), str)) {
                return iBaseUser;
            }
        }
        return owner;
    }

    public final void onEvent(WannaSendGiftEvent wannaSendGiftEvent) {
        IBaseUser user;
        GiftContext giftContextLIZIZ;
        InterfaceC1162704Zy<Bundle> interfaceC1162704ZyNl1;
        Bundle giftLogExtra = wannaSendGiftEvent.getGiftLogExtra();
        if (giftLogExtra != null && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1162704ZyNl1 = giftContextLIZIZ.nl1()) != null) {
            interfaceC1162704ZyNl1.setValue(giftLogExtra);
        }
        if (wannaSendGiftEvent.isPreferUseUserId()) {
            user = LIZ(wannaSendGiftEvent.getUserId());
            if (user == null) {
                user = wannaSendGiftEvent.getUser();
            }
        } else {
            user = wannaSendGiftEvent.getUser();
            if (user == null) {
                user = LIZ(wannaSendGiftEvent.getUserId());
            }
        }
        C1647600srr c1647600srr = this.b;
        LocateGiftInfo locateGiftInfo = wannaSendGiftEvent.getLocateGiftInfo();
        Intrinsics.checkNotNullExpressionValue(locateGiftInfo, "getLocateGiftInfo(...)");
        c1647600srr.LIZLLL(user, locateGiftInfo, wannaSendGiftEvent.getGroupId(), wannaSendGiftEvent.getGiftLogExtra(), wannaSendGiftEvent);
        this.c.lambda$put$1("data_gift_send_extra", wannaSendGiftEvent.getGiftSendExtra());
    }

    public GiftEventService(GiftReceiverRepoService receiverRepoService, C1647600srr openDialogService, Context context, DataCenter dataCenter, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(receiverRepoService, "receiverRepoService");
        Intrinsics.checkNotNullParameter(openDialogService, "openDialogService");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = receiverRepoService;
        this.b = openDialogService;
        this.c = dataCenter;
        this.d = roomDataService;
        this.e = new CompositeDisposable();
        this.g = new NextLiveData<>();
    }
}
