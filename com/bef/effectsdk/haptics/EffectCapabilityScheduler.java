package com.bef.effectsdk.haptics;

import android.content.Context;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CapabilityType;
import org.json.JSONException;

/* loaded from: classes30.dex */
public class EffectCapabilityScheduler {
    public static void registerApplication(Context context) throws JSONException {
        CapabilityScheduler.registerApplication(context);
    }

    public static boolean isSupportCapability(CapabilityType capabilityType) {
        return CapabilityScheduler.isSupportCapability(capabilityType);
    }

    public static void requestVibrateCapability(int i, float f, float f2, float f3, String str) {
        CapabilityScheduler.requestVibrateCapability(i, f, f2, f3, str);
    }
}
