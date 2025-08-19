package X;

import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.filter.services.impl.FilterComponentService;

/* renamed from: X.0RE8, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RE8 extends FilterComponentService {
    public boolean LJIIIZ;
    public String LJIIIIZZ = "filtercomposer";
    public final C0RE7 LJIIJ = new Supplier() { // from class: X.0RE7
        @Override // com.google.common.base.Supplier
        public final Object get() {
            return this.a.LJIIIIZZ;
        }
    };

    @Override // com.ss.android.ugc.aweme.filter.services.impl.FilterComponentService, X.C0RIT
    public final Supplier<String> LIZIZ() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.filter.services.impl.FilterComponentService
    public final boolean LJII() {
        return this.LJIIIZ;
    }
}
