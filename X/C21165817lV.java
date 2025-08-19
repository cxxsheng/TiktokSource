package X;

import Y.ACListenerS262S0200000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS471S0100000_39;
import Y.AObjectS130S0000000_39;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.17lV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21165817lV implements C07VH {
    public final InterfaceC21154117jc a;
    public final InterfaceC21145717iG b;
    public final C21152117jI c;
    public final C21152017jH d;
    public final C21152417jL e;
    public final Lazy f;

    @Override // X.C07VH
    public final void onStop() {
    }

    public final Context getContext() {
        return (Context) this.f.getValue();
    }

    public final void LIZ() {
        DisposableKt.bind(((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().observeWallet().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 154), 338), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 155), 341)), this.e.LJ);
        ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().sync("recharge");
    }

    @Override // X.C07VH
    public final void onStart() {
        C21158117kG c21158117kG = this.e.LJI;
        Intrinsics.checkNotNullParameter(c21158117kG, "<this>");
        Observable observableFlatMap = C21180417nr.LIZ(new C21159617kV(c21158117kG, new AObjectS130S0000000_39(0)), true).flatMap(new AFunctionS471S0100000_39((Object) new AObjectS130S0000000_39(1), 18));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        DisposableKt.bind(observableFlatMap.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 156), 342)), this.e.LJ);
        DisposableKt.bind(this.a.LJJJJJL(new AObjectS521S0100000_43(this, 99)), this.e.LJ);
    }

    public final void LIZIZ(String str) {
        int i;
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "prompt");
        String string = JSONObjectProtectorUtils.getString(jSONObject, "Prompt");
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "ButtonList");
        if (jSONArray.length() == 0) {
            C21198317qk.LIZIZ(string, 0);
            return;
        }
        if (jSONArray.length() == 1) {
            i = 1;
        } else {
            i = 2;
        }
        C1456850nuC c1456850nuC = new C1456850nuC(getContext(), i);
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJI = string;
        c1456860nuD.LJII = 17;
        c1456860nuD.LJIJJ = false;
        c1456860nuD.LIZJ = R.layout.__res_0x7f0d3a91;
        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, 0);
        if (jSONArray.length() == 1) {
            c1456850nuC.LJIIIIZZ(JSONObjectProtectorUtils.getString(jSONObject2, "Text"), new ACListenerS262S0200000_43(this, jSONObject2, 0));
        } else {
            c1456850nuC.LIZLLL(JSONObjectProtectorUtils.getString(jSONObject2, "Text"), new ACListenerS262S0200000_43(this, jSONObject2, 1));
            JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, 1);
            c1456850nuC.LJFF(JSONObjectProtectorUtils.getString(jSONObject3, "Text"), new ACListenerS262S0200000_43(this, jSONObject3, 2));
        }
        c1456850nuC.LJIIIZ();
    }

    public final void LIZJ(JSONObject jSONObject, DialogInterface dialogInterface) {
        String string = JSONObjectProtectorUtils.getString(jSONObject, "Type");
        if (Intrinsics.areEqual(string, "cancel")) {
            dialogInterface.dismiss();
            return;
        }
        if (!Intrinsics.areEqual(string, "link")) {
            return;
        }
        InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
        Context context = getContext();
        String string2 = JSONObjectProtectorUtils.getString(jSONObject, "LynxSchema");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        interfaceC824070WEg.S(context, string2);
        dialogInterface.dismiss();
    }

    public final void LIZLLL(Order order, String str) {
        if (TextUtils.isEmpty(str)) {
            C21198317qk.LIZ(R.string.__res_0x7f11a9b0, 0);
        } else {
            C21198317qk.LIZIZ(str, 0);
        }
        C21155417jp.LJIIJ(order, this.e.LIZ);
        C21159317kS.LIZ(this.e, false);
        C21159317kS.LIZIZ(this.e, false);
    }

    public C21165817lV(InterfaceC21154117jc dynamicRechargePanelProvider, InterfaceC21145717iG walletBalanceService, C21152117jI panelDataUseCase, C21152017jH noPasswordPanelService, C21152417jL panelContext) {
        Intrinsics.checkNotNullParameter(dynamicRechargePanelProvider, "dynamicRechargePanelProvider");
        Intrinsics.checkNotNullParameter(walletBalanceService, "walletBalanceService");
        Intrinsics.checkNotNullParameter(panelDataUseCase, "panelDataUseCase");
        Intrinsics.checkNotNullParameter(noPasswordPanelService, "noPasswordPanelService");
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        this.a = dynamicRechargePanelProvider;
        this.b = walletBalanceService;
        this.c = panelDataUseCase;
        this.d = noPasswordPanelService;
        this.e = panelContext;
        this.f = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(162));
    }
}
