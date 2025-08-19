package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.fluent2.net.FluentRepository;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AE9, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AE9<Item, Response, RequestParam> extends C1AE7<Item, Response, RequestParam, C1AE9<Item, Response, RequestParam>> {
    public final C1AE6<Item, Response, RequestParam> LIZ(Function1<? super C1AEK<Item>, Unit> uiBuilder) {
        Intrinsics.checkNotNullParameter(uiBuilder, "uiBuilder");
        C1AE6<Item, Response, RequestParam> c1ae6 = new C1AE6<>(this.LIZ, this.LIZIZ);
        c1ae6.LIZJ = this.LIZJ;
        c1ae6.LIZLLL = this.LIZLLL;
        c1ae6.LJ = this.LJ;
        c1ae6.LJFF = this.LJFF;
        c1ae6.LJI = this.LJI;
        C1AEK c1aek = new C1AEK();
        uiBuilder.invoke(c1aek);
        Function1<? super Item, Boolean> function1 = c1aek.LIZ;
        if (function1 != null) {
            C1AEA<Item> c1aea = c1aek.LJ;
            C18EO<Item> c18eo = c1aek.LIZIZ;
            c1aea.getClass();
            c1aea.LIZ = function1;
            c1aea.LIZIZ = c18eo;
        }
        Function1<? super List<? extends Item>, C01FC> function12 = c1aek.LIZJ;
        if (function12 != null) {
            C1AEA<Item> c1aea2 = c1aek.LJ;
            c1aea2.getClass();
            c1aea2.LIZJ = function12;
        }
        c1aek.LJ.LIZ(c1aek.LIZLLL);
        C1AEA<Item> c1aea3 = c1aek.LJ;
        if ((!((ArrayList) c1aea3.LJII).isEmpty()) && (!((ArrayList) c1aea3.LJIIIIZZ).isEmpty())) {
            throw new IllegalStateException("registerHolder and registryFragmentProvider can't called at the same time");
        }
        ((ArrayList) c1aea3.LJII).isEmpty();
        c1ae6.LJII = new C1AE8<>(c1aea3.LIZJ, c1aea3.LIZ, c1aea3.LIZIZ, c1aea3.LIZLLL, c1aea3.LJ, c1aea3.LJFF, c1aea3.LJI, c1aea3.LJIIIZ, c1aea3.LJIIJ, c1aea3.LJII, c1aea3.LJIIIIZZ);
        return c1ae6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1AE9(LifecycleOwner lifecycleOwner, FluentRepository<Item, Response, RequestParam> repository) {
        super(lifecycleOwner, repository);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
    }
}
