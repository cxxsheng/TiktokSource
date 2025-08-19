package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368910lcM {
    public final C1369010lcW LIZ;

    public C1368910lcM(C1369010lcW filterBoxDetailViewConfigure, int i) {
        Object filterBoxMasterViewConfigure;
        if ((i & 1) != 0) {
            filterBoxMasterViewConfigure = new Object() { // from class: X.0lcN
            };
        } else {
            filterBoxMasterViewConfigure = null;
        }
        filterBoxDetailViewConfigure = (i & 2) != 0 ? new C1369010lcW(0, 31) : filterBoxDetailViewConfigure;
        Intrinsics.checkNotNullParameter(filterBoxMasterViewConfigure, "filterBoxMasterViewConfigure");
        Intrinsics.checkNotNullParameter(filterBoxDetailViewConfigure, "filterBoxDetailViewConfigure");
        this.LIZ = filterBoxDetailViewConfigure;
    }
}
