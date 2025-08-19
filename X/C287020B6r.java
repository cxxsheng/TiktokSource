package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287020B6r extends C287040B6t {
    public final String LIZIZ;
    public boolean LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C287020B6r(String title, String disableMsg, boolean z) {
        super(title);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(disableMsg, "disableMsg");
        this.LIZIZ = disableMsg;
        this.LIZJ = z;
    }
}
