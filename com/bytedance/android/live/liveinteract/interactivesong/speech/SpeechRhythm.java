package com.bytedance.android.live.liveinteract.interactivesong.speech;

import X.C04O3;
import X.C0C62;
import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0Q6X;
import X.C307660Buz;
import X.C313670CBe;
import X.C644890PBc;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import X.InterfaceC314510CEk;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.interactivesong.speech.SpeechRhythm;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.google.gson.JsonObject;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class SpeechRhythm {
    public final C0C8C LIZ;
    public C644890PBc LIZIZ;
    public final CompositeDisposable LIZJ;
    public boolean LIZLLL;

    public final C0C8G LIZ() {
        return (C0C8G) this.LIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
    }

    public final void LJ() {
        C0CBI c0cbiLJLJLJ;
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        AudioDeviceModule adm;
        AudioDeviceModule adm2;
        ALogger.i("SpeechRhythm", "stopRhythmDetect");
        this.LIZLLL = false;
        C0C8G c0c8gLIZ = LIZ();
        if (c0c8gLIZ != null && (c0cbiLJLJLJ = c0c8gLIZ.LJLJLJ()) != null && (interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ()) != null) {
            LiveCore liveCore = interfaceC639450OvsLJIIIZ.getLiveCore();
            if (liveCore != null && (adm2 = liveCore.getADM()) != null) {
                adm2.enableAudioAEDReport(-1, 0.5f);
            }
            LiveCore liveCore2 = interfaceC639450OvsLJIIIZ.getLiveCore();
            if (liveCore2 != null && (adm = liveCore2.getADM()) != null) {
                adm.enableAudioRhythmReport(false, true, 0, null);
            }
        }
    }

    public final void LIZLLL() {
        C0CBI c0cbiLJLJLJ;
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        AudioDeviceModule adm;
        AudioDeviceModule adm2;
        AudioDeviceModule adm3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRhythmDetect, isRecognizing: ");
        sb.append(this.LIZLLL);
        sb.append(", type:");
        sb.append(((Number) C0Q6X.LJII.getValue(null, C0Q6X.LIZ[6])).intValue());
        ALogger.i("SpeechRhythm", StringBuilderCache.release(sb));
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        this.LIZIZ = new C644890PBc(0, 0);
        C0C8G c0c8gLIZ = LIZ();
        if (c0c8gLIZ != null && (c0cbiLJLJLJ = c0c8gLIZ.LJLJLJ()) != null && (interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ()) != null) {
            LiveCore liveCore = interfaceC639450OvsLJIIIZ.getLiveCore();
            if (liveCore != null && (adm3 = liveCore.getADM()) != null) {
                adm3.enableAudioAEDReport(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0.5f);
            }
            LiveCore liveCore2 = interfaceC639450OvsLJIIIZ.getLiveCore();
            if (liveCore2 != null && (adm2 = liveCore2.getADM()) != null) {
                adm2.enableAudioRhythmReport(true, true, 0, null);
            }
            LiveCore liveCore3 = interfaceC639450OvsLJIIIZ.getLiveCore();
            if (liveCore3 != null && (adm = liveCore3.getADM()) != null) {
                adm.setAudioInformationObserver(new AudioDeviceModule.AudioInfoObserver() { // from class: X.0PBe
                    @Override // com.ss.avframework.engine.AudioDeviceModule.AudioInfoObserver
                    public final void onAudioVADStateUpdate(int i) {
                    }

                    @Override // com.ss.avframework.engine.AudioDeviceModule.AudioInfoObserver
                    public final void onAudioAEDStateUpdate(int i) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onAudioAEDStateUpdate, state: ");
                        sb2.append(i);
                        ALogger.i("SpeechRhythm", StringBuilderCache.release(sb2));
                        this.a.LIZIZ.LIZ(i);
                    }

                    @Override // com.ss.avframework.engine.AudioDeviceModule.AudioInfoObserver
                    public final void onAudioRhythmUpdate(float f, float f2) throws JSONException {
                        C0CBI c0cbiLJLJLJ2;
                        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ2;
                        boolean zLIZIZ = this.a.LIZIZ.LIZIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("time: ");
                        sb2.append(f);
                        sb2.append(", value: ");
                        sb2.append(f2);
                        sb2.append(", aed: ");
                        sb2.append(zLIZIZ ? 1 : 0);
                        ALogger.i("SpeechRhythm", StringBuilderCache.release(sb2));
                        this.a.getClass();
                        SpeechRhythm.LIZJ(f2, zLIZIZ ? 1 : 0);
                        SpeechRhythm speechRhythm = this.a;
                        speechRhythm.getClass();
                        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("uid", currentUserIdStr);
                        jSONObject.put("beat", Float.valueOf(f2));
                        jSONObject.put("aed", zLIZIZ ? 1 : 0);
                        jSONObject.put("sender_uid", currentUserIdStr);
                        C0C8G c0c8gLIZ2 = speechRhythm.LIZ();
                        if (c0c8gLIZ2 != null && (c0cbiLJLJLJ2 = c0c8gLIZ2.LJLJLJ()) != null && (interfaceC639450OvsLJIIIZ2 = c0cbiLJLJLJ2.LJIIIZ()) != null) {
                            interfaceC639450OvsLJIIIZ2.addSeiField("music_beat_result", jSONObject, 1, false, false);
                        }
                    }
                });
            }
        }
    }

    public SpeechRhythm(C0C8C outerScopeProvider) {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Intrinsics.checkNotNullParameter(outerScopeProvider, "outerScopeProvider");
        this.LIZ = outerScopeProvider;
        this.LIZIZ = new C644890PBc(0, 0);
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LIZJ = compositeDisposable;
        compositeDisposable.add(RxBus.LIZJ().LIZIZ(C04O3.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS890S0100000_6(this, 157), 84)));
        C0C62 c0c62LIZJ = C313670CBe.LIZJ();
        if (c0c62LIZJ != null && (interfaceC1702406epLJJ = c0c62LIZJ.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null) {
            behaviorSubjectLJJIIJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS890S0100000_6(this, 158), 84));
        }
    }

    public final void LIZIZ(String sei) {
        C0CBI c0cbiLJLJLJ;
        C0CBI c0cbiLJLJLJ2;
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!C0Q6X.LJI()) {
            return;
        }
        JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei);
        if (rawSeiJsonObject.has("music_beat_result")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(rawSeiJsonObject, "music_beat_result");
            String strOptString = jSONObject.optString("uid");
            float fOptDouble = (float) jSONObject.optDouble("beat");
            int iOptInt = jSONObject.optInt("aed");
            String strOptString2 = jSONObject.optString("sender_uid");
            C0C8G c0c8gLIZ = LIZ();
            if (c0c8gLIZ != null && (c0cbiLJLJLJ = c0c8gLIZ.LJLJLJ()) != null && c0cbiLJLJLJ.LJJ()) {
                Intrinsics.checkNotNull(strOptString);
                Intrinsics.checkNotNull(strOptString2);
                Intrinsics.checkNotNull(jSONObject);
                String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                if (Intrinsics.areEqual(strOptString, strOptString2)) {
                    LIZJ(fOptDouble, iOptInt);
                }
                if (C307660Buz.LIZLLL() && !Intrinsics.areEqual(strOptString, currentUserIdStr)) {
                    jSONObject.put("sender_uid", currentUserIdStr);
                    C0C8G c0c8gLIZ2 = LIZ();
                    if (c0c8gLIZ2 != null && (c0cbiLJLJLJ2 = c0c8gLIZ2.LJLJLJ()) != null && (interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ2.LJIIIZ()) != null) {
                        interfaceC639450OvsLJIIIZ.addSeiField("music_beat_result", jSONObject, 1, false, false);
                        return;
                    }
                    return;
                }
                return;
            }
            LIZJ(fOptDouble, iOptInt);
        }
    }

    public static void LIZJ(float f, int i) {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEventToJsb, beat: ");
        sb.append(f);
        sb.append(", aedState: ");
        sb.append(i);
        ALogger.i("SpeechRhythm", StringBuilderCache.release(sb));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", Integer.valueOf(SpeechEffectEvent.TYPE_DEFAULT.getValue()));
        jsonObject.addProperty("beat", Float.valueOf(f));
        jsonObject.addProperty("aed", Integer.valueOf(i));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC314510CEkDynamicService.X3("audiochat_stage", jsonObject, "speech_effect", false);
        }
    }
}
