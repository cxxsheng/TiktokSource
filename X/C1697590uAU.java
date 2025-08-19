package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697590uAU {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public long LIZLLL;
    public final String LJ;
    public long LJFF;
    public String LJI;
    public String LJII;
    public final List<Aweme> LJIIIIZZ;
    public final Lazy LJIIIZ;

    public C1697590uAU(String eventType, String str, String requestSeriesId, String str2, String str3, long j, long j2, String str4) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(requestSeriesId, "requestSeriesId");
        this.LIZ = eventType;
        this.LIZIZ = str;
        this.LIZJ = requestSeriesId;
        this.LIZLLL = j;
        this.LJ = str2;
        this.LJFF = j2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS331S0000000_33.get$arr$(775));
    }
}
