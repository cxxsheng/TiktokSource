package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580020MiD {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Map<String, List<Integer>> LIZJ;
    public final Function1<String, Boolean> LIZLLL;

    public C580020MiD(Map map, Function1 encryptUserNameFuc) {
        Intrinsics.checkNotNullParameter(encryptUserNameFuc, "encryptUserNameFuc");
        this.LIZ = true;
        this.LIZIZ = true;
        this.LIZJ = map;
        this.LIZLLL = encryptUserNameFuc;
    }
}
