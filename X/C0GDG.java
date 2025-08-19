package X;

import Y.AFunctionS443S0100000_9;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;
import com.ss.android.ugc.tools.repository.internal.fetcher.AbstractCukaieIterator;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GDG, reason: invalid class name */
/* loaded from: classes2.dex */
public class C0GDG extends AbstractCukaieIterator<ProviderEffect, C413550G3i, ProviderEffectModel> {
    public final Function0<C0GDR> LIZJ;
    public final String LIZLLL;
    public final String LJ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        Pair req = (Pair) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        int iIntValue = ((Number) req.getFirst()).intValue();
        C413550G3i c413550G3i = (C413550G3i) req.getSecond();
        Observable observable = LJII(iIntValue, c413550G3i).map(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(c413550G3i, 1179), 22)).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        return observable;
    }

    @Override // com.ss.android.ugc.tools.repository.internal.fetcher.AbstractCukaieIterator
    public final boolean LJFF(C413550G3i c413550G3i, C413550G3i c413550G3i2) {
        C413550G3i a = c413550G3i;
        C413550G3i b = c413550G3i2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.LIZ == b.LIZ) {
            return true;
        }
        return false;
    }

    public Single<C0D8K<ProviderEffectModel>> LJII(final int i, final C413550G3i cursorData) {
        Intrinsics.checkNotNullParameter(cursorData, "cursorData");
        Single<C0D8K<ProviderEffectModel>> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0GDL
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C0D8K<ProviderEffectModel>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C0GDR c0gdrInvoke = this.LIZ.LIZJ.invoke();
                C0GDG c0gdg = this.LIZ;
                c0gdrInvoke.LJJIL(c0gdg.LIZLLL, c0gdg.LJ, cursorData.LIZ, i, new C0GDM(emitter));
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0GDG(Function0<? extends C0GDR> effectPlatform, String providerName, String providerSource, C413550G3i startCursor) {
        super(startCursor);
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(providerSource, "providerSource");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        this.LIZJ = effectPlatform;
        this.LIZLLL = providerName;
        this.LJ = providerSource;
    }
}
