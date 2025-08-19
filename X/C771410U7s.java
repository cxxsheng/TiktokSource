package X;

import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U7s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771410U7s {
    public final String LIZ;
    public final boolean LIZIZ;
    public final GenericTemplate LIZJ;
    public final C0U6I LIZLLL;
    public final C771160U6t LJ;
    public final C0U6P LJFF;
    public List<C0U82> LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public C771410U7s(String processPath, GenericTemplate applyModel, C0U6I commonConfig, C771160U6t c771160U6t, C0U6P c0u6p, int i) {
        c771160U6t = (i & 16) != 0 ? null : c771160U6t;
        c0u6p = (i & 32) != 0 ? null : c0u6p;
        Intrinsics.checkNotNullParameter(processPath, "processPath");
        Intrinsics.checkNotNullParameter(applyModel, "applyModel");
        Intrinsics.checkNotNullParameter(commonConfig, "commonConfig");
        this.LIZ = processPath;
        this.LIZIZ = true;
        this.LIZJ = applyModel;
        this.LIZLLL = commonConfig;
        this.LJ = c771160U6t;
        this.LJFF = c0u6p;
        this.LJI = null;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 411));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 410));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 409));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 412));
    }
}
