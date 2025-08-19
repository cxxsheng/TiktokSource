package com.bytedance.android.ad.rewarded.settings;

import X.InterfaceC19567611aJ;
import X.InterfaceC19585311dA;
import com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public final class BDARSettingsManager extends AbsGsonModelSettingsAdapter<BDARSettingsModel> {
    public static final BDARSettingsManager INSTANCE = new BDARSettingsManager();

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final String getSettingsKey() {
        return "bdar_sdk_settings";
    }

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final Class<BDARSettingsModel> getSettingsModelClass() {
        return BDARSettingsModel.class;
    }

    public final BDARSettingsModel getSettings() {
        return get();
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
