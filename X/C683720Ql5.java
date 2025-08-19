package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ql5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683720Ql5 {
    public final List<String> LIZ;
    public final boolean LIZIZ;
    public final CharSequence LIZJ;
    public int LIZLLL;

    public C683720Ql5(CharSequence tag, List permissionList, boolean z) {
        Intrinsics.checkNotNullParameter(permissionList, "permissionList");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = permissionList;
        this.LIZIZ = z;
        this.LIZJ = tag;
        this.LIZLLL = -1;
    }
}
