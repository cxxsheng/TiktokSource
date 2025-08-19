package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ImA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480550ImA extends AbstractC480560ImB {
    public final String LIZ;

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        return "https://webcast-open.amemv.com";
    }

    public C480550ImA(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = appId;
    }
}
