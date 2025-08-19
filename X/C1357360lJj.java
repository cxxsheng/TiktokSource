package X;

import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357360lJj implements InterfaceC1357460lJt {
    public final Function0<C0GDR> LIZ;
    public final Function0<InterfaceC413950G4w> LIZIZ;
    public Function0<? extends InterfaceC1358270lLC<Effect, C318960CVn>> LIZJ;
    public final boolean LIZLLL;

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0lFb] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0GDq] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0lJn] */
    @Override // X.InterfaceC1357460lJt
    public final C1357210lJU create() {
        ?? r7 = new InterfaceC1357230lJW(this.LIZ) { // from class: X.0lJn
            public final Function0<C0GDR> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                this.LIZ = effectPlatform;
            }

            @Override // X.InterfaceC1357230lJW
            public final boolean LIZ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                return this.LIZ.invoke().LJIJJ(effect);
            }
        };
        C1357600lK7 c1357600lK7 = new C1357600lK7(r7, new ALambdaS860S0100000_29(this, 1260));
        Function0<? extends InterfaceC1358270lLC<Effect, C318960CVn>> function0 = this.LIZJ;
        if (function0 != null) {
            c1357600lK7.addDownloadObserver(function0.invoke());
        }
        return new C1357210lJU(this.LIZIZ.invoke(), new Object(this.LIZ) { // from class: X.0lFb
            public final Function0<C0GDR> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                this.LIZ = effectPlatform;
            }
        }, new InterfaceC1354250lEi<Effect>(this.LIZLLL, this.LIZ) { // from class: X.0GDq
            public final Function0<C0GDR> LIZ;
            public final int LIZIZ;
            public final boolean LIZJ;

            @Override // X.InterfaceC1354250lEi
            public final ICukaieRawDataFixedIterator<Effect, CategoryEffectModel> LIZ(C1354750lFW listMeta) {
                Intrinsics.checkNotNullParameter(listMeta, "listMeta");
                Function0<C0GDR> function02 = this.LIZ;
                String str = listMeta.LIZJ;
                int i = this.LIZIZ;
                String str2 = listMeta.LIZLLL;
                if (str2 == null) {
                    str2 = "";
                }
                return new C416150GDi(function02, str, i, new C0GDE(0, 0, "", true, str2), this.LIZJ);
            }

            {
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                this.LIZ = effectPlatform;
                this.LIZIZ = 75;
                this.LIZJ = z;
            }
        }, new C1357290lJc(r7, c1357600lK7), c1357600lK7, r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1357360lJj(Function0<? extends C0GDR> effectPlatform, Function0<? extends InterfaceC413950G4w> listMetaFetcherProvider) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(listMetaFetcherProvider, "listMetaFetcherProvider");
        this.LIZ = effectPlatform;
        this.LIZIZ = listMetaFetcherProvider;
        this.LIZLLL = true;
    }
}
