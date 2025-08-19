package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700310RSg implements C0RVK<Effect> {
    public final Effect LIZ;
    public final int LIZIZ;
    public final RequestSource LIZJ;
    public final Bundle LIZLLL;
    public final Boolean LJ;

    @Override // X.C0RVK
    public final Effect getSticker() {
        return this.LIZ;
    }

    public C700310RSg(Effect effect, int i, RequestSource requestSource, Bundle bundle, Boolean bool, int i2) {
        bundle = (i2 & 8) != 0 ? null : bundle;
        bool = (i2 & 16) != 0 ? Boolean.FALSE : bool;
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        this.LIZ = effect;
        this.LIZIZ = i;
        this.LIZJ = requestSource;
        this.LIZLLL = bundle;
        this.LJ = bool;
    }
}
