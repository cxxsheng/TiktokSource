package X;

import com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.11dC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19585511dC extends AbsGsonModelSettingsAdapter<C1248940iUr> {
    public static final C19585511dC LIZ = new C19585511dC();

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final String getSettingsKey() {
        return "bda_sdk_runtime_settings";
    }

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final Class<C1248940iUr> getSettingsModelClass() {
        return C1248940iUr.class;
    }

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final InterfaceC19585311dA obtainSettingsManager() {
        InterfaceC19567611aJ interfaceC19567611aJ = (InterfaceC19567611aJ) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(InterfaceC19567611aJ.class));
        if (interfaceC19567611aJ != null) {
            return interfaceC19567611aJ.LIZ();
        }
        return null;
    }
}
