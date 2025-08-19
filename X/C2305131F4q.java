package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305131F4q {
    public final WeakReference<Object> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C2305131F4q(C2305121F4p c2305121F4p, WeakReference<Object> node, String topActivityHash, String topFragmentHash, String str) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(topActivityHash, "topActivityHash");
        Intrinsics.checkNotNullParameter(topFragmentHash, "topFragmentHash");
        this.LIZ = node;
        this.LIZIZ = topActivityHash;
        this.LIZJ = topFragmentHash;
        this.LIZLLL = str;
        this.LJ = C2305121F4p.LIZ(node.get(), str);
    }
}
