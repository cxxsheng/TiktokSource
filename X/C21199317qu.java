package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.recharge.platform.core.config.RechargeConfigKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21199317qu implements C07VH, InterfaceC18542077x {
    public InterfaceC21199717qy a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS521S0100000_43(this, 14));

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        this.a = new C21199417qv() { // from class: X.17qt
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
            @Override // X.C21199417qv, X.InterfaceC21199717qy
            public final C21199517qw create() {
                C21199517qw c21199517qwCreate = super.create();
                c21199517qwCreate.LIZ(RechargeConfigKey.KEY_CASH_EXCHANGE_REBATE, Boolean.TRUE);
                RechargeConfigKey rechargeConfigKey = RechargeConfigKey.KEY_RECHARGE_SUPPORT_COMBINED_PAY;
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                c21199517qwCreate.LIZ(rechargeConfigKey, Boolean.valueOf(((Boolean) callScope.getCallResult().value).booleanValue()));
                c21199517qwCreate.LIZIZ.put(InterfaceC21190017pP.class, new C21167317lk());
                c21199517qwCreate.LIZIZ.put(InterfaceC18544077z.class, new C17O4());
                c21199517qwCreate.LIZIZ.put(AnonymousClass0780.class, new C21200817r9());
                return c21199517qwCreate;
            }
        };
    }

    @Override // X.InterfaceC18542077x
    public final <T extends AnonymousClass0783> T LJJJLZIJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C21199517qw c21199517qw = (C21199517qw) this.b.getValue();
        c21199517qw.getClass();
        Object value = MapsKt__MapsKt.getValue(c21199517qw.LIZIZ, clazz);
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type T of com.bytedance.android.live.recharge.platform.core.config.RechargeConfigStore.getStrategy");
        return (T) value;
    }

    public final <V> V LJJLIIIJLLLLLLLZ(RechargeConfigKey key, V v) {
        Intrinsics.checkNotNullParameter(key, "key");
        C21199517qw c21199517qw = (C21199517qw) this.b.getValue();
        c21199517qw.getClass();
        V v2 = (V) c21199517qw.LIZ.get(key);
        if (v2 != null) {
            return v2;
        }
        return v;
    }
}
