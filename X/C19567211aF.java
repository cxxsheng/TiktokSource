package X;

import com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;

/* renamed from: X.11aF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19567211aF extends AbsGsonModelSettingsAdapter<C1542440q8F> {
    public static final C19567211aF LIZ = new C19567211aF();

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final String getSettingsKey() {
        return "bda_sif_settings_android";
    }

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final Class<C1542440q8F> getSettingsModelClass() {
        return C1542440q8F.class;
    }

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final InterfaceC19585311dA obtainSettingsManager() {
        InterfaceC19567611aJ interfaceC19567611aJ = (InterfaceC19567611aJ) BDASdkServiceManager.Companion.getService(InterfaceC19567611aJ.class, null);
        if (interfaceC19567611aJ == null) {
            return null;
        }
        return interfaceC19567611aJ.LIZ();
    }
}
