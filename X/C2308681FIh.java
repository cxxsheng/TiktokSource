package X;

import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import com.ss.android.ugc.aweme.services.effect.IEffectService;

/* renamed from: X.1FIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308681FIh implements Supplier<IEffectService> {
    public EffectService a;

    @Override // com.google.common.base.Supplier
    public final IEffectService get() {
        if (this.a == null) {
            this.a = EffectService.getInstance();
        }
        return this.a;
    }
}
