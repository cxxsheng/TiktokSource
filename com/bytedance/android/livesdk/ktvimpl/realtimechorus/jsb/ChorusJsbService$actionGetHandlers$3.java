package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.InterfaceC639450Ovs;
import com.google.gson.JsonObject;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioDeviceModuleStats;
import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionGetHandlers$3 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionGetHandlers$3(Object obj) {
        super(1, obj, ChorusJsbService.class, "getAudioDeviceModuleStats", "getAudioDeviceModuleStats(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        double capFrameRate;
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        LiveCore liveCore;
        AudioDeviceModule adm;
        AudioDeviceModuleStats audioDeviceModuleStats;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonObject jsonObject = new JsonObject();
        C0C8C c0c8cLIZIZ = chorusJsbService.LIZIZ();
        if (c0c8cLIZIZ != null && (c0c8g = (C0C8G) c0c8cLIZIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ()) != null && (liveCore = interfaceC639450OvsLJIIIZ.getLiveCore()) != null && (adm = liveCore.getADM()) != null && (audioDeviceModuleStats = adm.getAudioDeviceModuleStats()) != null) {
            capFrameRate = audioDeviceModuleStats.getCapFrameRate();
        } else {
            capFrameRate = 0.0d;
        }
        jsonObject.addProperty("fps", Double.valueOf(capFrameRate));
        return jsonObject;
    }
}
