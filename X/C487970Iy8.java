package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487970Iy8 extends AbstractC488000IyB {
    public final C487950Iy6 LIZ;

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        return "https://webcast-open.amemv.com";
    }

    public C487970Iy8(C487950Iy6 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }
}
