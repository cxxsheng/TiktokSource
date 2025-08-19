package com.bytedance.android.livesdk.interactivity.pin.business.microapp;

import X.C1585810rGC;
import X.C1589730rMW;
import X.C1594790rUg;
import X.C1595140rVF;
import X.C1595150rVG;
import X.C1595290rVU;
import X.C1595300rVV;
import X.C2497109ji;
import X.InterfaceC1595270rVS;
import X.InterfaceC1595330rVY;
import X.InterfaceC1595350rVa;
import X.InterfaceC1595370rVc;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.message.model.AnswerReviewMessage;
import com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.business.microapp.api.MicroAppHighlightRequest;
import com.bytedance.android.livesdk.interactivity.pin.business.microapp.api.PinMicroAppApi;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class PinMicroAppProcessor extends BasePinProcessor {
    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final void LJIILLIIL(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public PinMicroAppProcessor() {
        super("PinMicroAPPProcessor", PinType.MicroApp);
    }

    @Override // X.InterfaceC1595400rVf
    public final Integer LJIILJJIL() {
        return 4;
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595370rVc LJIIJJI(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.microAppData;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final String LJIIIZ(AnswerReviewMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return String.valueOf(message.h);
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595330rVY LJIILL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1594790rUg(context);
    }

    @Override // X.InterfaceC1595400rVf
    public final String LIZ(HighlightItem item) {
        String string;
        Intrinsics.checkNotNullParameter(item, "item");
        C2497109ji c2497109ji = item.microAppData;
        if (c2497109ji == null || (string = Long.valueOf(c2497109ji.c).toString()) == null) {
            return "0";
        }
        return string;
    }

    @Override // X.InterfaceC1595400rVf
    public final boolean LIZIZ(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (C1589730rMW.LIZIZ().LIZLLL()) {
            return false;
        }
        return LJIJ(item);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final void LJIIL(InterfaceC1595270rVS pinContainer) {
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        this.LIZJ = pinContainer;
        pinContainer.LJ(PinType.MicroApp, new InterfaceC1595350rVa() { // from class: X.0rV7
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
            public final void LJ(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LJI(this, highlightItem, map);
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
                String str;
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(map, "map");
                C2497109ji c2497109ji = item.microAppData;
                String str2 = null;
                if (c2497109ji != null) {
                    str = c2497109ji.i;
                    str2 = c2497109ji.g;
                } else {
                    str = null;
                }
                LJIIIIZZ(str, str2, map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1595350rVa
            public final void LJFF(C1595150rVG<?> event, Map<String, String> map) {
                C1585810rGC c1585810rGC;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(map, "map");
                C1595130rVE.LIZ(event, map);
                T t2 = event.LIZIZ;
                if ((t2 instanceof C1585810rGC) && (c1585810rGC = (C1585810rGC) t2) != null) {
                    LJIIIIZZ(c1585810rGC.LIZJ, c1585810rGC.LIZLLL, map);
                }
            }

            public static void LJIIIIZZ(String str, String str2, Map map) {
                String strLJFF;
                String strLJI;
                if (str == null || str2 == null) {
                    return;
                }
                map.put("pin_type", "microapp");
                map.put("mp_id", str);
                try {
                    JSONObject jSONObject = SchemaInfo.LJIILL;
                    SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(str2);
                    String str3 = "";
                    if (schemaInfoLIZ == null || (strLJFF = schemaInfoLIZ.LJFF()) == null) {
                        strLJFF = "";
                    }
                    map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLJFF);
                    if (schemaInfoLIZ != null && (strLJI = schemaInfoLIZ.LJI()) != null) {
                        str3 = strLJI;
                    }
                    map.put("query", str3);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.int.pin5.bu.microapp.PinMicroAppProcessor$onCreate$1", "injmpi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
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
        if (!(t2 instanceof C1585810rGC)) {
            return null;
        }
        MicroAppHighlightRequest microAppHighlightRequest = new MicroAppHighlightRequest();
        microAppHighlightRequest.actionType = 1;
        microAppHighlightRequest.roomId = roomContextLJIIZILJ.getRoom().getValue().getRoomId();
        C1585810rGC c1585810rGC = (C1585810rGC) t2;
        microAppHighlightRequest.msgId = c1585810rGC.LIZ;
        microAppHighlightRequest.setCommenterId(c1585810rGC.LIZIZ);
        PinMicroAppApi.LIZ.getClass();
        Object service = LiveClient.get().getService(PinMicroAppApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return ((PinMicroAppApi) service).pin(microAppHighlightRequest.toRequestFieldMap()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(284), 38));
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
        if (!(t2 instanceof C2497109ji)) {
            return null;
        }
        MicroAppHighlightRequest microAppHighlightRequest = new MicroAppHighlightRequest();
        microAppHighlightRequest.actionType = 2;
        microAppHighlightRequest.roomId = roomContextLJIIZILJ.getRoom().getValue().getRoomId();
        C2497109ji c2497109ji = (C2497109ji) t2;
        microAppHighlightRequest.msgId = c2497109ji.c;
        microAppHighlightRequest.setCommenterId("0");
        microAppHighlightRequest.pinId = c2497109ji.b;
        PinMicroAppApi.LIZ.getClass();
        Object service = LiveClient.get().getService(PinMicroAppApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return ((PinMicroAppApi) service).pin(microAppHighlightRequest.toRequestFieldMap()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(285), 38));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final boolean LJ(C1595150rVG<?> event, HighlightItem item) {
        String str;
        C1585810rGC c1585810rGC;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(item, "item");
        T t2 = event.LIZIZ;
        String str2 = null;
        if ((t2 instanceof C1585810rGC) && (c1585810rGC = (C1585810rGC) t2) != null) {
            str = c1585810rGC.LIZJ;
        } else {
            str = null;
        }
        C2497109ji c2497109ji = item.microAppData;
        if (c2497109ji != null) {
            str2 = c2497109ji.i;
        }
        return Intrinsics.areEqual(str, str2);
    }
}
