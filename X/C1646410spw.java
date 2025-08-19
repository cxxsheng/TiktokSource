package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0spw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646410spw {
    public static int LIZIZ(IProp prop) {
        Intrinsics.checkNotNullParameter(prop, "prop");
        IGift gift = prop.getGift();
        long primaryEffectId = gift.getPrimaryEffectId();
        if (gift.getId() == 0) {
            return 0;
        }
        if (GiftManagerKt.LJIIIIZZ(prop.getGift().getId(), null) == null) {
            return 1;
        }
        if (C1649690svE.LIZ(gift) && ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).Wa(gift.getPrimaryEffectId()) == null) {
            return 2;
        }
        if (C1641980sin.LJIIIIZZ(primaryEffectId)) {
            return 0;
        }
        return 3;
    }

    public static void LIZ(IProp prop, Integer num) {
        int iLIZIZ;
        long roomId;
        IRoom iRoomK6;
        Intrinsics.checkNotNullParameter(prop, "prop");
        IGift gift = prop.getGift();
        long id = gift.getId();
        long propType = prop.getPropType();
        long id2 = prop.getId();
        long primaryEffectId = gift.getPrimaryEffectId();
        if (num != null) {
            iLIZIZ = num.intValue();
        } else {
            iLIZIZ = LIZIZ(prop);
        }
        if (iLIZIZ != 0) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
                roomId = iRoomK6.getRoomId();
            } else {
                roomId = 0;
            }
            C17HY c17hy = C17HY.LIZ;
            C1643170ski c1643170ski = new C1643170ski();
            c17hy.getClass();
            C1644810snM c1644810snM = new C1644810snM(c1643170ski.LJ);
            c1644810snM.LIZ("alarm_type", Integer.valueOf(iLIZIZ).toString());
            c1644810snM.LIZ("gift_id", Long.valueOf(id).toString());
            c1644810snM.LIZ("prop_id", Long.valueOf(id2).toString());
            c1644810snM.LIZ("asset_id", Long.valueOf(primaryEffectId).toString());
            Integer num2 = 2;
            c1644810snM.LIZ("source", num2.toString());
            c1644810snM.LIZ("prop_type", Long.valueOf(propType).toString());
            c1644810snM.LIZ("room_id", Long.valueOf(roomId).toString());
            Observable observableO1 = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/props/binding_alarm/", TypesJVMKt.getJavaType(Reflection.typeOf(Unit.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableO1.compose(new C945080aal());
            if (observableCompose == null || observableCompose.subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(197), 239), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(144), 239)) == null) {
                Intrinsics.checkNotNullExpressionValue(EmptyDisposable.INSTANCE, "disposed(...)");
            }
            boolean z = C1641790siU.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("asset_id", String.valueOf(primaryEffectId));
            linkedHashMap.put("gift_id", String.valueOf(id));
            linkedHashMap.put("prop_id", String.valueOf(id2));
            linkedHashMap.put("error_code", String.valueOf(iLIZIZ));
            linkedHashMap.put("is_in_beta_testing", String.valueOf(false));
            linkedHashMap.put("source", 2);
            C1640980shB c1640980shB = new C1640980shB();
            c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
            new C406200FpX(c1640980shB.LIZ).LIZIZ(linkedHashMap);
            InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT = c1640980shB.LIZLLL;
            interfaceC1639920sfT.vi("ttlive_prop_online_status_error", c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(EmptyDisposable.INSTANCE, "disposed(...)");
    }
}
