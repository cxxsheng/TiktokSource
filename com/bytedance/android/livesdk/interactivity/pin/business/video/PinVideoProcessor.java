package com.bytedance.android.livesdk.interactivity.pin.business.video;

import X.C1585820rGD;
import X.C1589730rMW;
import X.C1594840rUl;
import X.C1595140rVF;
import X.C1595150rVG;
import X.C1595290rVU;
import X.C1595300rVV;
import X.C2497509jm;
import X.InterfaceC1595270rVS;
import X.InterfaceC1595330rVY;
import X.InterfaceC1595350rVa;
import X.InterfaceC1595370rVc;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.message.model.AnswerReviewMessage;
import com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.common.utils.LiveHighlightAppLogger;
import com.bytedance.android.livesdk.interactivity.pin.business.video.api.PinVideoApi;
import com.bytedance.android.livesdk.interactivity.pin.business.video.api.VideoHighlightRequest;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PinVideoProcessor extends BasePinProcessor {
    public PinVideoProcessor() {
        super("PinVideoProcessor", PinType.Video);
    }

    @Override // X.InterfaceC1595400rVf
    public final Integer LJIILJJIL() {
        return 3;
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595370rVc LJIIJJI(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.videoData;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final String LJIIIZ(AnswerReviewMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return String.valueOf(message.h);
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595330rVY LJIILL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1594840rUl(context);
    }

    @Override // X.InterfaceC1595400rVf
    public final String LIZ(HighlightItem item) {
        String string;
        Intrinsics.checkNotNullParameter(item, "item");
        C2497509jm c2497509jm = item.videoData;
        if (c2497509jm == null || (string = Long.valueOf(c2497509jm.h).toString()) == null) {
            return "0";
        }
        return string;
    }

    @Override // X.InterfaceC1595400rVf
    public final boolean LIZIZ(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (C1589730rMW.LIZIZ().LJFF()) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult();
        return true;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final void LJIIL(InterfaceC1595270rVS pinContainer) {
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        this.LIZJ = pinContainer;
        pinContainer.LJ(this.LIZ, new InterfaceC1595350rVa() { // from class: X.0rV9
            @Override // X.InterfaceC1595350rVa
            public final void LIZIZ(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LIZIZ(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LIZJ(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LJFF(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LIZLLL(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LIZLLL(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJFF(C1595150rVG<?> c1595150rVG, Map<String, String> map) {
                C1595130rVE.LIZ(c1595150rVG, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJI(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LIZJ(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJII(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LJ(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LIZ(HighlightItem item, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJ(HighlightItem item, Map<String, String> map) {
                String currentFunctionType;
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(map, "map");
                map.put("video_id", String.valueOf(item.itemId));
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null && (currentFunctionType = iInteractService.getCurrentFunctionType()) != null) {
                    map.put("function_type", currentFunctionType);
                }
                String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
                if (functionType2 != null) {
                    map.put("function_type2", functionType2);
                }
                C2497509jm c2497509jm = item.videoData;
                String str = "";
                if (c2497509jm != null) {
                    long j = c2497509jm.i;
                    if (j == 1) {
                        str = "anchor";
                    } else if (j == 2) {
                        str = "guest";
                    }
                }
                map.put("send_user_type", str);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final void LJIILLIIL(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String strValueOf = String.valueOf(item.itemId);
        C2497509jm c2497509jm = item.videoData;
        String str = "";
        if (c2497509jm != null) {
            long j = c2497509jm.i;
            if (j == 1) {
                str = "anchor";
            } else if (j == 2) {
                str = "guest";
            }
        }
        LiveHighlightAppLogger.LIZLLL(strValueOf, str);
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
        if (!(t2 instanceof C1585820rGD)) {
            return null;
        }
        VideoHighlightRequest videoHighlightRequest = new VideoHighlightRequest();
        C1585820rGD c1585820rGD = (C1585820rGD) t2;
        videoHighlightRequest.scene = c1585820rGD.LIZ;
        videoHighlightRequest.actionType = 1;
        videoHighlightRequest.roomId = roomContextLJIIZILJ.getRoom().getValue().getRoomId();
        videoHighlightRequest.itemId = c1585820rGD.LIZIZ;
        videoHighlightRequest.msgId = c1585820rGD.LIZJ;
        videoHighlightRequest.nickname = c1585820rGD.LIZLLL;
        videoHighlightRequest.commenterId = c1585820rGD.LJ;
        PinVideoApi.LIZ.getClass();
        Object service = LiveClient.get().getService(PinVideoApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return ((PinVideoApi) service).pin(videoHighlightRequest.toRequestFieldMap()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(288), 40));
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
        if (!(t2 instanceof C2497509jm)) {
            return null;
        }
        VideoHighlightRequest videoHighlightRequest = new VideoHighlightRequest();
        C2497509jm c2497509jm = (C2497509jm) t2;
        String str = c2497509jm.a;
        if (str == null) {
            str = "video_highlight";
        }
        videoHighlightRequest.scene = str;
        videoHighlightRequest.actionType = 2;
        videoHighlightRequest.roomId = roomContextLJIIZILJ.getRoom().getValue().getRoomId();
        videoHighlightRequest.itemId = c2497509jm.d;
        videoHighlightRequest.msgId = c2497509jm.h;
        videoHighlightRequest.nickname = c2497509jm.g;
        videoHighlightRequest.videoPinId = c2497509jm.b;
        videoHighlightRequest.commenterId = "0";
        PinVideoApi.LIZ.getClass();
        Object service = LiveClient.get().getService(PinVideoApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return ((PinVideoApi) service).pin(videoHighlightRequest.toRequestFieldMap()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(289), 40));
    }
}
