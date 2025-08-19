package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Im3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480480Im3 extends AbstractC480500Im5 {
    public final String LIZ;
    public final String LIZIZ;

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        return "https://webcast-open.amemv.com";
    }

    public C480480Im3(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = appId;
        this.LIZIZ = ProfileManager.VERSION;
    }
}
