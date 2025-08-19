package com.bytedance.android.livesdk.interactivity.pin.business.im;

import X.C1585800rGB;
import X.C1589730rMW;
import X.C1594860rUn;
import X.C1595140rVF;
import X.C1595150rVG;
import X.C1595290rVU;
import X.C1595300rVV;
import X.C2426109Vw;
import X.InterfaceC1595270rVS;
import X.InterfaceC1595330rVY;
import X.InterfaceC1595350rVa;
import X.InterfaceC1595370rVc;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.message.model.AnswerReviewMessage;
import com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.business.im.PinImProcessor;
import com.bytedance.android.livesdk.interactivity.pin.business.im.api.ImHighlightRequest;
import com.bytedance.android.livesdk.interactivity.pin.business.im.api.PinImApi;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PinImProcessor extends BasePinProcessor {
    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final void LJIILLIIL(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public PinImProcessor() {
        super("PinImProcessor", PinType.Im);
    }

    @Override // X.InterfaceC1595400rVf
    public final Integer LJIILJJIL() {
        return 5;
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595370rVc LJIIJJI(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.imData;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final String LJIIIZ(AnswerReviewMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return String.valueOf(message.getMessageId());
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595330rVY LJIILL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1594860rUn(context);
    }

    @Override // X.InterfaceC1595400rVf
    public final String LIZ(HighlightItem item) {
        String string;
        Intrinsics.checkNotNullParameter(item, "item");
        C2426109Vw c2426109Vw = item.imData;
        if (c2426109Vw == null || (string = Long.valueOf(c2426109Vw.c).toString()) == null) {
            return "0";
        }
        return string;
    }

    @Override // X.InterfaceC1595400rVf
    public final boolean LIZIZ(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (C1589730rMW.LIZIZ().LIZJ()) {
            return false;
        }
        return LJIJ(item);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final void LJIIL(InterfaceC1595270rVS pinContainer) {
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        this.LIZJ = pinContainer;
        pinContainer.LJ(this.LIZ, new InterfaceC1595350rVa() { // from class: X.0rVA
            @Override // X.InterfaceC1595350rVa
            public final void LIZLLL(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LIZLLL(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LIZ(HighlightItem item, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.InterfaceC1595350rVa
            public final void LIZIZ(HighlightItem item, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(map, "map");
                C1595130rVE.LIZIZ(this, item, map);
                this.LIZ.getClass();
                PinImProcessor.LJIJJ(item, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LIZJ(HighlightItem item, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(map, "map");
                C1595130rVE.LJFF(this, item, map);
                this.LIZ.getClass();
                PinImProcessor.LJIJJ(item, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJ(HighlightItem item, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(map, "map");
                C1595130rVE.LJI(this, item, map);
                this.LIZ.getClass();
                PinImProcessor.LJIJJ(item, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJI(HighlightItem item, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(map, "map");
                C1595130rVE.LIZJ(this, item, map);
                this.LIZ.getClass();
                PinImProcessor.LJIJJ(item, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJII(HighlightItem item, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(map, "map");
                C1595130rVE.LJ(this, item, map);
                this.LIZ.getClass();
                PinImProcessor.LJIJJ(item, map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1595350rVa
            public final void LJFF(C1595150rVG<?> event, Map<String, String> map) {
                C1585800rGB c1585800rGB;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(map, "map");
                C1595130rVE.LIZ(event, map);
                this.LIZ.getClass();
                T t2 = event.LIZIZ;
                if ((t2 instanceof C1585800rGB) && (c1585800rGB = (C1585800rGB) t2) != null) {
                    map.put(PushMessageHelper.MESSAGE_TYPE, String.valueOf(c1585800rGB.LIZLLL));
                    map.put("is_uplevel", ProfileManager.VERSION);
                    Map<String, String> map2 = c1585800rGB.LJ;
                    if (map2 != null) {
                        map.putAll(map2);
                    }
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1595400rVf
    public final Observable<C1595290rVU> LJFF(C1595150rVG<?> pinEvent) {
        Intrinsics.checkNotNullParameter(pinEvent, "pinEvent");
        RoomContext roomContextLJIIZILJ = LJIIZILJ();
        if (roomContextLJIIZILJ == null) {
            return null;
        }
        T t2 = pinEvent.LIZIZ;
        if (!(t2 instanceof C1585800rGB)) {
            return null;
        }
        ImHighlightRequest imHighlightRequest = new ImHighlightRequest();
        C1585800rGB c1585800rGB = (C1585800rGB) t2;
        imHighlightRequest.scene = c1585800rGB.LIZ;
        imHighlightRequest.actionType = 1;
        imHighlightRequest.roomId = roomContextLJIIZILJ.getRoom().getValue().getRoomId();
        imHighlightRequest.msgId = c1585800rGB.LIZIZ;
        imHighlightRequest.commenterId = c1585800rGB.LIZJ;
        PinImApi.LIZ.getClass();
        Object service = LiveClient.get().getService(PinImApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return ((PinImApi) service).pin(imHighlightRequest.toRequestFieldMap()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(282), 37));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1595400rVf
    public final Observable<C1595300rVV> LJIIIIZZ(C1595140rVF<?> unpinEvent) {
        Intrinsics.checkNotNullParameter(unpinEvent, "unpinEvent");
        RoomContext roomContextLJIIZILJ = LJIIZILJ();
        if (roomContextLJIIZILJ == null) {
            return null;
        }
        T t2 = unpinEvent.LIZIZ;
        if (!(t2 instanceof C2426109Vw)) {
            return null;
        }
        ImHighlightRequest imHighlightRequest = new ImHighlightRequest();
        C2426109Vw c2426109Vw = (C2426109Vw) t2;
        imHighlightRequest.scene = c2426109Vw.a;
        imHighlightRequest.actionType = 2;
        imHighlightRequest.roomId = roomContextLJIIZILJ.getRoom().getValue().getRoomId();
        imHighlightRequest.msgId = c2426109Vw.c;
        imHighlightRequest.commenterId = 0L;
        imHighlightRequest.pinId = c2426109Vw.b;
        PinImApi.LIZ.getClass();
        Object service = LiveClient.get().getService(PinImApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return ((PinImApi) service).pin(imHighlightRequest.toRequestFieldMap()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(283), 37));
    }

    public static void LJIJJ(HighlightItem highlightItem, Map map) {
        map.put(PushMessageHelper.MESSAGE_TYPE, "2");
        map.put("is_uplevel", ProfileManager.VERSION);
        Map<String, String> map2 = highlightItem.buriedPoint;
        if (map2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            map.putAll(map2);
        }
    }
}
