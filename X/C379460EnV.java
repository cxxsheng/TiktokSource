package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379460EnV extends AbstractC379480EnX {
    public static final /* synthetic */ int LJFF = 0;
    public final boolean LIZ;
    public final List<String> LIZIZ;
    public List<C379380EnN> LIZJ = CollectionsKt__CollectionsKt.emptyList();
    public boolean LIZLLL;
    public boolean LJ;

    public final void LIZ(List<C379380EnN> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZJ = list;
    }

    public C379460EnV(boolean z, List list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
