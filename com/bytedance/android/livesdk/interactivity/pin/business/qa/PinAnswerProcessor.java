package com.bytedance.android.livesdk.interactivity.pin.business.qa;

import X.C04YG;
import X.C1589730rMW;
import X.C1594850rUm;
import X.C1595020rV3;
import X.C1595050rV6;
import X.C1595120rVD;
import X.C1595140rVF;
import X.C1595150rVG;
import X.C1595180rVJ;
import X.C1595290rVU;
import X.C1595300rVV;
import X.C1621630sBy;
import X.C2497309jk;
import X.C267280ASt;
import X.C309320Bxf;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1584710rEQ;
import X.InterfaceC1584730rES;
import X.InterfaceC1595270rVS;
import X.InterfaceC1595330rVY;
import X.InterfaceC1595350rVa;
import X.InterfaceC1595370rVc;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.IChatResult;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import com.bytedance.android.livesdk.interactivity.api.comment.CommonInputParams;
import com.bytedance.android.livesdk.interactivity.api.message.model.AnswerReviewMessage;
import com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.business.qa.PinAnswerProcessor;
import com.bytedance.android.livesdk.interactivity.pin.business.qa.api.AnswerHighlightRequest;
import com.bytedance.android.livesdk.interactivity.pin.business.qa.api.PinAnswerApi;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS131S1100000_5;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class PinAnswerProcessor extends BasePinProcessor {
    public PinAnswerProcessor() {
        super("PinAnswerProcessor", PinType.Answer);
    }

    @Override // X.InterfaceC1595400rVf
    public final Integer LJIILJJIL() {
        return 1;
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595370rVc LJIIJJI(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.answerData;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final String LJIIIZ(AnswerReviewMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return String.valueOf(message.d);
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595330rVY LJIILL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1594850rUm(context);
    }

    @Override // X.InterfaceC1595400rVf
    public final String LIZ(HighlightItem item) {
        String string;
        Intrinsics.checkNotNullParameter(item, "item");
        C2497309jk c2497309jk = item.answerData;
        if (c2497309jk == null || (string = Long.valueOf(c2497309jk.b).toString()) == null) {
            return "0";
        }
        return string;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final void LJIIL(final InterfaceC1595270rVS pinContainer) {
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        this.LIZJ = pinContainer;
        LJIJI(C267280ASt.class, new ALambdaS916S0100000_32(this, 810));
        LJIJI(C1595020rV3.class, new ALambdaS916S0100000_32(this, 811));
        pinContainer.LJ(PinType.All, new InterfaceC1595350rVa() { // from class: X.0rV8
            @Override // X.InterfaceC1595350rVa
            public final void LIZIZ(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LIZIZ(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LIZJ(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LJFF(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJ(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LJI(this, highlightItem, map);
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
            public final void LIZLLL(HighlightItem item, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(map, "map");
                C1595130rVE.LIZLLL(this, item, map);
                Map<String, HighlightItem> mapLJIILJJIL = pinContainer.LJIILJJIL();
                PinAnswerProcessor pinAnswerProcessor = this;
                int i = 0;
                if (!mapLJIILJJIL.isEmpty()) {
                    Iterator<Map.Entry<String, HighlightItem>> it = mapLJIILJJIL.entrySet().iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (it.next().getValue().dataType == pinAnswerProcessor.LIZ.getDataType()) {
                            i++;
                        }
                    }
                }
                map.put("reply_num", String.valueOf(i));
            }
        });
    }

    public final void onAnswerPinEditEvent(final C1595020rV3 c1595020rV3) {
        Activity activity;
        boolean zBooleanValue;
        DataCenter dataCenter;
        Boolean bool;
        if (c1595020rV3 == null) {
            return;
        }
        InterfaceC1595270rVS interfaceC1595270rVS = this.LIZJ;
        Context context = null;
        if (interfaceC1595270rVS != null) {
            context = interfaceC1595270rVS.getContext();
        }
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            InterfaceC1595270rVS interfaceC1595270rVS2 = this.LIZJ;
            if (interfaceC1595270rVS2 != null && (dataCenter = interfaceC1595270rVS2.getDataCenter()) != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.FALSE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            String str = c1595020rV3.LIZ.d;
            if (str == null) {
                str = "";
            }
            InterfaceC1584730rES interfaceC1584730rESCreateCommonInputDialog = ((ICommentService) ServiceManager.LJIIJ(ICommentService.class)).createCommonInputDialog(new CommonInputParams((String) null, zBooleanValue, str, true, 20));
            interfaceC1584730rESCreateCommonInputDialog.setOnInputListener(new InterfaceC1584710rEQ() { // from class: X.0rV4
                @Override // X.InterfaceC1584710rEQ
                public final void LIZ(CharSequence input) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    if (StringsKt__StringsKt.isBlank(input)) {
                        return;
                    }
                    C2497309jk c2497309jk = c1595020rV3.LIZ;
                    long j = c2497309jk.j;
                    String str2 = c2497309jk.g;
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    String commenterId = c2497309jk.i;
                    Intrinsics.checkNotNullExpressionValue(commenterId, "commenterId");
                    String str4 = c1595020rV3.LIZ.c;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    this.LJIJJ(input.toString(), new C267280ASt(j, str2, commenterId, str3), Long.valueOf(c1595020rV3.LIZ.b));
                }
            });
            interfaceC1584730rESCreateCommonInputDialog.show(activity, "Pin Answer Edit");
        }
    }

    public final void onAnswerPinEvent(final C267280ASt c267280ASt) {
        Activity activity;
        boolean zBooleanValue;
        DataCenter dataCenter;
        Boolean bool;
        if (c267280ASt == null) {
            return;
        }
        InterfaceC1595270rVS interfaceC1595270rVS = this.LIZJ;
        Context context = null;
        if (interfaceC1595270rVS != null) {
            context = interfaceC1595270rVS.getContext();
        }
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            InterfaceC1595270rVS interfaceC1595270rVS2 = this.LIZJ;
            if (interfaceC1595270rVS2 != null && (dataCenter = interfaceC1595270rVS2.getDataCenter()) != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.FALSE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ade3);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            InterfaceC1584730rES interfaceC1584730rESCreateCommonInputDialog = ((ICommentService) ServiceManager.LJIIJ(ICommentService.class)).createCommonInputDialog(new CommonInputParams(strLJJIII, zBooleanValue, (String) null, true, 24));
            interfaceC1584730rESCreateCommonInputDialog.setOnInputListener(new InterfaceC1584710rEQ() { // from class: X.0rV5
                @Override // X.InterfaceC1584710rEQ
                public final void LIZ(CharSequence input) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    if (StringsKt__StringsKt.isBlank(input)) {
                        return;
                    }
                    this.LIZ.LJIJJ(input.toString(), c267280ASt, null);
                }
            });
            interfaceC1584730rESCreateCommonInputDialog.show(activity, "Pin Answer");
        }
    }

    @Override // X.InterfaceC1595400rVf
    public final boolean LIZIZ(HighlightItem item) {
        DataCenter dataCenter;
        InterfaceC1595270rVS interfaceC1595270rVS;
        Map<String, HighlightItem> mapLJIILJJIL;
        HighlightItem highlightItem;
        C2497309jk c2497309jk;
        Long lValueOf;
        String anchorAbValue;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(item, "item");
        if (C1589730rMW.LIZIZ().LIZIZ() || !LJIJ(item)) {
            return false;
        }
        C04YG c04yg = RoomContext.R9;
        Long lValueOf2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return false;
        }
        if (!roomContextLIZLLL.isAnchor().getValue().booleanValue()) {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
                anchorAbValue = value.getAnchorAbValue("live_answer_on_wall");
            } else {
                anchorAbValue = null;
            }
            if (!TextUtils.equals(ProfileManager.VERSION, anchorAbValue) || !new SSettingKey<Boolean>() { // from class: X.0Oqt
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                return false;
            }
        }
        InterfaceC1595270rVS interfaceC1595270rVS2 = this.LIZJ;
        if (interfaceC1595270rVS2 != null) {
            dataCenter = interfaceC1595270rVS2.getDataCenter();
        } else {
            dataCenter = null;
        }
        if (C309320Bxf.LIZIZ(DataCenterExtensionsKt.isAnchor(dataCenter, false)) && (interfaceC1595270rVS = this.LIZJ) != null && (mapLJIILJJIL = interfaceC1595270rVS.LJIILJJIL()) != null && (highlightItem = mapLJIILJJIL.get(LIZ(item))) != null && (c2497309jk = highlightItem.answerData) != null && c2497309jk.isReviewing()) {
            C2497309jk c2497309jk2 = item.answerData;
            if (c2497309jk2 != null) {
                lValueOf = Long.valueOf(c2497309jk2.k);
            } else {
                lValueOf = null;
            }
            C2497309jk c2497309jk3 = highlightItem.answerData;
            if (c2497309jk3 != null) {
                lValueOf2 = Long.valueOf(c2497309jk3.k);
            }
            if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1595400rVf
    public final Observable<C1595290rVU> LJFF(C1595150rVG<?> pinEvent) {
        Intrinsics.checkNotNullParameter(pinEvent, "pinEvent");
        RoomContext roomContextLJIIZILJ = LJIIZILJ();
        if (roomContextLJIIZILJ == null || !(pinEvent instanceof C1595180rVJ)) {
            return null;
        }
        C1595120rVD c1595120rVD = (C1595120rVD) pinEvent.LIZIZ;
        AnswerHighlightRequest answerHighlightRequest = new AnswerHighlightRequest();
        answerHighlightRequest.scene = "answer_highlight";
        answerHighlightRequest.actionType = 1;
        answerHighlightRequest.roomId = roomContextLJIIZILJ.getRoom().getValue().getRoomId();
        answerHighlightRequest.question = c1595120rVD.LIZIZ;
        answerHighlightRequest.answer = c1595120rVD.LJFF;
        answerHighlightRequest.nickName = c1595120rVD.LIZLLL;
        answerHighlightRequest.setCommenterId(c1595120rVD.LIZJ);
        answerHighlightRequest.questionMsgId = c1595120rVD.LIZ;
        answerHighlightRequest.answerMsgId = c1595120rVD.LJ;
        Long l = c1595120rVD.LJI;
        if (l != null) {
            answerHighlightRequest.answerId = l.longValue();
        }
        PinAnswerApi.LIZ.getClass();
        Object service = LiveClient.get().getService(PinAnswerApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return ((PinAnswerApi) service).pin(answerHighlightRequest.toRequestFieldMap()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(286), 39));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1595400rVf
    public final Observable<C1595300rVV> LJIIIIZZ(C1595140rVF<?> unpinEvent) {
        Intrinsics.checkNotNullParameter(unpinEvent, "unpinEvent");
        RoomContext roomContextLJIIZILJ = LJIIZILJ();
        if (roomContextLJIIZILJ == null || !(unpinEvent instanceof C1595050rV6)) {
            return null;
        }
        C2497309jk c2497309jk = (C2497309jk) unpinEvent.LIZIZ;
        AnswerHighlightRequest answerHighlightRequest = new AnswerHighlightRequest();
        answerHighlightRequest.scene = "answer_highlight";
        answerHighlightRequest.actionType = 2;
        answerHighlightRequest.roomId = roomContextLJIIZILJ.getRoom().getValue().getRoomId();
        String str = c2497309jk.c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        answerHighlightRequest.question = str;
        answerHighlightRequest.answer = c2497309jk.d;
        String str3 = c2497309jk.g;
        if (str3 != null) {
            str2 = str3;
        }
        answerHighlightRequest.nickName = str2;
        String str4 = c2497309jk.i;
        if (str4 == null) {
            str4 = "0";
        }
        answerHighlightRequest.setCommenterId(str4);
        answerHighlightRequest.answerId = c2497309jk.b;
        answerHighlightRequest.questionMsgId = c2497309jk.j;
        answerHighlightRequest.answerMsgId = c2497309jk.k;
        PinAnswerApi.LIZ.getClass();
        Object service = LiveClient.get().getService(PinAnswerApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return ((PinAnswerApi) service).pin(answerHighlightRequest.toRequestFieldMap()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(287), 39));
    }

    public final void LJIJJ(final String str, final C267280ASt c267280ASt, final Long l) {
        DataCenter dataCenter;
        Room room;
        final String str2;
        InterfaceC1595270rVS interfaceC1595270rVS = this.LIZJ;
        if (interfaceC1595270rVS != null && (dataCenter = interfaceC1595270rVS.getDataCenter()) != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (l != null) {
                str2 = "edit answer";
            } else {
                str2 = "pin answer";
            }
            RxUtilKt.LIZIZ(((ICommentService) ServiceManager.LJIIJ(ICommentService.class)).sendCommentChat(room, str).subscribeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<C941030aUE<IChatResult>, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.pin.business.qa.PinAnswerProcessor$sendAnswer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:40:0x0116  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x0143  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x015b  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x01a4  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C941030aUE<com.bytedance.android.livesdk.chatroom.model.IChatResult> r18) {
                    /*
                        Method dump skipped, instructions count: 464
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.pin.business.qa.PinAnswerProcessor$sendAnswer$1.invoke(java.lang.Object):java.lang.Object");
                }
            }, 360), new AConsumerS119S0100000_32((Function1) new ALambdaS131S1100000_5(str2, this, 2), 360)), this.LIZIZ);
        }
    }
}
