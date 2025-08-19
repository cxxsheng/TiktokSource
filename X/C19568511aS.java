package X;

import com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.11aS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19568511aS extends AbsGsonModelSettingsAdapter<C2060807vX> {
    public static final C19568511aS LIZ = new C19568511aS();

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final String getSettingsKey() {
        return "bda_mannor_settings_android";
    }

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final Class<C2060807vX> getSettingsModelClass() {
        return C2060807vX.class;
    }

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final InterfaceC19585311dA obtainSettingsManager() {
        InterfaceC19567611aJ interfaceC19567611aJ = (InterfaceC19567611aJ) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(InterfaceC19567611aJ.class));
        if (interfaceC19567611aJ == null) {
            return null;
        }
        return interfaceC19567611aJ.LIZ();
    }
}
