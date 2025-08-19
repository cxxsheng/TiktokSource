package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS0S0400100_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.recharge.order.BusinessType;
import com.bytedance.android.live.recharge.platform.model.NoPasswordPayType;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17lb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21166417lb implements C07VH, InterfaceC21188417p9 {
    public final MutableLiveData<C21170417mF> a;
    public final String b;
    public int c;
    public int d;
    public long e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C21166417lb() {
        MutableLiveData<C21170417mF> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new C21170417mF(1, null, null, null, 0L, null, 124));
        this.a = mutableLiveData;
        this.b = "ExchangeDialogViewModel";
    }

    @Override // X.InterfaceC21188417p9
    public final void gW0(long j, InterfaceC21185817oj interfaceC21185817oj, boolean z, int i, int i2) {
        int i3;
        int i4;
        this.a.setValue(new C21170417mF(1, null, null, null, 0L, null, 124));
        C21078917Ua c21078917Ua = new C21078917Ua(this.b, null);
        c21078917Ua.LIZIZ("buyDiamondByExchange begin.");
        int i5 = (int) j;
        if (z) {
            i3 = i;
            i4 = i2;
        } else {
            i3 = this.c;
            i4 = this.d;
        }
        C21176517nE c21176517nE = new C21176517nE(i5, i3, i4);
        this.e = j;
        if (z) {
            this.c = i;
            this.d = i2;
        }
        InterfaceC21182517oC interfaceC21182517oCLJII = C21160317kc.LJII(C21163017l3.LIZIZ());
        C21166217lZ c21166217lZ = new C21166217lZ();
        c21166217lZ.LJIIIIZZ("gift_sendgift");
        c21166217lZ.LJI("");
        c21166217lZ.LJ("");
        C21174517mu c21174517muLJIJ = interfaceC21182517oCLJII.LJIJ(c21176517nE, new C21167817lp(c21166217lZ, (String) null, false, 0, false, false, 0, 0, (JSONObject) null, (NoPasswordPayType) null, (Map) null, 4094), BusinessType.ExchangeOnly);
        Intrinsics.checkNotNullExpressionValue(C21180417nr.LIZ(c21174517muLJIJ.LJ, true).filter(new C21185617oh()).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new AObjectS0S0400100_43(c21174517muLJIJ, this, j, interfaceC21185817oj, c21078917Ua, 2), 339)), "subscribe(...)");
    }
}
