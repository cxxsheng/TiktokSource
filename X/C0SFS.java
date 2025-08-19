package X;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFS, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SFS {
    public static final int[] LJFF = {360, 640};
    public final String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final ArrayList<C719950S5u> LIZLLL;
    public final Lazy LJ;

    public C0SFS(List list, String str) {
        this.LIZ = str;
        this.LIZIZ = list;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZJ = string;
        this.LIZLLL = new ArrayList<>();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 106));
    }
}
