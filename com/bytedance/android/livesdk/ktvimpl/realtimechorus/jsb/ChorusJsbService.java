package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0PA8;
import X.C0PA9;
import X.C0PAC;
import X.C0PAD;
import X.C0PAE;
import X.C0PO1;
import X.C183P;
import X.C183Q;
import X.C648140PNp;
import android.content.Context;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.concert.ConcertTuner;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ChorusJsbService implements C0PO1 {
    public final DataCenter LIZ;
    public final WeakReference<Context> LIZIZ;
    public final WeakReference<C0C8C> LIZJ;
    public final C0PA8 LIZLLL;
    public final C0PA9 LJ;
    public final CompositeDisposable LJFF;
    public C0PAD LJI;
    public C0PAC LJII;
    public C0PAE LJIIIIZZ;
    public final Map<String, Function1<JsonObject, JsonObject>> LJIIIZ;
    public final Map<String, Function1<JsonObject, JsonObject>> LJIIJ;

    @Override // X.C0PO1
    public final C0PA9 LLLLLJLJLL() {
        return this.LJ;
    }

    public final C0C8C LIZIZ() {
        return this.LIZJ.get();
    }

    @Override // X.C0PO1
    public final void LLLLLLL() {
        this.LJI = null;
        this.LJIIIIZZ = null;
        this.LJII = null;
        this.LJFF.dispose();
    }

    @Override // X.C0PO1
    public final void release() {
        LLLLLLL();
        this.LIZIZ.clear();
        this.LIZJ.clear();
    }

    public final Client LIZ() {
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        C0C8C c0c8cLIZIZ = LIZIZ();
        if (c0c8cLIZIZ != null && (c0c8g = (C0C8G) c0c8cLIZIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
            return c0cbiLJLJLJ.getClient();
        }
        return null;
    }

    public final void LIZJ() {
        Pair pairLIZ = C183P.LIZ(ChorusJsbService$initJsbDataContext$pair$1.INSTANCE);
        C648140PNp c648140PNp = (C648140PNp) pairLIZ.getFirst();
        c648140PNp.Zk1().LIZLLL(this);
        C183Q.LIZ(C648140PNp.class, c648140PNp);
        this.LJFF.add((Disposable) pairLIZ.getSecond());
    }

    @Override // X.C0PO1
    public final void LLLLLL(C0PAC chorusVolumeController) {
        Intrinsics.checkNotNullParameter(chorusVolumeController, "chorusVolumeController");
        this.LJII = chorusVolumeController;
    }

    @Override // X.C0PO1
    public final void LLLLLLIL(ConcertTuner tuner) {
        Intrinsics.checkNotNullParameter(tuner, "tuner");
        this.LJI = tuner;
    }

    @Override // X.C0PO1
    public final void LLLLLLJ(C0PAE bizProxy) {
        Intrinsics.checkNotNullParameter(bizProxy, "bizProxy");
        this.LJIIIIZZ = bizProxy;
    }

    @Override // X.C0PO1
    public final JsonObject handleDynamicJsbGetAction(JsonObject jsonObject) {
        JsonElement jsonElement;
        String asString;
        Function1 function1;
        if (jsonObject == null || (jsonElement = jsonObject.get("act_type")) == null || (asString = jsonElement.getAsString()) == null) {
            return null;
        }
        JsonElement jsonElement2 = jsonObject.get("params");
        if (!(jsonElement2 instanceof JsonObject) || jsonElement2 == null || (function1 = this.LJIIIZ.get(asString)) == null) {
            return null;
        }
        return (JsonObject) function1.invoke(jsonElement2);
    }

    @Override // X.C0PO1
    public final JsonObject handleDynamicJsbUpdateAction(JsonObject extraData) {
        String asString;
        Function1 function1;
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        JsonElement jsonElement = extraData.get("act_type");
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            return null;
        }
        JsonElement jsonElement2 = extraData.get("params");
        if (!(jsonElement2 instanceof JsonObject) || jsonElement2 == null || (function1 = this.LJIIJ.get(asString)) == null) {
            return null;
        }
        return (JsonObject) function1.invoke(jsonElement2);
    }

    public ChorusJsbService(Context context, DataCenter dataCenter, C0C8C c0c8c) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = new WeakReference<>(context);
        WeakReference<C0C8C> weakReference = new WeakReference<>(c0c8c);
        this.LIZJ = weakReference;
        this.LIZLLL = new C0PA8(weakReference);
        this.LJ = new C0PA9();
        this.LJFF = new CompositeDisposable();
        this.LJIIIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("getVoiceLoudness", new ChorusJsbService$actionGetHandlers$1(this)), TuplesKt.to("getVoiceSimilarScore", new ChorusJsbService$actionGetHandlers$2(this)), TuplesKt.to("getAudioDeviceModuleStats", new ChorusJsbService$actionGetHandlers$3(this)), TuplesKt.to("getAudioRoute", new ChorusJsbService$actionGetHandlers$4(this)), TuplesKt.to("getNtpTime", new ChorusJsbService$actionGetHandlers$5(this)), TuplesKt.to("getOtherPeopleStoreVolume", new ChorusJsbService$actionGetHandlers$6(this)), TuplesKt.to("getCellularEnhancementSwitchStatus", new ChorusJsbService$actionGetHandlers$7(this)));
        this.LJIIJ = MapsKt__MapsKt.mapOf(TuplesKt.to("setViceSingerRefTimeMode", new ChorusJsbService$actionUpdateHandlers$1(this)), TuplesKt.to("setPlayBackVolume", new ChorusJsbService$actionUpdateHandlers$2(this)), TuplesKt.to("setRemoteUserDefaultPlaybackVolume", new ChorusJsbService$actionUpdateHandlers$3(this)), TuplesKt.to("setRemoteUserPlaybackVolume", new ChorusJsbService$actionUpdateHandlers$4(this)), TuplesKt.to("initLiveClient", new ChorusJsbService$actionUpdateHandlers$5(this)), TuplesKt.to("releaseLiveClient", new ChorusJsbService$actionUpdateHandlers$6(this)), TuplesKt.to("setAudioSelect", new ChorusJsbService$actionUpdateHandlers$7(this)), TuplesKt.to("setJitterBuffer", new ChorusJsbService$actionUpdateHandlers$8(this)), TuplesKt.to("openVoiceSimilarScore", new ChorusJsbService$actionUpdateHandlers$9(this)), TuplesKt.to("closeVoiceSimilarScore", new ChorusJsbService$actionUpdateHandlers$10(this)), TuplesKt.to("closeCDNStreamPlay", new ChorusJsbService$actionUpdateHandlers$11(this)), TuplesKt.to("intiTuningInfo", new ChorusJsbService$actionUpdateHandlers$12(this)), TuplesKt.to("showKtvTuningView", new ChorusJsbService$actionUpdateHandlers$13(this)), TuplesKt.to("enableNetworkDetection", new ChorusJsbService$actionUpdateHandlers$14(this)), TuplesKt.to("setRuntimeParameters", new ChorusJsbService$actionUpdateHandlers$15(this)), TuplesKt.to("initRTCAndLiveClient", new ChorusJsbService$actionUpdateHandlers$16(this)), TuplesKt.to("startRtcEngine", new ChorusJsbService$actionUpdateHandlers$17(this)), TuplesKt.to("checkAudioPermission", new ChorusJsbService$actionUpdateHandlers$18(this)), TuplesKt.to("initChorusEncodeConfig", new ChorusJsbService$actionUpdateHandlers$19(this)), TuplesKt.to("muteLocalAudio", new ChorusJsbService$actionUpdateHandlers$20(this)), TuplesKt.to("setRemoteVideoConfig", new ChorusJsbService$actionUpdateHandlers$21(this)), TuplesKt.to("startAudioCapture", new ChorusJsbService$actionUpdateHandlers$22(this)), TuplesKt.to("updateJoinStatus", new ChorusJsbService$actionUpdateHandlers$23(this)), TuplesKt.to("setVoiceVolume", new ChorusJsbService$actionUpdateHandlers$24(this)), TuplesKt.to("setDefaultMixStreamVolume", new ChorusJsbService$actionUpdateHandlers$25(this)), TuplesKt.to("setUserMixStreamVolume", new ChorusJsbService$actionUpdateHandlers$26(this)), TuplesKt.to("removeUserMixStreamVolume", new ChorusJsbService$actionUpdateHandlers$27(this)), TuplesKt.to("startExtraStreamMixTask", new ChorusJsbService$actionUpdateHandlers$28(this)), TuplesKt.to("stopExtraStreamMixTask", new ChorusJsbService$actionUpdateHandlers$29(this)), TuplesKt.to("updateMixedStreamConfig", new ChorusJsbService$actionUpdateHandlers$30(this)), TuplesKt.to("updateMixedChorusRole", new ChorusJsbService$actionUpdateHandlers$31(this)), TuplesKt.to("setCellularEnhancement", new ChorusJsbService$actionUpdateHandlers$32(this)), TuplesKt.to("handleJoinChorusPermission", new ChorusJsbService$actionUpdateHandlers$33(this)), TuplesKt.to("setAudioAlignment", new ChorusJsbService$actionUpdateHandlers$34(this)), TuplesKt.to("switchCDNStream", new ChorusJsbService$actionUpdateHandlers$35(this)), TuplesKt.to("updateCdnStreamVolume", new ChorusJsbService$actionUpdateHandlers$36(this)), TuplesKt.to("showCellularDialog", new ChorusJsbService$actionUpdateHandlers$37(this)), TuplesKt.to("setAudioEffectType", new ChorusJsbService$actionUpdateHandlers$38(this)), TuplesKt.to("enableLocalAudio", new ChorusJsbService$actionUpdateHandlers$39(this)), TuplesKt.to("enableChorusSpatialAudio", new ChorusJsbService$actionUpdateHandlers$40(this)));
    }
}
