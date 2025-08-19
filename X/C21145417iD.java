package X;

import X.C1486800ogV;
import X.C15979067i;
import X.C1636420sZp;
import X.C1645230so2;
import X.C1646460sq1;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC1649800svP;
import X.InterfaceC824070WEg;
import android.content.Context;
import com.bytedance.android.live.recharge.deal.Entrance;
import com.bytedance.android.live.recharge.deal.FetchFrom;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Single;
import io.reactivex.functions.BiConsumer;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17iD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21145417iD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Context context) {
        final long j = 0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(null, "url");
        Intrinsics.checkNotNullParameter(null, "sendGiftType");
        Entrance entrance = Entrance.Recharge;
        FetchFrom fetchFrom = FetchFrom.RechargePanel;
        InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
        Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
        Single<InterfaceC1649800svP> singleLJJJJZ = ((InterfaceC21145517iE) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(InterfaceC21145517iE.class))).LJJJJZ(new C21144217i1(0L, entrance, fetchFrom));
        final String str = null;
        final Function2<InterfaceC1649800svP, Throwable, Unit> function2 = new Function2<InterfaceC1649800svP, Throwable, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.core.utils.ShowRechargeHelper$openRecommendRechargeDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1649800svP interfaceC1649800svP, Throwable th) {
                InterfaceC1649800svP interfaceC1649800svP2 = interfaceC1649800svP;
                if (interfaceC1649800svP2 != null && interfaceC1649800svP2.LIZ() != null) {
                    Context context2 = context;
                    String url = str;
                    long j2 = j;
                    long j3 = j;
                    long j4 = j;
                    long j5 = j;
                    String sendGiftType = str;
                    long j6 = j;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(sendGiftType, "sendGiftType");
                    HashMap map = new HashMap();
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                    map.put("previous_gift_id", String.valueOf(j2));
                    map.put("previous_gift_money", String.valueOf(j3));
                    map.put("previous_pay_money", String.valueOf(j4));
                    map.put("money_diff", String.valueOf(j5));
                    map.put("previous_gift_type", sendGiftType);
                    map.put("diamond", String.valueOf(j6));
                    map.put("charge_reason", "gift");
                    Boolean boolValueOf = null;
                    boolean z = true;
                    if (((Number) C1646460sq1.LJIIIIZZ.getValue(null, C1646460sq1.LIZ[6])).intValue() != 1) {
                        z = false;
                    }
                    map.put("dark_mode", String.valueOf(z));
                    if (interfaceC1642330sjM != null) {
                        boolValueOf = Boolean.valueOf(interfaceC1642330sjM.LJJJJZI());
                    }
                    map.put("is_protrait", String.valueOf(boolValueOf));
                    ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(context2, C1636420sZp.LIZIZ(url, map));
                } else {
                    Context context3 = context;
                    String url2 = str;
                    long j7 = j;
                    long j8 = j;
                    long j9 = j;
                    long j10 = j;
                    String sendGiftType2 = str;
                    long j11 = j;
                    Intrinsics.checkNotNullParameter(context3, "context");
                    Intrinsics.checkNotNullParameter(url2, "url");
                    Intrinsics.checkNotNullParameter(sendGiftType2, "sendGiftType");
                    RxBus.LIZJ().LIZ(new C1645230so2("gift", "", j7, j8, j9, j10, sendGiftType2, j11, false));
                }
                return Unit.INSTANCE;
            }
        };
        singleLJJJJZ.doOnEvent(new BiConsumer(function2) { // from class: X.17iF
            public final /* synthetic */ Function2 a;

            {
                Intrinsics.checkNotNullParameter(function2, "function");
                this.a = function2;
            }

            @Override // io.reactivex.functions.BiConsumer
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                this.a.invoke(obj, obj2);
            }
        }).subscribe();
    }
}
