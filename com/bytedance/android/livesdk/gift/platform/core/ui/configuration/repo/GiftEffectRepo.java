package com.bytedance.android.livesdk.gift.platform.core.ui.configuration.repo;

import X.C1486800ogV;
import X.C1635670sYc;
import X.C1643170ski;
import X.C1643180skj;
import X.C1644810snM;
import X.C17HY;
import X.C2480609h3;
import X.C2498909k0;
import X.C2499109k2;
import X.C2563109uM;
import Y.AFunctionS475S0100000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class GiftEffectRepo {
    public static Observable LIZ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        new C1635670sYc(c1643180skj.LIZIZ).LIZ("room_id", roomId);
        Observable map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/gift/effect_game/get_config/", TypesJVMKt.getJavaType(Reflection.typeOf(C2498909k0.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(164), 49));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LIZIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        new C1635670sYc(c1643180skj.LIZIZ).LIZ("target_user_id", userId);
        Observable map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/rare_gift/effect_switch/get/", TypesJVMKt.getJavaType(Reflection.typeOf(C2480609h3.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(165), 49));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LIZJ(String roomId, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1644810snM c1644810snM = new C1644810snM(c1643170ski.LJ);
        c1644810snM.LIZ("forbidden_switch", String.valueOf(z));
        c1644810snM.LIZ("room_id", roomId);
        Observable map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/gift/effect_game/update_config/", TypesJVMKt.getJavaType(Reflection.typeOf(C2499109k2.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(166), 49));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LIZLLL(int i, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643170ski.LIZIZ);
        c1635670sYc.LIZ("target_user_id", userId);
        c1635670sYc.LIZ("effect_switcher", Integer.valueOf(i).toString());
        Observable map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/rare_gift/effect_switch/set/", TypesJVMKt.getJavaType(Reflection.typeOf(C2563109uM.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(167), 49));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
