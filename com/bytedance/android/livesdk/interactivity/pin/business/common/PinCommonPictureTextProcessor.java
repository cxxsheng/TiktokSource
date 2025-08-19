package com.bytedance.android.livesdk.interactivity.pin.business.common;

import X.C1589730rMW;
import X.C1594810rUi;
import X.C1595140rVF;
import X.C1595150rVG;
import X.C1595170rVI;
import X.C1595290rVU;
import X.C1595300rVV;
import X.C674850QSi;
import X.InterfaceC1162204Zt;
import X.InterfaceC1595330rVY;
import X.InterfaceC1595370rVc;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.business.common.api.CommonPictureTextHighlightRequest;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightDataCommonPictureText;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PinCommonPictureTextProcessor extends BasePinProcessor {
    public final Boolean LIZLLL;

    @Override // X.InterfaceC1595400rVf
    public final Observable<C1595290rVU> LJFF(C1595150rVG<?> pinEvent) {
        Intrinsics.checkNotNullParameter(pinEvent, "pinEvent");
        return null;
    }

    @Override // X.InterfaceC1595400rVf
    public final Integer LJIILJJIL() {
        return null;
    }

    public PinCommonPictureTextProcessor() {
        super("PinCommonPictureTextProcessor", PinType.CommonPictureText);
        this.LIZLLL = new SSettingKey<Boolean>() { // from class: X.0Oqn
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595370rVc LJIIJJI(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.commonPictureTextData;
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595330rVY LJIILL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1594810rUi(context);
    }

    @Override // X.InterfaceC1595400rVf
    public final String LIZ(HighlightItem item) {
        String string;
        Intrinsics.checkNotNullParameter(item, "item");
        HighlightDataCommonPictureText highlightDataCommonPictureText = item.commonPictureTextData;
        if (highlightDataCommonPictureText == null || (string = Long.valueOf(highlightDataCommonPictureText.getPinId()).toString()) == null) {
            return "0";
        }
        return string;
    }

    @Override // X.InterfaceC1595400rVf
    public final boolean LIZIZ(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (C1589730rMW.LIZIZ().LJ() || !this.LIZLLL.booleanValue() || !LJIJ(item)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1595400rVf
    public final Observable<C1595300rVV> LJIIIIZZ(C1595140rVF<?> unpinEvent) {
        long id;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(unpinEvent, "unpinEvent");
        if (unpinEvent instanceof C1595170rVI) {
            C674850QSi c674850QSi = (C674850QSi) unpinEvent.LIZIZ;
            CommonPictureTextHighlightRequest commonPictureTextHighlightRequest = new CommonPictureTextHighlightRequest();
            commonPictureTextHighlightRequest.setScene(c674850QSi.LIZ);
            commonPictureTextHighlightRequest.setActionType(2);
            RoomContext roomContextLJIIZILJ = LJIIZILJ();
            if (roomContextLJIIZILJ != null && (room = roomContextLJIIZILJ.getRoom()) != null && (value = room.getValue()) != null) {
                id = value.getId();
            } else {
                id = 0;
            }
            commonPictureTextHighlightRequest.setRoomId(id);
            commonPictureTextHighlightRequest.setPinId(c674850QSi.LIZIZ);
            return commonPictureTextHighlightRequest.request().map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(281), 36));
        }
        return null;
    }
}
