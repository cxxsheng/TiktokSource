package X;

import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GDH, reason: invalid class name */
/* loaded from: classes2.dex */
public class C0GDH extends C0GDG {
    public final String LJFF;

    @Override // X.C0GDG
    public final Single<C0D8K<ProviderEffectModel>> LJII(final int i, final C413550G3i cursorData) {
        Intrinsics.checkNotNullParameter(cursorData, "cursorData");
        Single<C0D8K<ProviderEffectModel>> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0GDK
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C0D8K<ProviderEffectModel>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C0GDR c0gdrInvoke = this.LIZ.LIZJ.invoke();
                C0GDH c0gdh = this.LIZ;
                String str = c0gdh.LJFF;
                String str2 = c0gdh.LIZLLL;
                String str3 = c0gdh.LJ;
                c0gdrInvoke.LJJJ(str, str2, cursorData.LIZ, i, str3, new C0GDN(emitter));
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GDH(Function0<? extends C0GDR> effectPlatform, String providerName, String providerSource, String query, C413550G3i startCursor) {
        super(effectPlatform, providerName, providerSource, startCursor);
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(providerSource, "providerSource");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        this.LJFF = query;
    }
}
