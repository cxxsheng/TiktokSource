package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546390LOg {
    public final boolean LIZ;
    public final C546370LOe LIZIZ;
    public final C546220LNp LIZJ;
    public final C546230LNq LIZLLL;
    public final List<C0LOB> LJ;

    public /* synthetic */ C546390LOg() {
        this(false, new C546370LOe(), new C546220LNp(), new C546230LNq(), CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C546390LOg(boolean z, C546370LOe refreshConfig, C546220LNp preloadConfig, C546230LNq diggConfig, List<? extends C0LOB> components) {
        Intrinsics.checkNotNullParameter(refreshConfig, "refreshConfig");
        Intrinsics.checkNotNullParameter(preloadConfig, "preloadConfig");
        Intrinsics.checkNotNullParameter(diggConfig, "diggConfig");
        Intrinsics.checkNotNullParameter(components, "components");
        this.LIZ = z;
        this.LIZIZ = refreshConfig;
        this.LIZJ = preloadConfig;
        this.LIZLLL = diggConfig;
        this.LJ = components;
    }
}
