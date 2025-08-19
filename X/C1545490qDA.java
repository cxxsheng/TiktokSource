package X;

import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.resourceloaderx.GeckoXResourceLoadStrategy;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;

/* renamed from: X.0qDA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545490qDA extends AbstractC1544250qBA {
    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final IResourceLoadStrategy getResourceLoadStrategy() {
        return new GeckoXResourceLoadStrategy();
    }

    @Override // X.AbstractC1544250qBA, com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final String getGeckoAccessKey() {
        String strLIZIZ;
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null && iAdHybridServiceLIZ.getDepend() != null && (strLIZIZ = new C1545620qDN().LIZIZ()) != null) {
            return strLIZIZ;
        }
        return "";
    }
}
