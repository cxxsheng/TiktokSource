package com.bytedance.android.livesdk.livecommerce.ability;

import X.AbstractC624930OWi;
import X.C0OSP;
import X.InterfaceC2346711Gmo;
import X.InterfaceC623520OQx;
import X.InterfaceC624390OUg;
import X.InterfaceC624900OWf;
import X.InterfaceC624920OWh;
import X.InterfaceC624960OWl;
import android.content.Context;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveAtomicAbilityCenter implements InterfaceC624920OWh {
    public final LiveDynamicContext LIZ;
    public final ConcurrentHashMap<String, AbstractC624930OWi<?>> LIZIZ;
    public volatile boolean LIZJ;

    @Override // X.InterfaceC624920OWh
    public final InterfaceC624960OWl getAbility() {
        return this.LIZIZ.get("add_cart");
    }

    @Override // X.InterfaceC624920OWh
    public final void LIZIZ() {
        try {
            this.LIZIZ.remove("show_promotion_card_guide");
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.abi.liv492", "unr1abi1", "java/lang/NullPointerException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public LiveAtomicAbilityCenter(LiveDynamicContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    @Override // X.InterfaceC624920OWh
    public final <R extends AbstractC624930OWi<?>> R get(String abilityName) {
        Intrinsics.checkNotNullParameter(abilityName, "abilityName");
        if (!this.LIZJ) {
            InterfaceC624900OWf interfaceC624900OWf = this.LIZ.LIZ;
            synchronized (this) {
                if (interfaceC624900OWf != null) {
                    if (!this.LIZJ) {
                        for (Map.Entry<String, AbstractC624930OWi<?>> entry : interfaceC624900OWf.LIZ().entrySet()) {
                            LIZJ(entry.getKey(), entry.getValue());
                        }
                        this.LIZJ = true;
                    }
                }
            }
        }
        if (!this.LIZJ) {
            return null;
        }
        AbstractC624930OWi<?> abstractC624930OWi = this.LIZIZ.get(abilityName);
        if (!(abstractC624930OWi instanceof AbstractC624930OWi)) {
            return null;
        }
        return (R) abstractC624930OWi;
    }

    @Override // X.InterfaceC624920OWh
    public final void LIZJ(String abilityName, AbstractC624930OWi<?> ability) {
        Intrinsics.checkNotNullParameter(abilityName, "abilityName");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZIZ.put(abilityName, ability);
    }

    @Override // X.InterfaceC624920OWh
    public final <T> void LIZLLL(Context context, C0OSP<T> action, InterfaceC624390OUg interfaceC624390OUg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        if (interfaceC624390OUg != null) {
            interfaceC624390OUg.LIZ(new ALambdaS288S0300000_14(this, (LiveAtomicAbilityCenter) context, (Context) action, 2));
        } else {
            LIZ(context, action, null, null, null);
        }
    }

    @Override // X.InterfaceC624920OWh
    public final <T> void LIZ(Context context, C0OSP<T> action, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        AbstractC624930OWi abstractC624930OWi = get(action.LIZIZ);
        if ((abstractC624930OWi instanceof AbstractC624930OWi) && abstractC624930OWi != null) {
            abstractC624930OWi.LIZ(context, action.LIZJ, obj, interfaceC623520OQx, interfaceC2346711Gmo);
        }
    }
}
