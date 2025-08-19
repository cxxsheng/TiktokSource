package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F87, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F87 {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Function3<String, Long, Boolean, Unit> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1F87(String path, long j, String tag, boolean z, Function3<? super String, ? super Long, ? super Boolean, Unit> block) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ = path;
        this.LIZIZ = j;
        this.LIZJ = tag;
        this.LIZLLL = z;
        this.LJ = block;
    }
}
