package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.messagewindow.business.presenter.CommonCardServiceWidgetPresenter;
import com.bytedance.android.live.messagewindow.framework.handler.BottomRightCommonCardHandler;
import com.bytedance.android.live.messagewindow.framework.handler.TopRightCommonCardHandler;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardConstant$Position;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardInitScene;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardResponse;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.room.api.messagewindow.state.source.CardDataState;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CARD_MULTI_SHOW_OPT;
import com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sJ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626030sJ4 extends MiddlewareRoomRecyclableWidget implements InterfaceC1626120sJD, Observer<KVData> {
    public TopRightCommonCardHandler d;
    public BottomRightCommonCardHandler e;
    public CommonCardServiceWidgetPresenter f;
    public Map<Integer, C0AE9> a = new LinkedHashMap();
    public Map<Integer, C0AE7> b = new LinkedHashMap();
    public Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> c = new LinkedHashMap();
    public Map<AbstractC1625090sHY, C1626160sJH> g = new LinkedHashMap();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC1626060sJ7 Kg() {
        return C1623840sFX.LIZIZ(this.dataCenter);
    }

    public final InterfaceC1623930sFg Jg() {
        return ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).cardStateDispatcher(this.dataCenter);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Map<Integer, C0AE9> map;
        C0AE5 c0ae5;
        CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter = this.f;
        if (commonCardServiceWidgetPresenter != null) {
            commonCardServiceWidgetPresenter.detachView();
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitCommonCardServiceWidget");
            cardAlogParamsBuilder.LIZJ("onUnload");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        Map<AbstractC1625090sHY, C1626160sJH> map2 = this.g;
        if (map2 != null) {
            Iterator<Map.Entry<AbstractC1625090sHY, C1626160sJH>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                this.g.put(it.next().getKey(), null);
            }
        }
        if (LIVE_WELFARE_CARD_MULTI_SHOW_OPT.INSTANCE.getValue().booleanValue() && (map = this.a) != null) {
            for (Map.Entry<Integer, C0AE9> entry : map.entrySet()) {
                InterfaceC1623930sFg interfaceC1623930sFgJg = Jg();
                if (interfaceC1623930sFgJg != null) {
                    C0AE9 value = entry.getValue();
                    if (value != null) {
                        c0ae5 = value.c;
                    } else {
                        c0ae5 = null;
                    }
                    C1616760s47<C1626410sJg> c1616760s47LIZ = interfaceC1623930sFgJg.LIZ(c0ae5, MsgWindowPosition.BOTTOM_RIGHT);
                    if (c1616760s47LIZ != null) {
                        c1616760s47LIZ.LIZIZ(null);
                    }
                }
            }
        }
        this.dataCenter.removeObserver(this);
        TopRightCommonCardHandler topRightCommonCardHandler = this.d;
        if (topRightCommonCardHandler != null) {
            topRightCommonCardHandler.LJI();
        }
        BottomRightCommonCardHandler bottomRightCommonCardHandler = this.e;
        if (bottomRightCommonCardHandler != null) {
            bottomRightCommonCardHandler.LJI();
        }
    }

    public static boolean Ig(Integer num) {
        int iIntValue;
        int iIntValue2;
        String str;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        boolean zLIZJ = C1624460sGX.LIZJ(iIntValue);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_setting_result");
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = -1;
            }
            c1624220sG9.LIZIZ(Integer.valueOf(iIntValue2), "type");
            if (zLIZJ) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            c1624220sG9.LIZIZ(str, "result");
            interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
        }
        return zLIZJ;
    }

    @Override // X.InterfaceC1626120sJD
    public final void XB(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitCommonCardServiceWidget");
            cardAlogParamsBuilder.LIZJ("getCommonCardDataInfoFailure");
            cardAlogParamsBuilder.LIZ(String.valueOf(throwable.getMessage()), "msg");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Integer num;
        CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -392573918 && key.equals("common_card_status_changed")) {
            Integer num2 = (Integer) kVData.getData(0);
            if (((num2 != null && num2.intValue() == 1) || ((num = (Integer) kVData.getData(0)) != null && num.intValue() == 0)) && (commonCardServiceWidgetPresenter = this.f) != null) {
                commonCardServiceWidgetPresenter.LJJJJLI();
            }
        }
    }

    @Override // X.InterfaceC1626120sJD
    public final void Gd(CommonCardResponse.Data data) {
        Integer num;
        int iIntValue;
        int iIntValue2;
        if (data != null) {
            List<C0AE9> list = data.a;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    C0AE9 c0ae9 = (C0AE9) obj;
                    Integer num2 = c0ae9.e;
                    if (num2 == null || num2.intValue() != 1) {
                        if (Ig(c0ae9.a)) {
                            arrayList.add(obj);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C0AE9 c0ae92 = (C0AE9) it.next();
                    Map<Integer, C0AE9> map = this.a;
                    if (map != null) {
                        Integer num3 = c0ae92.a;
                        if (num3 != null) {
                            iIntValue2 = num3.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        map.put(Integer.valueOf(iIntValue2), c0ae92);
                    }
                    BottomRightCommonCardHandler bottomRightCommonCardHandler = this.e;
                    if (bottomRightCommonCardHandler != null) {
                        bottomRightCommonCardHandler.LJ(c0ae92, CommonCardInitScene.ROOM_ENTER);
                    }
                }
            }
            List<C0AE7> list2 = data.c;
            if (list2 != null) {
                for (C0AE7 c0ae7 : list2) {
                    if (c0ae7 != null) {
                        num = c0ae7.b;
                    } else {
                        num = null;
                    }
                    if (!Ig(num)) {
                        return;
                    }
                    Integer num4 = c0ae7.a;
                    if (num4 != null && num4.intValue() == 3) {
                        Map<Integer, C0AE7> map2 = this.b;
                        if (map2 != null) {
                            Integer num5 = c0ae7.b;
                            if (num5 != null) {
                                iIntValue = num5.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            map2.put(Integer.valueOf(iIntValue), c0ae7);
                        }
                        TopRightCommonCardHandler topRightCommonCardHandler = this.d;
                        if (topRightCommonCardHandler != null) {
                            topRightCommonCardHandler.LJ(c0ae7, CommonCardInitScene.ROOM_ENTER);
                        }
                    }
                }
            }
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitCommonCardServiceWidget");
            cardAlogParamsBuilder.LIZJ("getCommonCardDataInfoSuccess");
            cardAlogParamsBuilder.LIZ(String.valueOf(this.a), "bottomRightCardData");
            cardAlogParamsBuilder.LIZ(String.valueOf(this.b), "topRightCardData");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    @Override // X.InterfaceC1626120sJD
    public void onEvent(C1471830oIM commonCardEvent) {
        C0AE9 c0ae9;
        BottomRightCommonCardHandler bottomRightCommonCardHandler;
        C0AE7 c0ae7;
        TopRightCommonCardHandler topRightCommonCardHandler;
        C0AE9 c0ae92;
        BottomRightCommonCardHandler bottomRightCommonCardHandler2;
        AbstractC1625090sHY first;
        Intrinsics.checkNotNullParameter(commonCardEvent, "commonCardEvent");
        int i = C0UNL.LIZ[commonCardEvent.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        Integer numValueOf = Integer.valueOf(commonCardEvent.LIZIZ.LIZ);
                        Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair = this.c.get(numValueOf);
                        if (pair != null && (first = pair.getFirst()) != null) {
                            first.dismiss();
                        }
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                        if (interfaceC1623900sFdLIZ != null) {
                            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_destroy");
                            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
                            c1624220sG9.LIZIZ(numValueOf, "type");
                            c1624220sG9.LIZIZ("4", MiPushCommandMessage.KEY_REASON);
                            interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Map<Integer, C0AE9> map = this.a;
                if (map != null && (c0ae92 = map.get(Integer.valueOf(commonCardEvent.LIZIZ.LIZ))) != null && (bottomRightCommonCardHandler2 = this.e) != null) {
                    bottomRightCommonCardHandler2.LIZIZ(c0ae92);
                }
                Map<Integer, C0AE7> map2 = this.b;
                if (map2 == null || (c0ae7 = map2.get(Integer.valueOf(commonCardEvent.LIZIZ.LIZ))) == null || (topRightCommonCardHandler = this.d) == null) {
                    return;
                }
                topRightCommonCardHandler.LIZIZ(c0ae7);
                return;
            }
            Map<Integer, C0AE9> map3 = this.a;
            if (map3 == null || (c0ae9 = map3.get(Integer.valueOf(commonCardEvent.LIZIZ.LIZ))) == null || (bottomRightCommonCardHandler = this.e) == null) {
                return;
            }
            bottomRightCommonCardHandler.LJIIJJI(c0ae9);
            return;
        }
        TopRightCommonCardHandler topRightCommonCardHandler2 = this.d;
        if (topRightCommonCardHandler2 != null) {
            topRightCommonCardHandler2.LIZ(commonCardEvent);
        }
        BottomRightCommonCardHandler bottomRightCommonCardHandler3 = this.e;
        if (bottomRightCommonCardHandler3 == null) {
            return;
        }
        bottomRightCommonCardHandler3.LIZ(commonCardEvent);
    }

    @Override // X.InterfaceC1626120sJD
    public final void jF(C1626230sJO cardChangeParams) {
        Integer num;
        C0AE9 bottomRightCardData;
        C0AE7 commonCard;
        Integer num2;
        int iIntValue;
        C0AE9 bottomRightCardData2;
        BottomRightCommonCardHandler bottomRightCommonCardHandler;
        C0AE7 commonCard2;
        Integer num3;
        TopRightCommonCardHandler topRightCommonCardHandler;
        C0AE9 bottomRightCardData3;
        BottomRightCommonCardHandler bottomRightCommonCardHandler2;
        C0AE7 commonCard3;
        Integer num4;
        TopRightCommonCardHandler topRightCommonCardHandler2;
        Intrinsics.checkNotNullParameter(cardChangeParams, "cardChangeParams");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitCommonCardServiceWidget");
            cardAlogParamsBuilder.LIZJ("notifyCardDataChange");
            cardAlogParamsBuilder.LIZ(String.valueOf(cardChangeParams.LIZ), "actionType");
            cardAlogParamsBuilder.LIZ(String.valueOf(cardChangeParams.LIZIZ.getBottomRightCardData()), "bottomRightCardData");
            cardAlogParamsBuilder.LIZ(String.valueOf(cardChangeParams.LIZIZ.getCommonCard()), "commonCardData");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        C0AE9 bottomRightCardData4 = cardChangeParams.LIZIZ.getBottomRightCardData();
        if (bottomRightCardData4 == null || (num = bottomRightCardData4.a) == null) {
            C0AE7 commonCard4 = cardChangeParams.LIZIZ.getCommonCard();
            if (commonCard4 != null) {
                num = commonCard4.b;
            } else {
                num = null;
            }
        }
        if (!Ig(num)) {
            return;
        }
        int i = cardChangeParams.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ICommonCardAreaMessage iCommonCardAreaMessage = cardChangeParams.LIZIZ;
                    if (iCommonCardAreaMessage != null && (commonCard3 = iCommonCardAreaMessage.getCommonCard()) != null && (num4 = commonCard3.a) != null && num4.intValue() == 3 && (topRightCommonCardHandler2 = this.d) != null) {
                        topRightCommonCardHandler2.LJIIIIZZ(commonCard3);
                    }
                    ICommonCardAreaMessage iCommonCardAreaMessage2 = cardChangeParams.LIZIZ;
                    if (iCommonCardAreaMessage2 != null && (bottomRightCardData3 = iCommonCardAreaMessage2.getBottomRightCardData()) != null && (bottomRightCommonCardHandler2 = this.e) != null) {
                        bottomRightCommonCardHandler2.LJIIIIZZ(bottomRightCardData3);
                        return;
                    }
                    return;
                }
                return;
            }
            ICommonCardAreaMessage iCommonCardAreaMessage3 = cardChangeParams.LIZIZ;
            if (iCommonCardAreaMessage3 != null && (commonCard2 = iCommonCardAreaMessage3.getCommonCard()) != null && (num3 = commonCard2.a) != null && num3.intValue() == 3 && (topRightCommonCardHandler = this.d) != null) {
                topRightCommonCardHandler.LIZIZ(commonCard2);
            }
            ICommonCardAreaMessage iCommonCardAreaMessage4 = cardChangeParams.LIZIZ;
            if (iCommonCardAreaMessage4 == null || (bottomRightCardData2 = iCommonCardAreaMessage4.getBottomRightCardData()) == null || (bottomRightCommonCardHandler = this.e) == null) {
                return;
            }
            bottomRightCommonCardHandler.LIZIZ(bottomRightCardData2);
            return;
        }
        ICommonCardAreaMessage iCommonCardAreaMessage5 = cardChangeParams.LIZIZ;
        int iIntValue2 = 0;
        if (iCommonCardAreaMessage5 != null && (commonCard = iCommonCardAreaMessage5.getCommonCard()) != null && (num2 = commonCard.a) != null && num2.intValue() == 3) {
            Map<Integer, C0AE7> map = this.b;
            if (map != null) {
                Integer num5 = commonCard.b;
                if (num5 != null) {
                    iIntValue = num5.intValue();
                } else {
                    iIntValue = 0;
                }
                map.put(Integer.valueOf(iIntValue), commonCard);
            }
            TopRightCommonCardHandler topRightCommonCardHandler3 = this.d;
            if (topRightCommonCardHandler3 != null) {
                topRightCommonCardHandler3.LJ(commonCard, CommonCardInitScene.ROOM_MSG);
            }
        }
        ICommonCardAreaMessage iCommonCardAreaMessage6 = cardChangeParams.LIZIZ;
        if (iCommonCardAreaMessage6 == null || (bottomRightCardData = iCommonCardAreaMessage6.getBottomRightCardData()) == null) {
            return;
        }
        Map<Integer, C0AE9> map2 = this.a;
        if (map2 != null) {
            Integer num6 = bottomRightCardData.a;
            if (num6 != null) {
                iIntValue2 = num6.intValue();
            }
            map2.put(Integer.valueOf(iIntValue2), bottomRightCardData);
        }
        BottomRightCommonCardHandler bottomRightCommonCardHandler3 = this.e;
        if (bottomRightCommonCardHandler3 == null) {
            return;
        }
        bottomRightCommonCardHandler3.LJ(bottomRightCardData, CommonCardInitScene.ROOM_MSG);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int commonCard;
        boolean z;
        String string;
        InterfaceC1623930sFg interfaceC1623930sFgJg;
        C0AE5 c0ae5;
        Map<Integer, C0AE9> bottomRightCardData;
        Map<Integer, C0AE7> mapJq0;
        Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> linkedHashMap;
        Map<AbstractC1625090sHY, C1626160sJH> linkedHashMap2;
        boolean z2;
        boolean z3;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        long jCurrentTimeMillis = System.currentTimeMillis();
        DataCenter dataCenter = this.dataCenter;
        CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter = new CommonCardServiceWidgetPresenter(C1689206ch.LJFF(0L, dataCenter), dataCenter);
        commonCardServiceWidgetPresenter.attachView(this);
        this.f = commonCardServiceWidgetPresenter;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("live_enter_room_complete_time", Long.valueOf(jCurrentTimeMillis));
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, this.dataCenter);
        if (interfaceC1591810rPsLJFF != null && (room = interfaceC1591810rPsLJFF.getRoom()) != null && (value = room.getValue()) != null && (roomAuthStatus = value.getRoomAuthStatus()) != null) {
            commonCard = roomAuthStatus.getCommonCard();
        } else {
            commonCard = 0;
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitCommonCardServiceWidget");
            cardAlogParamsBuilder.LIZJ("onLoad");
            cardAlogParamsBuilder.LIZ(Integer.valueOf(commonCard), "showCommonCard");
            InterfaceC1626060sJ7 interfaceC1626060sJ7Kg = Kg();
            if (interfaceC1626060sJ7Kg != null && interfaceC1626060sJ7Kg.getHasInitialized()) {
                z3 = true;
            } else {
                z3 = false;
            }
            cardAlogParamsBuilder.LIZ(Boolean.valueOf(z3), "commonCardContext init status");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_status");
            if (commonCard != 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1624220sG9.LIZIZ(Boolean.valueOf(z2), "status");
            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
        }
        this.dataCenter.observe("common_card_status_changed", this);
        if (C1624460sGX.LIZLLL()) {
            TopRightCommonCardHandler topRightCommonCardHandler = new TopRightCommonCardHandler(new WeakReference(this.context), this.dataCenter, Jg(), Kg(), this.g);
            topRightCommonCardHandler.LJII();
            this.d = topRightCommonCardHandler;
            BottomRightCommonCardHandler bottomRightCommonCardHandler = new BottomRightCommonCardHandler(new WeakReference(this.context), this.dataCenter, Jg(), this.f, Kg(), this.g);
            bottomRightCommonCardHandler.LJII();
            this.e = bottomRightCommonCardHandler;
            InterfaceC1623900sFd interfaceC1623900sFdLIZ3 = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ3 != null) {
                CardAlogParamsBuilder cardAlogParamsBuilder2 = new CardAlogParamsBuilder();
                cardAlogParamsBuilder2.LIZLLL("PortraitCommonCardServiceWidget");
                cardAlogParamsBuilder2.LIZJ("initCommonCardHandler");
                interfaceC1623900sFdLIZ3.LIZ(cardAlogParamsBuilder2.LIZIZ());
            }
        }
        InterfaceC1626060sJ7 interfaceC1626060sJ7Kg2 = Kg();
        if (interfaceC1626060sJ7Kg2 != null && interfaceC1626060sJ7Kg2.getHasInitialized()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC1626060sJ7 interfaceC1626060sJ7Kg3 = Kg();
            if (interfaceC1626060sJ7Kg3 != null) {
                bottomRightCardData = interfaceC1626060sJ7Kg3.getBottomRightCardData();
            } else {
                bottomRightCardData = null;
            }
            this.a = bottomRightCardData;
            InterfaceC1626060sJ7 interfaceC1626060sJ7Kg4 = Kg();
            if (interfaceC1626060sJ7Kg4 != null) {
                mapJq0 = interfaceC1626060sJ7Kg4.Jq0();
            } else {
                mapJq0 = null;
            }
            this.b = mapJq0;
            InterfaceC1626060sJ7 interfaceC1626060sJ7Kg5 = Kg();
            if (interfaceC1626060sJ7Kg5 == null || (linkedHashMap = interfaceC1626060sJ7Kg5.kh1()) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            this.c = linkedHashMap;
            InterfaceC1626060sJ7 interfaceC1626060sJ7Kg6 = Kg();
            if (interfaceC1626060sJ7Kg6 == null || (linkedHashMap2 = interfaceC1626060sJ7Kg6.NO()) == null) {
                linkedHashMap2 = new LinkedHashMap<>();
            }
            this.g = linkedHashMap2;
        } else {
            InterfaceC1626060sJ7 interfaceC1626060sJ7Kg7 = Kg();
            if (interfaceC1626060sJ7Kg7 != null) {
                interfaceC1626060sJ7Kg7.setHasInitialized(true);
            }
            InterfaceC1626060sJ7 interfaceC1626060sJ7Kg8 = Kg();
            if (interfaceC1626060sJ7Kg8 != null) {
                interfaceC1626060sJ7Kg8.xx0(this.a);
            }
            InterfaceC1626060sJ7 interfaceC1626060sJ7Kg9 = Kg();
            if (interfaceC1626060sJ7Kg9 != null) {
                interfaceC1626060sJ7Kg9.Wc0(this.b);
            }
            InterfaceC1626060sJ7 interfaceC1626060sJ7Kg10 = Kg();
            if (interfaceC1626060sJ7Kg10 != null) {
                interfaceC1626060sJ7Kg10.mR(this.c);
            }
            InterfaceC1626060sJ7 interfaceC1626060sJ7Kg11 = Kg();
            if (interfaceC1626060sJ7Kg11 != null) {
                interfaceC1626060sJ7Kg11.NO0(this.g);
            }
            if (commonCard == 2 && C06XN.LIZ.getValue().LJIIJ()) {
                return;
            }
            CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter2 = this.f;
            if (commonCardServiceWidgetPresenter2 != null) {
                commonCardServiceWidgetPresenter2.LJJJJL();
            }
        }
        Map<AbstractC1625090sHY, C1626160sJH> map = this.g;
        if (map != null) {
            for (Map.Entry<AbstractC1625090sHY, C1626160sJH> entry : map.entrySet()) {
                Map<Integer, C0AE9> map2 = this.a;
                if (map2 != null) {
                    for (Map.Entry<Integer, C0AE9> entry2 : map2.entrySet()) {
                        Object obj = entry.getKey().b;
                        if (obj != null && (string = obj.toString()) != null && Integer.parseInt(string) == entry2.getKey().intValue() && (interfaceC1623930sFgJg = Jg()) != null) {
                            C0AE9 value2 = entry2.getValue();
                            if (value2 != null) {
                                c0ae5 = value2.c;
                            } else {
                                c0ae5 = null;
                            }
                            C1616760s47<C1626410sJg> c1616760s47LIZ = interfaceC1623930sFgJg.LIZ(c0ae5, MsgWindowPosition.BOTTOM_RIGHT);
                            if (c1616760s47LIZ != null) {
                                c1616760s47LIZ.LIZIZ(C1626020sJ3.LIZ(entry2.getKey().intValue(), CardDataState.INIT, CommonCardInitScene.RELOAD));
                            }
                        }
                    }
                }
            }
        }
        CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter3 = this.f;
        if (commonCardServiceWidgetPresenter3 != null) {
            commonCardServiceWidgetPresenter3.LJJJJLI();
        }
    }
}
