package com.bytedance.android.live.messagewindow.framework.handler;

import X.AbstractC1625090sHY;
import X.AbstractC1625410sI4;
import X.AbstractC1626050sJ6;
import X.AbstractC1626110sJC;
import X.C06XN;
import X.C0AE9;
import X.C1414400mnj;
import X.C1471830oIM;
import X.C1616760s47;
import X.C1623960sFj;
import X.C1624460sGX;
import X.C1626020sJ3;
import X.C1626040sJ5;
import X.C1626160sJH;
import X.C1626410sJg;
import X.C263020ACj;
import X.C784510UjG;
import X.C903430ZPm;
import X.InterfaceC1418990mv8;
import X.InterfaceC1623900sFd;
import X.InterfaceC1623930sFg;
import X.InterfaceC1626060sJ7;
import X.InterfaceC1626180sJJ;
import X.InterfaceC1626270sJS;
import X.InterfaceC2508409lX;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.messagewindow.business.card.BottomRightCommonCard;
import com.bytedance.android.live.messagewindow.business.presenter.CommonCardServiceWidgetPresenter;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardConstant$Position;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardConstant$Result;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardInitScene;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService;
import com.bytedance.android.live.room.api.messagewindow.state.source.CardDataState;
import com.bytedance.android.live.room.api.messagewindow.trigger.TriggerId;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CARD_MULTI_SHOW_OPT;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS29S0600000_32;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class BottomRightCommonCardHandler extends AbstractC1626050sJ6<C0AE9> {
    public final WeakReference<Context> LIZIZ;
    public final DataCenter LIZJ;
    public final InterfaceC1623930sFg LIZLLL;
    public final CommonCardServiceWidgetPresenter LJ;
    public final InterfaceC1626060sJ7 LJFF;
    public final Map<AbstractC1625090sHY, C1626160sJH> LJI;
    public final String LJII;
    public Map<Integer, C0AE9> LJIIIIZZ;
    public Disposable LJIIIZ;

    @Override // X.AbstractC1626050sJ6
    public final String LIZJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1626250sJQ
    public final InterfaceC1626060sJ7 wa() {
        return this.LJFF;
    }

    @Override // X.AbstractC1626050sJ6
    public final void LJI() {
        super.LJI();
        Disposable disposable = this.LJIIIZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC1626050sJ6
    public final void LJII() {
        Map<C784510UjG, Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>>> mapMW;
        IRoom iRoomMiddlewareRoom;
        Map<C784510UjG, Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>>> mapMW2;
        String idStr;
        IRoom iRoomMiddlewareRoom2;
        Map<MsgWindowPosition, Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>>> mapAW;
        Map<MsgWindowPosition, Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>>> mapAW2;
        Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> map;
        Map<Integer, C0AE9> bottomRightCardData;
        super.LJII();
        InterfaceC1626060sJ7 interfaceC1626060sJ7 = this.LJFF;
        if (interfaceC1626060sJ7 != null && (bottomRightCardData = interfaceC1626060sJ7.getBottomRightCardData()) != null && (!bottomRightCardData.isEmpty())) {
            this.LJIIIIZZ = bottomRightCardData;
        }
        InterfaceC1626060sJ7 interfaceC1626060sJ72 = this.LJFF;
        if (interfaceC1626060sJ72 != null) {
            interfaceC1626060sJ72.xx0(this.LJIIIIZZ);
        }
        if (!C06XN.LIZ.getValue().LIZLLL()) {
            InterfaceC1626060sJ7 interfaceC1626060sJ73 = this.LJFF;
            if (interfaceC1626060sJ73 != null && (mapAW2 = interfaceC1626060sJ73.AW()) != null && (map = mapAW2.get(MsgWindowPosition.BOTTOM_RIGHT)) != null) {
                this.LIZ = map;
            }
            InterfaceC1626060sJ7 interfaceC1626060sJ74 = this.LJFF;
            if (interfaceC1626060sJ74 != null && (mapAW = interfaceC1626060sJ74.AW()) != null) {
                mapAW.put(MsgWindowPosition.BOTTOM_RIGHT, this.LIZ);
                return;
            }
            return;
        }
        InterfaceC1626060sJ7 interfaceC1626060sJ75 = this.LJFF;
        String idStr2 = null;
        if (interfaceC1626060sJ75 != null && (mapMW2 = interfaceC1626060sJ75.mW()) != null) {
            DataCenter dataCenter = this.LIZJ;
            if (dataCenter != null && (iRoomMiddlewareRoom2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null) {
                idStr = iRoomMiddlewareRoom2.getIdStr();
            } else {
                idStr = null;
            }
            Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> map2 = mapMW2.get(new C784510UjG(idStr, MsgWindowPosition.BOTTOM_RIGHT));
            if (map2 != null) {
                this.LIZ = map2;
            }
        }
        InterfaceC1626060sJ7 interfaceC1626060sJ76 = this.LJFF;
        if (interfaceC1626060sJ76 == null || (mapMW = interfaceC1626060sJ76.mW()) == null) {
            return;
        }
        DataCenter dataCenter2 = this.LIZJ;
        if (dataCenter2 != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter2)) != null) {
            idStr2 = iRoomMiddlewareRoom.getIdStr();
        }
        mapMW.put(new C784510UjG(idStr2, MsgWindowPosition.BOTTOM_RIGHT), this.LIZ);
    }

    public final void LJIIJJI(C0AE9 c0ae9) {
        AbstractC1625090sHY first;
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(this.LJII);
            cardAlogParamsBuilder.LIZJ("hideCard");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        Integer num = c0ae9.a;
        if (num != null) {
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair = this.LIZ.get(Integer.valueOf(num.intValue()));
            if (pair != null && (first = pair.getFirst()) != null) {
                first.hide();
            }
        }
    }

    @Override // X.AbstractC1626050sJ6
    public final void LIZ(C1471830oIM commonCardEvent) {
        Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair;
        AbstractC1625090sHY first;
        String str;
        Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair2;
        AbstractC1625090sHY first2;
        CompositeDisposable compositeDisposableZu;
        Intrinsics.checkNotNullParameter(commonCardEvent, "commonCardEvent");
        super.LIZ(commonCardEvent);
        Map<Integer, C0AE9> map = this.LJIIIIZZ;
        if (map != null && map.get(Integer.valueOf(commonCardEvent.LIZIZ.LIZ)) != null && (pair2 = this.LIZ.get(Integer.valueOf(commonCardEvent.LIZIZ.LIZ))) != null && (first2 = pair2.getFirst()) != null && this.LJI.get(first2) == null) {
            this.LJI.put(first2, commonCardEvent.LIZIZ);
            InterfaceC1626060sJ7 interfaceC1626060sJ7 = this.LJFF;
            if (interfaceC1626060sJ7 != null && (compositeDisposableZu = interfaceC1626060sJ7.zu(first2, commonCardEvent)) != null && LIVE_WELFARE_CARD_MULTI_SHOW_OPT.INSTANCE.getValue().booleanValue()) {
                commonCardEvent.LIZIZ.LJI = new ALambdaS306S0300000_32(this, commonCardEvent, compositeDisposableZu, 1);
            }
        }
        C1626160sJH c1626160sJH = commonCardEvent.LIZIZ;
        if (c1626160sJH != null && c1626160sJH.LJFF != null && (pair = this.LIZ.get(Integer.valueOf(c1626160sJH.LIZ))) != null && (first = pair.getFirst()) != null) {
            C1626160sJH c1626160sJH2 = commonCardEvent.LIZIZ;
            if (c1626160sJH2 != null) {
                str = c1626160sJH2.LJFF;
            } else {
                str = null;
            }
            first.LJIJI(null, str);
        }
        LJFF(Integer.valueOf(commonCardEvent.LIZIZ.LIZ));
    }

    @Override // X.AbstractC1626050sJ6
    public final void LIZIZ(C0AE9 c0ae9) {
        AbstractC1625090sHY first;
        C1626160sJH c1626160sJH;
        Function0<Unit> function0;
        AbstractC1625090sHY first2;
        InterfaceC1626180sJJ second;
        C0AE9 c0ae92 = c0ae9;
        super.LIZIZ(c0ae92);
        Integer num = c0ae92.a;
        if (num != null) {
            int iIntValue = num.intValue();
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair = this.LIZ.get(Integer.valueOf(iIntValue));
            if (pair != null && (second = pair.getSecond()) != null) {
                second.reset();
            }
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair2 = this.LIZ.get(Integer.valueOf(iIntValue));
            if (pair2 != null && (first2 = pair2.getFirst()) != null) {
                first2.dismiss();
            }
            this.LIZ.remove(Integer.valueOf(iIntValue));
            this.LJIIIIZZ.remove(Integer.valueOf(iIntValue));
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair3 = this.LIZ.get(Integer.valueOf(iIntValue));
            if (pair3 != null && (first = pair3.getFirst()) != null) {
                if (C1624460sGX.LIZIZ() && (c1626160sJH = this.LJI.get(first)) != null && (function0 = c1626160sJH.LJI) != null) {
                    function0.invoke();
                }
                this.LJI.remove(first);
            }
        }
    }

    @Override // X.AbstractC1626050sJ6
    public final void LJIIIIZZ(InterfaceC2508409lX interfaceC2508409lX) {
        boolean z;
        AbstractC1625090sHY first;
        AbstractC1625090sHY first2;
        Observable<ICardLifecycle$State> observableLJIIJ;
        ICardLifecycle$State iCardLifecycle$StateLJ;
        C0AE9 c0ae9 = (C0AE9) interfaceC2508409lX;
        super.LJIIIIZZ(c0ae9);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(this.LJII);
            cardAlogParamsBuilder.LIZJ("recreateCard");
            cardAlogParamsBuilder.LIZ(c0ae9.toString(), "cardData");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair = this.LIZ.get(c0ae9.a);
        if (pair != null) {
            AbstractC1625090sHY first3 = pair.getFirst();
            if (first3 != null) {
                first3.dismiss();
            }
            InterfaceC1626180sJJ second = pair.getSecond();
            if (second != null) {
                second.reset();
            }
            AbstractC1625090sHY first4 = pair.getFirst();
            if (first4 != null && (iCardLifecycle$StateLJ = first4.LJ()) != null) {
                boolean zIsAtMost = iCardLifecycle$StateLJ.isAtMost(ICardLifecycle$State.Showed);
                z = true;
                if (zIsAtMost) {
                }
                LJIIJ(c0ae9, first);
            }
            first = pair.getFirst();
            LJIIJ(c0ae9, first);
        }
        z = false;
        first = null;
        disposableSubscribe = null;
        disposableSubscribe = null;
        Disposable disposableSubscribe = null;
        if (z) {
            InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ2 != null) {
                CardAlogParamsBuilder cardAlogParamsBuilder2 = new CardAlogParamsBuilder();
                cardAlogParamsBuilder2.LIZLLL(this.LJII);
                cardAlogParamsBuilder2.LIZJ("cardDelayedToDisplay");
                interfaceC1623900sFdLIZ2.LIZ(cardAlogParamsBuilder2.LIZIZ());
            }
            if (C1414400mnj.LIZ.getValue().booleanValue()) {
                Disposable disposable = this.LJIIIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                if (pair != null && (first2 = pair.getFirst()) != null && (observableLJIIJ = first2.LJIIJ()) != null) {
                    disposableSubscribe = observableLJIIJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS255S0300000_32(this, (BottomRightCommonCardHandler) c0ae9, (C0AE9) pair, (Pair<? extends AbstractC1625090sHY, ? extends InterfaceC1626180sJJ>) 3), 31), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 39), 31));
                }
                this.LJIIIZ = disposableSubscribe;
                return;
            }
            UtilityKotlinExtentionsKt.LJIIZILJ(500L, false, true, new ALambdaS306S0300000_32(this, (BottomRightCommonCardHandler) c0ae9, (C0AE9) pair, (Pair<? extends AbstractC1625090sHY, ? extends InterfaceC1626180sJJ>) 2));
            return;
        }
        if (pair != null) {
            first = pair.getFirst();
        }
        LJIIJ(c0ae9, first);
    }

    public final void LJIIJ(C0AE9 c0ae9, AbstractC1625090sHY abstractC1625090sHY) {
        int iIntValue;
        if (!C1624460sGX.LIZIZ() && abstractC1625090sHY != null) {
            this.LJI.remove(abstractC1625090sHY);
        }
        if (c0ae9 != null) {
            Map<Integer, C0AE9> map = this.LJIIIIZZ;
            if (map != null) {
                Integer num = c0ae9.a;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                map.put(Integer.valueOf(iIntValue), c0ae9);
            }
            LJIIL(c0ae9, CommonCardInitScene.ROOM_MSG);
        }
    }

    @Override // X.AbstractC1626050sJ6
    public final void LJ(C0AE9 c0ae9, CommonCardInitScene initScene) {
        InterfaceC1626180sJJ second;
        AbstractC1625090sHY first;
        ICardLifecycle$State iCardLifecycle$StateLJ;
        String str;
        AbstractC1625090sHY first2;
        int iIntValue;
        C0AE9 c0ae92 = c0ae9;
        Intrinsics.checkNotNullParameter(initScene, "initScene");
        super.LJ(c0ae92, initScene);
        if (c0ae92 != null) {
            Map<Integer, C0AE9> map = this.LJIIIIZZ;
            if (map != null) {
                Integer num = c0ae92.a;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                map.put(Integer.valueOf(iIntValue), c0ae92);
            }
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair = this.LIZ.get(c0ae92.a);
            if (pair != null && (first = pair.getFirst()) != null && (iCardLifecycle$StateLJ = first.LJ()) != null && iCardLifecycle$StateLJ.isShowOrHide()) {
                if (this.LJ != null) {
                    try {
                        InterfaceC1418990mv8 externalBrowserService = ((IMsgWindowProxyService) ServiceManager.LJIIJ(IMsgWindowProxyService.class)).getExternalBrowserService();
                        if (externalBrowserService != null) {
                            C263020ACj c263020ACj = c0ae92.d;
                            if (c263020ACj == null || (str = c263020ACj.j) == null) {
                                str = "";
                            }
                            externalBrowserService.enqueueEvent("update_bottom_right_card", new JSONObject(str));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.mes3.bu.pre.com330", "senue", "java/lang/Exception", ProfileManager.VERSION);
                        SafetyGuard.ensureNotReachHere(e.getMessage());
                    }
                }
                Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair2 = this.LIZ.get(c0ae92.a);
                if (pair2 != null && (first2 = pair2.getFirst()) != null) {
                    first2.LJIJI(c0ae92, null);
                    return;
                }
                return;
            }
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair3 = this.LIZ.get(c0ae92.a);
            if (pair3 != null && (second = pair3.getSecond()) != null) {
                second.reset();
            }
            LJIIL(c0ae92, initScene);
        }
    }

    public final void LJIIL(final C0AE9 c0ae9, CommonCardInitScene initScene) {
        C1616760s47<C1626410sJg> c1616760s47LIZ;
        int iIntValue;
        WeakReference<Context> weakReference;
        Context context;
        int iIntValue2;
        Map<String, Object> mapEl0;
        Observable<AbstractC1625410sI4> observableLJIIJJI;
        AbstractC1625090sHY first;
        Pair<String, BaseStatefulMethod.Provider> pairHs0;
        Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> pairOw0;
        Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> pairUI;
        Integer num;
        int iIntValue3;
        Map<AbstractC1625090sHY, C1626160sJH> map;
        AbstractC1625090sHY first2;
        AbstractC1625090sHY first3;
        Function0<Unit> function0;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(initScene, "initScene");
        LIZLLL(c0ae9, initScene);
        if (c0ae9 == null) {
            return;
        }
        Integer num2 = c0ae9.a;
        if (num2 != null) {
            int iIntValue4 = num2.intValue();
            final DataCenter dataCenter = this.LIZJ;
            AbstractC1626110sJC abstractC1626110sJC = new AbstractC1626110sJC(c0ae9, dataCenter) { // from class: X.0sJ9
                public final C0AE9 LIZLLL;

                @Override // X.InterfaceC1626180sJJ
                public final List<InterfaceC1626220sJN> LIZIZ() {
                    C2507109lK c2507109lK;
                    Integer num3;
                    int iIntValue5;
                    Integer num4;
                    int iIntValue6;
                    Integer num5;
                    C263020ACj c263020ACj;
                    C0AE9 c0ae92 = this.LIZLLL;
                    if (c0ae92 != null && (c263020ACj = c0ae92.d) != null) {
                        c2507109lK = c263020ACj.k;
                    } else {
                        c2507109lK = null;
                    }
                    int iIntValue7 = 0;
                    if (c2507109lK != null) {
                        List<C2505809l7> list = c2507109lK.b;
                        if (list != null) {
                            for (C2505809l7 c2505809l7 : list) {
                                DataCenter dataCenter2 = this.LIZ;
                                int i = c2505809l7.a;
                                Long l = c2505809l7.b;
                                C0AE9 c0ae93 = this.LIZLLL;
                                if (c0ae93 != null && (num5 = c0ae93.a) != null) {
                                    iIntValue6 = num5.intValue();
                                } else {
                                    iIntValue6 = 0;
                                }
                                AbstractC1626100sJB abstractC1626100sJBLIZ = C1626130sJE.LIZ(dataCenter2, i, l, iIntValue6);
                                if (abstractC1626100sJBLIZ != null) {
                                    ((ArrayList) this.LIZIZ).add(abstractC1626100sJBLIZ);
                                }
                            }
                        }
                        Map<String, String> map2 = c2507109lK.c;
                        if (map2 != null) {
                            for (Map.Entry<String, String> entry : map2.entrySet()) {
                                if (Intrinsics.areEqual(entry.getKey(), "before_ofchannel_finish")) {
                                    DataCenter dataCenter3 = this.LIZ;
                                    int value = TriggerId.EXIT_MIC_TIME_LIMIT.getValue();
                                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(entry.getValue());
                                    C0AE9 c0ae94 = this.LIZLLL;
                                    if (c0ae94 != null && (num4 = c0ae94.a) != null) {
                                        iIntValue5 = num4.intValue();
                                    } else {
                                        iIntValue5 = 0;
                                    }
                                    AbstractC1626100sJB abstractC1626100sJBLIZ2 = C1626130sJE.LIZ(dataCenter3, value, longOrNull, iIntValue5);
                                    if (abstractC1626100sJBLIZ2 != null) {
                                        ((ArrayList) this.LIZIZ).add(abstractC1626100sJBLIZ2);
                                    }
                                }
                            }
                        }
                    }
                    if (((ArrayList) this.LIZIZ).isEmpty()) {
                        DataCenter dataCenter4 = this.LIZ;
                        int value2 = TriggerId.ENTER_ROOM_TIME_LIMIT.getValue();
                        C0AE9 c0ae95 = this.LIZLLL;
                        if (c0ae95 != null && (num3 = c0ae95.a) != null) {
                            iIntValue7 = num3.intValue();
                        }
                        AbstractC1626100sJB abstractC1626100sJBLIZ3 = C1626130sJE.LIZ(dataCenter4, value2, 0L, iIntValue7);
                        if (abstractC1626100sJBLIZ3 != null) {
                            ((ArrayList) this.LIZIZ).add(abstractC1626100sJBLIZ3);
                        }
                    }
                    return this.LIZIZ;
                }

                {
                    super(dataCenter);
                    this.LIZLLL = c0ae9;
                }
            };
            abstractC1626110sJC.LIZJ = new InterfaceC1626270sJS() { // from class: X.0sJK
                @Override // X.InterfaceC1626270sJS
                public final void LIZ(Integer num3) {
                    this.LIZ.LJFF(num3);
                }
            };
            Context context2 = this.LIZIZ.get();
            if (context2 != null) {
                Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> map2 = this.LIZ;
                Integer numValueOf = Integer.valueOf(iIntValue4);
                DataCenter dataCenter2 = this.LIZJ;
                Integer num3 = c0ae9.b;
                if (num3 != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                BottomRightCommonCard bottomRightCommonCard = new BottomRightCommonCard(c0ae9, dataCenter2, iIntValue4, iIntValue3, context2, initScene);
                Integer num4 = c0ae9.e;
                boolean z = true;
                if (num4 == null || num4.intValue() != 1) {
                    z = false;
                }
                bottomRightCommonCard.j = z;
                C903430ZPm c903430ZPm = bottomRightCommonCard.k;
                if (c903430ZPm != null) {
                    Boolean bool = c0ae9.g;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    c903430ZPm.LIZ = zBooleanValue;
                }
                map2.put(numValueOf, TuplesKt.to(bottomRightCommonCard, abstractC1626110sJC));
                if (C1624460sGX.LIZIZ() && (map = this.LJI) != null) {
                    Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair = this.LIZ.get(Integer.valueOf(iIntValue4));
                    if (pair != null) {
                        first2 = pair.getFirst();
                    } else {
                        first2 = null;
                    }
                    C1626160sJH c1626160sJH = map.get(first2);
                    if (c1626160sJH != null && (function0 = c1626160sJH.LJI) != null) {
                        function0.invoke();
                    }
                    Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair2 = this.LIZ.get(Integer.valueOf(iIntValue4));
                    if (pair2 != null) {
                        first3 = pair2.getFirst();
                    } else {
                        first3 = null;
                    }
                    TypeIntrinsics.asMutableMap(map).remove(first3);
                }
            }
            abstractC1626110sJC.LIZJ();
        }
        if (Intrinsics.areEqual(c0ae9.g, Boolean.TRUE)) {
            Integer num5 = c0ae9.a;
            final AFLambdaS390S0000000_32 failCallBack = AFLambdaS390S0000000_32.get$arr$(25);
            Uri uriLIZJ = C1626040sJ5.LIZJ(c0ae9);
            if (uriLIZJ != null && (weakReference = this.LIZIZ) != null && (context = weakReference.get()) != null && this.LJ != null) {
                final Integer num6 = c0ae9.a;
                C263020ACj c263020ACj = c0ae9.d;
                if (c263020ACj != null && (num = c263020ACj.f) != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 112;
                }
                int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(iIntValue2);
                Intrinsics.checkNotNullParameter(failCallBack, "failCallBack");
                final long jCurrentTimeMillis = System.currentTimeMillis();
                HybridCard hybridCard = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).getHybridCard(context, uriLIZJ, iLJIIJ, new CommonLifecycle() { // from class: X.0sHO
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadSuccess(View view) {
                        super.onLoadSuccess(view);
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                        if (interfaceC1623900sFdLIZ != null) {
                            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                            cardAlogParamsBuilder.LIZLLL("PortraitCommonCardPresenter");
                            cardAlogParamsBuilder.LIZJ("preLoad onLoadSuccess");
                            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
                        }
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                        Integer num7 = num6;
                        if (interfaceC1623900sFdLIZ2 != null) {
                            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_load_result");
                            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
                            c1624220sG9.LIZIZ(num7, "type");
                            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Result.SUCCESS.getValue()), "result");
                            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
                        }
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ3 = C1623960sFj.LIZ();
                        Integer num8 = num6;
                        long j = jCurrentTimeMillis;
                        if (interfaceC1623900sFdLIZ3 != null) {
                            C1624220sG9 c1624220sG92 = new C1624220sG9("livesdk_common_card_load_time_cost");
                            c1624220sG92.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
                            c1624220sG92.LIZIZ(num8, "type");
                            c1624220sG92.LIZIZ(Long.valueOf(System.currentTimeMillis() - j), "cost_time");
                            interfaceC1623900sFdLIZ3.LJ(c1624220sG92.LIZ());
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadStart(View view, boolean z2) {
                        super.onLoadStart(view, z2);
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                        if (interfaceC1623900sFdLIZ != null) {
                            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                            cardAlogParamsBuilder.LIZLLL("PortraitCommonCardPresenter");
                            cardAlogParamsBuilder.LIZJ("preLoad onHybridCardLoadStart");
                            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInnerFallback(int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        super.onInnerFallback(i, errorMessage);
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                        if (interfaceC1623900sFdLIZ != null) {
                            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                            cardAlogParamsBuilder.LIZLLL("PortraitCommonCardPresenter");
                            cardAlogParamsBuilder.LIZJ("preLoad onInnerFallback");
                            cardAlogParamsBuilder.LIZ(String.valueOf(i), "errorCode");
                            cardAlogParamsBuilder.LIZ(errorMessage, "errorMessage");
                            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
                        }
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                        Integer num7 = num6;
                        if (interfaceC1623900sFdLIZ2 != null) {
                            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_load_fallback");
                            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
                            c1624220sG9.LIZIZ(num7, "type");
                            c1624220sG9.LIZIZ(String.valueOf(i), "error_code");
                            c1624220sG9.LIZIZ(errorMessage, "error_msg");
                            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadFail(View view, String str, String str2) {
                        super.onLoadFail(view, str, str2);
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                        if (interfaceC1623900sFdLIZ != null) {
                            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                            cardAlogParamsBuilder.LIZLLL("PortraitCommonCardPresenter");
                            cardAlogParamsBuilder.LIZJ("preLoad onLoadFail");
                            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
                        }
                        Function1<AbstractC1625410sI4, Unit> function1 = failCallBack;
                        AbstractC1625410sI4 abstractC1625410sI4 = new AbstractC1625410sI4() { // from class: X.0sHh
                        };
                        String strValueOf = String.valueOf(str2);
                        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                        abstractC1625410sI4.LIZIZ = strValueOf;
                        function1.invoke(abstractC1625410sI4);
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                        Integer num7 = num6;
                        if (interfaceC1623900sFdLIZ2 != null) {
                            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_load_result");
                            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
                            c1624220sG9.LIZIZ(num7, "type");
                            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Result.FAIL.getValue()), "result");
                            c1624220sG9.LIZIZ(str2, "error_msg");
                            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
                        }
                    }
                });
                if (hybridCard != null) {
                    InterfaceC1626060sJ7 interfaceC1626060sJ7 = this.LJFF;
                    if (interfaceC1626060sJ7 != null && (pairUI = interfaceC1626060sJ7.UI(new ALambdaS29S0600000_32(this, (BottomRightCommonCardHandler) num5, (Integer) hybridCard, (HybridCard) c0ae9, (C0AE9) initScene, (CommonCardInitScene) failCallBack, (Function1<? super AbstractC1625410sI4, Unit>) 0))) != null) {
                        hybridCard.registerMethod(pairUI.getFirst(), pairUI.getSecond());
                    }
                    InterfaceC1626060sJ7 interfaceC1626060sJ72 = this.LJFF;
                    if (interfaceC1626060sJ72 != null && (pairOw0 = interfaceC1626060sJ72.ow0(new ALambdaS557S0200000_32(this, c0ae9, 2))) != null) {
                        hybridCard.registerMethod(pairOw0.getFirst(), pairOw0.getSecond());
                    }
                    InterfaceC1626060sJ7 interfaceC1626060sJ73 = this.LJFF;
                    if (interfaceC1626060sJ73 != null && (pairHs0 = interfaceC1626060sJ73.Hs0()) != null) {
                        hybridCard.registerMethod(pairHs0.getFirst(), pairHs0.getSecond());
                    }
                    InterfaceC1626060sJ7 interfaceC1626060sJ74 = this.LJFF;
                    if (interfaceC1626060sJ74 != null) {
                        Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair3 = this.LIZ.get(num5);
                        if (pair3 != null && (first = pair3.getFirst()) != null) {
                            observableLJIIJJI = first.LJIIJJI();
                        } else {
                            observableLJIIJJI = null;
                        }
                        interfaceC1626060sJ74.IV(hybridCard, observableLJIIJJI);
                    }
                    InterfaceC1626060sJ7 interfaceC1626060sJ75 = this.LJFF;
                    if (interfaceC1626060sJ75 != null) {
                        mapEl0 = interfaceC1626060sJ75.el0(c0ae9, initScene);
                    } else {
                        mapEl0 = null;
                    }
                    hybridCard.load(null, mapEl0);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1623930sFg interfaceC1623930sFg = this.LIZLLL;
        if (interfaceC1623930sFg == null || (c1616760s47LIZ = interfaceC1623930sFg.LIZ(c0ae9.c, MsgWindowPosition.BOTTOM_RIGHT)) == null) {
            return;
        }
        Integer num7 = c0ae9.a;
        if (num7 != null) {
            iIntValue = num7.intValue();
        } else {
            iIntValue = 0;
        }
        c1616760s47LIZ.LIZIZ(C1626020sJ3.LIZ(iIntValue, CardDataState.SHOW, initScene));
    }

    public BottomRightCommonCardHandler(WeakReference<Context> context, DataCenter dataCenter, InterfaceC1623930sFg interfaceC1623930sFg, CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter, InterfaceC1626060sJ7 interfaceC1626060sJ7, Map<AbstractC1625090sHY, C1626160sJH> cardLifecycleMap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardLifecycleMap, "cardLifecycleMap");
        this.LIZIZ = context;
        this.LIZJ = dataCenter;
        this.LIZLLL = interfaceC1623930sFg;
        this.LJ = commonCardServiceWidgetPresenter;
        this.LJFF = interfaceC1626060sJ7;
        this.LJI = cardLifecycleMap;
        this.LJII = "BottomRightCommonCardHandler";
        this.LJIIIIZZ = new LinkedHashMap();
    }
}
