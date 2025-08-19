package X;

import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357430lJq extends AbstractC1357660lKD<String, Unit> implements InterfaceC1357550lK2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1357430lJq(final Function0<? extends C0GDR> effectPlatform) {
        new InterfaceC1357700lKH<ProviderEffect, RESULT, INFO>(effectPlatform) { // from class: X.0lKD
            public final Function0<C0GDR> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                this.LIZ = effectPlatform;
            }

            @Override // X.InterfaceC1357700lKH
            public final void LIZIZ(ProviderEffect providerEffect, InterfaceC1357730lKK callback) {
                ProviderEffect key = providerEffect;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ.invoke().LJ(key, new C1357710lKI((C1357740lKL) callback, key, this));
            }
        };
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
    }
}
