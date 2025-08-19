package com.bytedance.android.live.messagewindow.framework.handler;

import X.AbstractC1625090sHY;
import X.AbstractC1626050sJ6;
import X.C06XN;
import X.C0AE7;
import X.C1471830oIM;
import X.C1624460sGX;
import X.C1626160sJH;
import X.C784510UjG;
import X.InterfaceC1623930sFg;
import X.InterfaceC1626060sJ7;
import X.InterfaceC1626180sJJ;
import android.content.Context;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CARD_MULTI_SHOW_OPT;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TopRightCommonCardHandler extends AbstractC1626050sJ6<C0AE7> {
    public final WeakReference<Context> LIZIZ;
    public final DataCenter LIZJ;
    public final InterfaceC1623930sFg LIZLLL;
    public final InterfaceC1626060sJ7 LJ;
    public final Map<AbstractC1625090sHY, C1626160sJH> LJFF;
    public Map<Integer, C0AE7> LJI;
    public final String LJII;

    @Override // X.AbstractC1626050sJ6
    public final String LIZJ() {
        return this.LJII;
    }

    @Override // X.AbstractC1626050sJ6
    public final void LJI() {
        super.LJI();
    }

    @Override // X.InterfaceC1626250sJQ
    public final InterfaceC1626060sJ7 wa() {
        return this.LJ;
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
        Map<Integer, C0AE7> mapJq0;
        super.LJII();
        InterfaceC1626060sJ7 interfaceC1626060sJ7 = this.LJ;
        if (interfaceC1626060sJ7 != null && (mapJq0 = interfaceC1626060sJ7.Jq0()) != null && (!mapJq0.isEmpty())) {
            this.LJI = mapJq0;
        }
        InterfaceC1626060sJ7 interfaceC1626060sJ72 = this.LJ;
        if (interfaceC1626060sJ72 != null) {
            interfaceC1626060sJ72.Wc0(this.LJI);
        }
        if (!C06XN.LIZ.getValue().LIZLLL()) {
            InterfaceC1626060sJ7 interfaceC1626060sJ73 = this.LJ;
            if (interfaceC1626060sJ73 != null && (mapAW2 = interfaceC1626060sJ73.AW()) != null && (map = mapAW2.get(MsgWindowPosition.TOP_RIGHT)) != null) {
                this.LIZ = map;
            }
            InterfaceC1626060sJ7 interfaceC1626060sJ74 = this.LJ;
            if (interfaceC1626060sJ74 != null && (mapAW = interfaceC1626060sJ74.AW()) != null) {
                mapAW.put(MsgWindowPosition.TOP_RIGHT, this.LIZ);
                return;
            }
            return;
        }
        InterfaceC1626060sJ7 interfaceC1626060sJ75 = this.LJ;
        String idStr2 = null;
        if (interfaceC1626060sJ75 != null && (mapMW2 = interfaceC1626060sJ75.mW()) != null) {
            DataCenter dataCenter = this.LIZJ;
            if (dataCenter != null && (iRoomMiddlewareRoom2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null) {
                idStr = iRoomMiddlewareRoom2.getIdStr();
            } else {
                idStr = null;
            }
            Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> map2 = mapMW2.get(new C784510UjG(idStr, MsgWindowPosition.TOP_RIGHT));
            if (map2 != null) {
                this.LIZ = map2;
            }
        }
        InterfaceC1626060sJ7 interfaceC1626060sJ76 = this.LJ;
        if (interfaceC1626060sJ76 == null || (mapMW = interfaceC1626060sJ76.mW()) == null) {
            return;
        }
        DataCenter dataCenter2 = this.LIZJ;
        if (dataCenter2 != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter2)) != null) {
            idStr2 = iRoomMiddlewareRoom.getIdStr();
        }
        mapMW.put(new C784510UjG(idStr2, MsgWindowPosition.TOP_RIGHT), this.LIZ);
    }

    @Override // X.AbstractC1626050sJ6
    public final void LIZ(C1471830oIM commonCardEvent) {
        AbstractC1625090sHY first;
        CompositeDisposable compositeDisposableZu;
        Intrinsics.checkNotNullParameter(commonCardEvent, "commonCardEvent");
        super.LIZ(commonCardEvent);
        Map<Integer, C0AE7> map = this.LJI;
        if (map != null && map.get(Integer.valueOf(commonCardEvent.LIZIZ.LIZ)) != null) {
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair = this.LIZ.get(Integer.valueOf(commonCardEvent.LIZIZ.LIZ));
            if (pair != null && (first = pair.getFirst()) != null && this.LJFF.get(first) == null) {
                this.LJFF.put(first, commonCardEvent.LIZIZ);
                InterfaceC1626060sJ7 interfaceC1626060sJ7 = this.LJ;
                if (interfaceC1626060sJ7 != null && (compositeDisposableZu = interfaceC1626060sJ7.zu(first, commonCardEvent)) != null && LIVE_WELFARE_CARD_MULTI_SHOW_OPT.INSTANCE.getValue().booleanValue()) {
                    commonCardEvent.LIZIZ.LJI = new ALambdaS306S0300000_32(this, commonCardEvent, compositeDisposableZu, 3);
                }
            }
            LJFF(Integer.valueOf(commonCardEvent.LIZIZ.LIZ));
        }
    }

    @Override // X.AbstractC1626050sJ6
    public final void LIZIZ(C0AE7 c0ae7) {
        AbstractC1625090sHY first;
        C1626160sJH c1626160sJH;
        Function0<Unit> function0;
        AbstractC1625090sHY first2;
        InterfaceC1626180sJJ second;
        C0AE7 c0ae72 = c0ae7;
        super.LIZIZ(c0ae72);
        Integer num = c0ae72.b;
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
            this.LJI.remove(Integer.valueOf(iIntValue));
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair3 = this.LIZ.get(Integer.valueOf(iIntValue));
            if (pair3 != null && (first = pair3.getFirst()) != null) {
                if (C1624460sGX.LIZIZ() && (c1626160sJH = this.LJFF.get(first)) != null && (function0 = c1626160sJH.LJI) != null) {
                    function0.invoke();
                }
                this.LJFF.remove(first);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0167  */
    @Override // X.AbstractC1626050sJ6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C0AE7 r14, com.bytedance.android.live.room.api.messagewindow.model.CommonCardInitScene r15) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.messagewindow.framework.handler.TopRightCommonCardHandler.LJ(java.lang.Object, com.bytedance.android.live.room.api.messagewindow.model.CommonCardInitScene):void");
    }

    public TopRightCommonCardHandler(WeakReference context, DataCenter dataCenter, InterfaceC1623930sFg interfaceC1623930sFg, InterfaceC1626060sJ7 interfaceC1626060sJ7, Map cardLifecycleMap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardLifecycleMap, "cardLifecycleMap");
        this.LIZIZ = context;
        this.LIZJ = dataCenter;
        this.LIZLLL = interfaceC1623930sFg;
        this.LJ = interfaceC1626060sJ7;
        this.LJFF = cardLifecycleMap;
        this.LJI = new LinkedHashMap();
        this.LJII = "TopRightCommonCardHandler";
    }
}
