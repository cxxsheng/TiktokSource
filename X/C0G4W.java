package X;

import Y.AOSubscribeS193S0300000_9;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0G4W, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G4W extends AbstractFetcher<Unit, C0G4X, C0G4X, List<? extends String>> {
    public final String LIZ;
    public final C0GDR LIZIZ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertKeyActual(Object req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable<List<? extends String>> requestActual(C0G4X c0g4x) {
        C0G4X req = c0g4x;
        Intrinsics.checkNotNullParameter(req, "req");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = req.LIZ.getEffectId();
        if (C0RQX.LJIJI(req.LIZ)) {
            objectRef.element = String.valueOf(req.LIZ.getEffect_source_id());
        }
        Observable<List<? extends String>> observableCreate = Observable.create(new AOSubscribeS193S0300000_9(this, objectRef, req, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertValActual(Object req, Object resp) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(resp, "resp");
        return req;
    }

    public C0G4W(C0GDR effectPlatform, String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.LIZ = panel;
        this.LIZIZ = effectPlatform;
    }
}
