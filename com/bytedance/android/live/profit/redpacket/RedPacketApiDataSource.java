package com.bytedance.android.live.profit.redpacket;

import X.C1486800ogV;
import X.C1643170ski;
import X.C1643180skj;
import X.C17HY;
import X.C17SY;
import X.C21045617Hf;
import X.C21074517Si;
import X.C21075517Ss;
import X.C21075617St;
import X.C21248617yr;
import Y.AFunctionS475S0100000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.live.profit.redpacket.model.IMetaDescription;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class RedPacketApiDataSource {
    public static final /* synthetic */ int LIZ = 0;

    public static Single LIZ(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        long roomId = room.getRoomId();
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        c1643170ski.LIZ(C21045617Hf.a);
        String value = String.valueOf(roomId);
        Intrinsics.checkNotNullParameter(value, "value");
        c1643170ski.LJ.put("room_id", value);
        Observable map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/luckybox/short_touch/", TypesJVMKt.getJavaType(Reflection.typeOf(Unit.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(54), 28));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Single singleSingleOrError = RxUtilKt.LJ(map).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        return singleSingleOrError;
    }

    public static Single LIZIZ(long j) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        c1643180skj.LIZIZ("room_id", String.valueOf(j));
        Single singleSingleOrError = RxUtilKt.LJ(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/luckybox/box/list/", TypesJVMKt.getJavaType(Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(ILuckyBoxResponseData.class)))), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ)).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(55), 28)).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        return singleSingleOrError;
    }

    public static C17SY LIZJ(ILuckyBoxResponseData iLuckyBoxResponseData) {
        Intrinsics.checkNotNullParameter(iLuckyBoxResponseData, "<this>");
        C21075617St c21075617StLIZLLL = RedPacketUtilsKt.LIZLLL();
        C21075617St c21075617StLJ = RedPacketUtilsKt.LJ();
        C21075617St c21075617St = new C21075617St(iLuckyBoxResponseData.getSendTime());
        C21075617St c21075617StLIZ = C21075517Ss.LIZ(iLuckyBoxResponseData.getDelayTime());
        C21075617St c21075617StLIZLLL2 = c21075617St.LIZLLL(c21075617StLIZ);
        C21075617St c21075617StLIZLLL3 = c21075617StLIZLLL2.LIZLLL(C21075517Ss.LIZ(iLuckyBoxResponseData.getDisplayDuration()));
        String boxIdStr = iLuckyBoxResponseData.getBoxIdStr();
        int boxStatus = iLuckyBoxResponseData.getBoxStatus();
        C21075617St c21075617StLIZLLL4 = c21075617StLIZLLL.LIZLLL(c21075617StLIZLLL2.LIZJ(c21075617StLJ));
        C21075617St c21075617StLIZLLL5 = c21075617StLIZLLL.LIZLLL(c21075617StLIZLLL3.LIZJ(c21075617StLJ));
        IBaseUser user = iLuckyBoxResponseData.getUser();
        if (user == null) {
            user = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
        }
        iLuckyBoxResponseData.getPriority();
        int boxType = iLuckyBoxResponseData.getBoxType();
        long businessType = iLuckyBoxResponseData.getBusinessType();
        int diamondCount = (int) iLuckyBoxResponseData.getDiamondCount();
        List<IMetaDescription> descriptionList = iLuckyBoxResponseData.getDescriptionList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(descriptionList, 10));
        for (IMetaDescription iMetaDescription : descriptionList) {
            arrayList.add(new C21074517Si(iMetaDescription.getImage(), iMetaDescription.getText(), iMetaDescription.getGiftId(), iMetaDescription.getNumber()));
        }
        C17SY c17sy = new C17SY(boxIdStr, boxStatus, c21075617St, c21075617StLIZ, c21075617StLIZLLL4, c21075617StLIZLLL5, user, boxType, businessType, diamondCount, arrayList, RedPacketDataSource.API, iLuckyBoxResponseData.isRiskyOwner(), iLuckyBoxResponseData.getActivityId(), iLuckyBoxResponseData.getJoinFrozenDuration(), iLuckyBoxResponseData.getBizExtra(), iLuckyBoxResponseData);
        Map<String, Long> map = c17sy.LJIIZILJ;
        map.put("local_time", Long.valueOf(c21075617StLIZLLL.a));
        map.put("server_time", Long.valueOf(c21075617StLJ.a));
        c17sy.LJIJ = c17sy.LIZIZ;
        return c17sy;
    }
}
