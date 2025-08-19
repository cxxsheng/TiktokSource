package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11lL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19636011lL implements InterfaceC19675511ri {
    public final List<C19658011ot> LIZ;
    public final boolean LIZIZ;

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public C19636011lL() {
        this(CollectionsKt__CollectionsKt.emptyList(), false);
    }

    public C19636011lL(List<C19658011ot> navInfo, boolean z) {
        Intrinsics.checkNotNullParameter(navInfo, "navInfo");
        this.LIZ = navInfo;
        this.LIZIZ = z;
    }
}
