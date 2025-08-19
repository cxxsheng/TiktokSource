package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21337418Vl implements InterfaceC374620Efh {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final C18VI LIZJ;

    public C21337418Vl() {
        this(false, false, null, null, null, 31);
    }

    public C21337418Vl(boolean z, boolean z2, String adType, String topViewType, C18VI c18vi, int i) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        adType = (i & 4) != 0 ? "UnKnown" : adType;
        topViewType = (i & 8) != 0 ? "UnKnown" : topViewType;
        c18vi = (i & 16) != 0 ? null : c18vi;
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(topViewType, "topViewType");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = c18vi;
    }
}
