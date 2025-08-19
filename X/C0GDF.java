package X;

import Y.AFunctionS443S0100000_9;
import com.ss.android.ugc.tools.repository.internal.fetcher.AbstractCukaieIterator;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GDF, reason: invalid class name */
/* loaded from: classes2.dex */
public class C0GDF extends AbstractCukaieIterator<InfoStickerEffect, C413560G3j, InfoStickerListModel> {
    public final Function0<C0GDR> LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;

    public Single LJII(final C413560G3j cursorData) {
        Intrinsics.checkNotNullParameter(cursorData, "cursorData");
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0GDI
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C0D8K<InfoStickerListModel>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C0GDR c0gdrInvoke = this.LIZ.LIZJ.invoke();
                C0GDF c0gdf = this.LIZ;
                c0gdrInvoke.LJJJLIIL(c0gdf.LIZLLL, c0gdf.LJ, c0gdf.LJFF, null, Integer.valueOf(cursorData.LIZ), new C0GDJ(emitter));
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        Pair req = (Pair) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        ((Number) req.getFirst()).intValue();
        C413560G3j c413560G3j = (C413560G3j) req.getSecond();
        Observable observable = LJII(c413560G3j).map(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(c413560G3j, 1180), 23)).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        return observable;
    }

    @Override // com.ss.android.ugc.tools.repository.internal.fetcher.AbstractCukaieIterator
    public final boolean LJFF(C413560G3j c413560G3j, C413560G3j c413560G3j2) {
        C413560G3j a = c413560G3j;
        C413560G3j b = c413560G3j2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.LIZ == b.LIZ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0GDF(Function0<? extends C0GDR> effectPlatform, int i, String creationId, String imageUri, C413560G3j startCursor) {
        super(startCursor);
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        this.LIZJ = effectPlatform;
        this.LIZLLL = i;
        this.LJ = creationId;
        this.LJFF = imageUri;
    }
}
