package X;

import Y.AOSubscribeS361S0200000_9;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413450G2y implements InterfaceC413460G2z {
    public final String LIZ;
    public final C0GU1 LIZIZ;

    @Override // X.InterfaceC413460G2z
    public final Observable<CategoryEffectModel> LIZLLL(C413880G4p req) {
        Intrinsics.checkNotNullParameter(req, "req");
        Observable<CategoryEffectModel> observableCreate = Observable.create(new AOSubscribeS361S0200000_9(this, req, 6));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public C413450G2y(C0GU1 effectPlatform, String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.LIZ = panel;
        this.LIZIZ = effectPlatform;
    }
}
