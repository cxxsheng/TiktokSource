package X;

import com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.11dD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19585611dD extends AbsGsonModelSettingsAdapter<C12WA> {
    public static final C19585611dD LIZ = new C19585611dD();

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final String getSettingsKey() {
        return "bda_applink_sdk";
    }

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final Class<C12WA> getSettingsModelClass() {
        return C12WA.class;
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
