package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9X, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B9X {
    public final C2204601B9z LIZ;
    public final boolean LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;
    public final Function1<Aweme, UrlModel> LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final Map<String, Integer[]> LJIIIIZZ;
    public final C608702Iw<C2226908hE> LJIIIZ;

    public /* synthetic */ C1B9X() {
        this(new C2204601B9z(0), true, null, false, null, false, false, false, MapsKt__MapsKt.emptyMap(), new C608702Iw(null, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1B9X(C2204601B9z sizeRuleConfig, boolean z, Integer num, boolean z2, Function1<? super Aweme, ? extends UrlModel> function1, boolean z3, boolean z4, boolean z5, Map<String, Integer[]> coverRoundRadius, C608702Iw<C2226908hE> sectionModelTransformer) {
        Intrinsics.checkNotNullParameter(sizeRuleConfig, "sizeRuleConfig");
        Intrinsics.checkNotNullParameter(coverRoundRadius, "coverRoundRadius");
        Intrinsics.checkNotNullParameter(sectionModelTransformer, "sectionModelTransformer");
        this.LIZ = sizeRuleConfig;
        this.LIZIZ = z;
        this.LIZJ = num;
        this.LIZLLL = z2;
        this.LJ = function1;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
        this.LJIIIIZZ = coverRoundRadius;
        this.LJIIIZ = sectionModelTransformer;
    }
}
