package com.bytedance.android.livesdk.chatroom.viewmodule.shortterm;

import X.AbstractC1627210sKy;
import X.AbstractC1627740sLp;
import X.C1430760nE7;
import X.C1486070ofK;
import X.C1519305qO;
import X.C1627190sKw;
import X.C1627200sKx;
import X.C1627220sKz;
import X.C1627230sL0;
import X.C1627450sLM;
import X.C1689206ch;
import X.C1713006gX;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1627490sLQ;
import X.InterfaceC1702406ep;
import Y.AActionS415S0200000_32;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.TiltedIconTemplate;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rank.model.PopularCardResponse;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes27.dex */
public final class PopularCardIconModel extends AbstractC1627740sLp<AbstractC1627210sKy> {
    public PopularCardIconModel() {
        super(C1627230sL0.LIZ, ShortTermIndicatorConfig.ElementType.PopularCard.typeId);
    }

    @Override // X.AbstractC1627750sLq
    public final void LJJIIJ() {
        IMessageManager value;
        long id;
        long jLongValue;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        IBaseUser owner;
        String idString;
        Long longOrNull;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value3;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        ALambdaS889S0100000_5 aLambdaS889S0100000_5 = new ALambdaS889S0100000_5(this, 102);
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJFF.LJIIL()) != null) {
            value = interfaceC1702406epLJIIL.getValue();
            if (value != null) {
                value.addMessageListener(MessageType.POPULAR_CARD_MESSAGE.getIntType(), new C1627200sKx(aLambdaS889S0100000_5));
            }
        } else {
            value = null;
        }
        Disposable disposableLIZ = Disposables.LIZ(new AActionS415S0200000_32(value, aLambdaS889S0100000_5, 7));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        LJIJI(disposableLIZ);
        InterfaceC1591810rPs interfaceC1591810rPsLJFF2 = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF2 != null && (room2 = interfaceC1591810rPsLJFF2.getRoom()) != null && (value3 = room2.getValue()) != null) {
            id = value3.getId();
        } else {
            id = 0;
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJFF3 = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF3 != null && (room = interfaceC1591810rPsLJFF3.getRoom()) != null && (value2 = room.getValue()) != null && (owner = value2.getOwner()) != null && (idString = owner.getIdString()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(idString)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        if (id != 0 && jLongValue != 0) {
            C1713006gX.LIZLLL().getClass();
            Observable<C1430760nE7<PopularCardResponse, Extra>> observableObserveOn = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).queryPopularCardInfo(id, jLongValue, 0L, 1L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            Disposable disposableLJIIJ = RxUtilKt.LJIIJ(observableObserveOn, "PopularCardIconModel", new ALambdaS916S0100000_32(this, 197));
            Intrinsics.checkNotNullExpressionValue(disposableLJIIJ, "subscribeOnErrorTrace(...)");
            LJIJI(disposableLJIIJ);
        }
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void onClick() {
        String ownerUserIdString;
        String idStr;
        C1519305qO c1519305qO;
        int i;
        String idStr2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String ownerUserIdString2;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        InterfaceC1162204Zt<IRoom> room3;
        IRoom value3;
        InterfaceC1162204Zt<IRoom> room4;
        IRoom value4;
        C1627190sKw c1627190sKw = new SSettingKey<String>() { // from class: X.0sKw
            {
                String str;
                if (LiveFlavorUtils.isDouyin) {
                    str = "https://webcast.amemv.com/falcon/webcast_douyin/page/popularity_card/popularity_card_effective/index.html";
                } else {
                    str = "https://webcast.ixigua.com/falcon/webcast_xigua/page/popularity_card/popularity_card_effective/index.html";
                }
            }
        };
        String value5 = c1627190sKw.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        if (value5.length() == 0) {
            return;
        }
        String value6 = c1627190sKw.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        UrlBuilder urlBuilder = new UrlBuilder(value6);
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, null);
        String str = "";
        if (interfaceC1591810rPsLJFF == null || (room4 = interfaceC1591810rPsLJFF.getRoom()) == null || (value4 = room4.getValue()) == null || (ownerUserIdString = value4.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        urlBuilder.addParam("anchor_id", ownerUserIdString);
        InterfaceC1591810rPs interfaceC1591810rPsLJFF2 = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF2 == null || (room3 = interfaceC1591810rPsLJFF2.getRoom()) == null || (value3 = room3.getValue()) == null || (idStr = value3.getIdStr()) == null) {
            idStr = "";
        }
        urlBuilder.addParam("room_id", idStr);
        IUser iUser = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LIZ;
        Intrinsics.checkNotNullExpressionValue(iUser, "getCurrentUser(...)");
        urlBuilder.addParam("user_id", iUser.getIdString());
        String strBuild = urlBuilder.build();
        if (LiveFlavorUtils.isDouyin) {
            i = 2;
            c1519305qO = new C1519305qO(strBuild, "", 17, 280, 253, 2);
        } else {
            i = 2;
            c1519305qO = new C1519305qO(strBuild, "", 17, 280, 233, 2);
        }
        c1519305qO.LJII = false;
        RxBus.LIZJ().LIZ(c1519305qO);
        Pair[] pairArr = new Pair[i];
        InterfaceC1591810rPs interfaceC1591810rPsLJFF3 = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF3 == null || (room2 = interfaceC1591810rPsLJFF3.getRoom()) == null || (value2 = room2.getValue()) == null || (idStr2 = value2.getIdStr()) == null) {
            idStr2 = "";
        }
        pairArr[0] = TuplesKt.to("room_id", idStr2);
        InterfaceC1591810rPs interfaceC1591810rPsLJFF4 = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF4 != null && (room = interfaceC1591810rPsLJFF4.getRoom()) != null && (value = room.getValue()) != null && (ownerUserIdString2 = value.getOwnerUserIdString()) != null) {
            str = ownerUserIdString2;
        }
        pairArr[1] = TuplesKt.to("anchor_id", str);
        C2359291HGy.LIZLLL().sendLog("popular_card_icon_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final InterfaceC1627490sLQ LJIIIIZZ(Object state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C1627220sKz) {
            TiltedIconTemplate tiltedIconTemplate = new TiltedIconTemplate(getContext());
            tiltedIconTemplate.setContentView(LJIILIIL(26.0f, 32.0f, R.drawable.__res_0x7f087015));
            tiltedIconTemplate.setContentRightMargin(UtilityKotlinExtentionsKt.LJIIJ(9));
            tiltedIconTemplate.setContentTopMargin(UtilityKotlinExtentionsKt.LJIIJ(6));
            return tiltedIconTemplate;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final C1627450sLM LJIJJ(Object obj, Object obj2) {
        AbstractC1627210sKy state = (AbstractC1627210sKy) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OqM
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        if ((state instanceof C1627220sKz) && !(obj2 instanceof C1627220sKz)) {
            if (!value.booleanValue() || !((C1627220sKz) state).LIZIZ) {
                return new C1627450sLM(LJIILIIL(80.0f, 96.0f, R.drawable.__res_0x7f087016), 0L, 6);
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void LJJII(Object obj, Object obj2, InterfaceC1627490sLQ interfaceC1627490sLQ) {
        AbstractC1627210sKy curState = (AbstractC1627210sKy) obj2;
        Intrinsics.checkNotNullParameter(curState, "curState");
        if (curState instanceof C1627220sKz) {
            LJIIJ((((C1627220sKz) curState).LIZ * 1000) - System.currentTimeMillis(), null, C1627230sL0.LIZ, null);
        }
    }
}
