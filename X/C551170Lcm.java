package X;

import com.ss.android.ugc.aweme.detail.ultra.config.style.DefaultTopNavigationStyle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lcm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551170Lcm {
    public C551220Lcr LIZ = new C551220Lcr(true, true);
    public final boolean LIZIZ = true;
    public final C550700Lc1 LIZJ = new C550700Lc1(0);
    public C0LOW LIZLLL = new DefaultTopNavigationStyle(null, null, 3);
    public C0LOW LJ = C546340LOb.LIZ;
    public InterfaceC551310Ld0 LJFF = C551230Lcs.a;
    public List<? extends C0LOV> LJI = CollectionsKt__CollectionsKt.emptyList();
    public final boolean LJII = true;
    public C551210Lcq LJIIIIZZ = new C551210Lcq();
    public final C034C LJIIIZ = new C034C(0);

    public final void LIZ(Function1<? super C551190Lco, Unit> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C551190Lco c551190Lco = new C551190Lco();
        config.invoke(c551190Lco);
        this.LJIIIIZZ = new C551210Lcq(c551190Lco.LIZ, c551190Lco.LIZIZ, c551190Lco.LIZJ);
    }
}
