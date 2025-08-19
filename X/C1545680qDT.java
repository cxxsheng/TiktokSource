package X;

import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.resourceloaderx.GeckoXResourceLoadStrategy;

/* renamed from: X.0qDT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545680qDT extends AbstractC1544250qBA {
    @Override // X.AbstractC1544250qBA, com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final String getGeckoAccessKey() {
        return "2240075df776751327a0f078f51a39e6";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final IResourceLoadStrategy getResourceLoadStrategy() {
        return new GeckoXResourceLoadStrategy();
    }
}
