package com.bytedance.android.ad.sdk.api.settings;

import X.InterfaceC19585311dA;
import X.InterfaceC21387518gA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public abstract class AbsGsonModelSettingsAdapter<T> implements InterfaceC21387518gA {
    public volatile InterfaceC19585311dA settingsManager;
    public volatile T settingsModel;

    public abstract String getSettingsKey();

    public abstract Class<T> getSettingsModelClass();

    public abstract InterfaceC19585311dA obtainSettingsManager();

    @Override // X.InterfaceC21387518gA
    public void onSettingsUpdateFail(int i, String str, Throwable th) {
    }

    public final synchronized T get() {
        if (this.settingsModel == null) {
            updateSettingsModel();
        }
        return this.settingsModel;
    }

    public final InterfaceC19585311dA getSettingsManager() {
        if (this.settingsManager == null) {
            InterfaceC19585311dA interfaceC19585311dAObtainSettingsManager = obtainSettingsManager();
            if (interfaceC19585311dAObtainSettingsManager != null) {
                interfaceC19585311dAObtainSettingsManager.LIZ(this);
            } else {
                interfaceC19585311dAObtainSettingsManager = null;
            }
            this.settingsManager = interfaceC19585311dAObtainSettingsManager;
        }
        return this.settingsManager;
    }

    private final void updateSettingsModel() {
        String strOptString;
        JSONObject settings;
        try {
            InterfaceC19585311dA settingsManager = getSettingsManager();
            if (settingsManager != null && (settings = settingsManager.getSettings()) != null) {
                strOptString = settings.optString(getSettingsKey());
            } else {
                strOptString = null;
            }
            this.settingsModel = (T) new Gson().fromJson(strOptString, (Class) getSettingsModelClass());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.api.set1.AbsGsonModelSettingsAdapter", "updateSettingsModel", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC21387518gA
    public void onSettingsUpdateSuccess(JSONObject jSONObject) {
        updateSettingsModel();
    }
}
