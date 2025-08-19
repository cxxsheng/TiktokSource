package com.bytedance.android.ad.sdk.api.settings;

import X.InterfaceC19567611aJ;
import X.InterfaceC19585311dA;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public final class DeviceModelScoreSettingsHolder extends AbsGsonModelSettingsAdapter<JsonObject> {
    public static final DeviceModelScoreSettingsHolder INSTANCE = new DeviceModelScoreSettingsHolder();

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final String getSettingsKey() {
        return "device_model_score";
    }

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public final Class<JsonObject> getSettingsModelClass() {
        return JsonObject.class;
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
