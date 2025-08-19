package X;

import Y.AConsumerS91S0100000_3;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1905807Rt {
    public static final PluginProperty<Integer> LIZ = new PluginProperty<>("live_anchor_asr_auth_status", 0);
    public static final PluginProperty<C2432709Yk> LIZIZ = new PluginProperty<>("live_anchor_asr_switch_status", new C2432709Yk());

    @JvmStatic
    public static final C2432709Yk LIZIZ() {
        C2432709Yk c2432709YkLIZ = LIZIZ.LIZ();
        Intrinsics.checkNotNullExpressionValue(c2432709YkLIZ, "getValue(...)");
        return c2432709YkLIZ;
    }

    public static boolean LIZJ() {
        Integer numLIZ;
        PluginProperty<Integer> pluginProperty = LIZ;
        Integer numLIZ2 = pluginProperty.LIZ();
        if ((numLIZ2 != null && numLIZ2.intValue() == 0) || ((numLIZ = pluginProperty.LIZ()) != null && numLIZ.intValue() == 1)) {
            return true;
        }
        return false;
    }

    public static C07TL LIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (LIZJ()) {
            PluginProperty<C2432709Yk> pluginProperty = LIZIZ;
            if (pluginProperty.LIZ().a == 1) {
                z = true;
            } else {
                z = false;
            }
            if (pluginProperty.LIZ().b == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (pluginProperty.LIZ().c == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (pluginProperty.LIZ().d == 1) {
                z4 = true;
            }
            return new C07TL(z, z2, z3, z4);
        }
        return new C07TL(false, false, false, false);
    }

    @JvmStatic
    public static final void LJ(int i) {
        PluginProperty<Integer> pluginProperty = LIZ;
        Integer numLIZ = pluginProperty.LIZ();
        if (numLIZ == null || numLIZ.intValue() != i) {
            C289910BHu.LJ(pluginProperty, Integer.valueOf(i));
            RxBus.LIZJ().LIZ(LIZ());
        }
    }

    @JvmStatic
    public static final void LJFF(C2432709Yk c2432709Yk) {
        C2432709Yk c2432709Yk2;
        if (c2432709Yk == null) {
            c2432709Yk2 = new C2432709Yk();
        } else {
            c2432709Yk2 = c2432709Yk;
        }
        PluginProperty<C2432709Yk> pluginProperty = LIZIZ;
        if (!Intrinsics.areEqual(pluginProperty.LIZ(), c2432709Yk2)) {
            C289910BHu.LJ(pluginProperty, c2432709Yk);
            RxBus.LIZJ().LIZ(LIZ());
        }
    }

    @JvmStatic
    public static final Disposable LIZLLL(Function1 action, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.invoke(LIZ());
        if (z) {
            Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C07TL.class).subscribe(new AConsumerS91S0100000_3(action, 506));
            Intrinsics.checkNotNull(disposableSubscribe);
            return disposableSubscribe;
        }
        Disposable disposableSubscribe2 = RxBus.LIZJ().registerCurrently(C07TL.class).subscribe(new AConsumerS91S0100000_3(action, 506));
        Intrinsics.checkNotNull(disposableSubscribe2);
        return disposableSubscribe2;
    }
}
