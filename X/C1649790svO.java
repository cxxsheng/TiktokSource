package X;

import Y.AConsumerS119S0100000_32;
import Y.AObjectS125S0000000_32;
import Y.AObjectS323S0100000_32;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649790svO implements C07VH, C17W3 {
    public final InterfaceC1642330sjM a;
    public final CompositeDisposable b;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
    }

    @Override // X.C17W3
    public final void LJIILL() {
        this.b.add(RxBus.LIZJ().LIZIZ(C04MW.class).subscribe(new AConsumerS119S0100000_32((Object) new AObjectS323S0100000_32(this, 22), 438)));
        LIZIZ(C1645230so2.class);
        LIZIZ(C1647920ssN.class);
    }

    public C1649790svO(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
        this.b = new CompositeDisposable();
    }

    public final <T> void LIZIZ(Class<T> cls) {
        this.b.add(RxBus.LIZJ().LIZIZ(cls).subscribe(new AConsumerS119S0100000_32((Object) new AObjectS323S0100000_32(this, 23), 439), new AConsumerS119S0100000_32((Object) new AObjectS125S0000000_32(5), 440)));
    }

    public final void LIZLLL(C1645230so2 c1645230so2) {
        String str = (String) C21105217bj.LIZJ.getValue(null, C21105217bj.LIZ[1]);
        if (!TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put("previous_gift_id", String.valueOf(c1645230so2.LJII));
            map.put("previous_gift_money", String.valueOf(c1645230so2.LJIIIIZZ));
            map.put("previous_pay_money", String.valueOf(c1645230so2.LJIIJ));
            map.put("money_diff", String.valueOf(c1645230so2.LJI));
            String str2 = c1645230so2.LJIIJJI;
            str2.toString();
            map.put("previous_gift_type", str2);
            map.put("diamond", String.valueOf(c1645230so2.LJIIL));
            map.put("is_protrait", String.valueOf(this.a.LJJJJZI()));
            ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(this.a.getContext(), C1636420sZp.LIZ(str, map));
        }
    }

    public final void LIZJ(C1645230so2 c1645230so2) {
        String str;
        String str2;
        boolean z;
        String str3;
        Map linkedHashMap;
        String str4 = c1645230so2.LJIILJJIL;
        if (str4 == null || str4.length() <= 0) {
            str4 = "live_detail";
        }
        String str5 = c1645230so2.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str5, "getChargeReason(...)");
        String str6 = "";
        if (!TextUtils.equals(c1645230so2.LIZJ, "gift_guide")) {
            str = "";
        } else {
            str = "guide";
        }
        if (!TextUtils.equals(c1645230so2.LIZJ, "gift_guide")) {
            str2 = "";
        } else {
            str2 = "call";
        }
        long j = c1645230so2.LJI;
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        int i = c1645230so2.LJFF;
        long j2 = c1645230so2.LJII;
        int i2 = c1645230so2.LJIIIZ;
        long j3 = c1645230so2.LJIIIIZZ;
        long j4 = c1645230so2.LJIIJ;
        if (TextUtils.isEmpty(c1645230so2.LJIIJJI)) {
            str3 = "";
        } else {
            str3 = c1645230so2.LJIIJJI;
        }
        Intrinsics.checkNotNull(str3);
        Map<String, String> map = c1645230so2.LJIILLIIL;
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        C21155217jn c21155217jn = new C21155217jn(true, str5, str4, j, z, i, 0, str, str2, new C21150017ix((String) null, str3, j4, j3, j2, i2, new C1647620srt((Map<String, String>) linkedHashMap), 129), null, c1645230so2.LJIILL, null, 29760);
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.LJIIJ(IRechargeService.class);
        Context context = this.a.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        iRechargeService.showRechargeDialogFragment(context, c21155217jn, (InterfaceC21151817jF) null);
        String str7 = c1645230so2.LJIIZILJ;
        if (str7 == null) {
            str7 = "";
        }
        String str8 = c1645230so2.LJIILJJIL;
        if (str8 == null) {
            str8 = "";
        }
        String str9 = c1645230so2.LIZIZ;
        if (str9 == null) {
            str9 = "";
        }
        String str10 = c1645230so2.LIZLLL;
        if (str10 == null) {
            str10 = "";
        }
        long j5 = c1645230so2.LJI;
        long j6 = c1645230so2.LJII;
        long j7 = c1645230so2.LJIIIIZZ;
        int i3 = c1645230so2.LJFF;
        String str11 = c1645230so2.LJIILL;
        if (str11 == null) {
            str11 = "";
        }
        String str12 = c1645230so2.LJIJ;
        if (str12 != null) {
            str6 = str12;
        }
        C21155417jp.LJIILIIL(str7, str8, str9, str10, j5, j6, j7, i3, str11, str6, null, 3072);
    }
}
