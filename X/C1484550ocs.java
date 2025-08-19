package X;

import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.0ocs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484550ocs extends C1449260nhx<IPkAudienceLinkOutService> implements InterfaceC953630aoY {
    public C1484550ocs() {
        super(ServiceManager.LJIIJ(IPkAudienceLinkOutService.class));
    }

    @Override // X.InterfaceC953630aoY
    public final C1484600ocx getPkLinkUserInfoCenter() {
        InterfaceC317180COr pkLinkUserInfoCenter = ((IPkAudienceLinkOutService) this.LIZ).getPkLinkUserInfoCenter();
        if (pkLinkUserInfoCenter != null) {
            return new C1484600ocx(pkLinkUserInfoCenter);
        }
        return null;
    }
}
