package X;

import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionGetHandlers$1;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionGetHandlers$10;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionGetHandlers$2;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionGetHandlers$3;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionGetHandlers$4;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionGetHandlers$5;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionGetHandlers$6;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionGetHandlers$7;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionGetHandlers$8;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionGetHandlers$9;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$1;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$10;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$11;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$12;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$13;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$14;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$15;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$16;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$17;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$18;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$19;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$2;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$20;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$21;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$22;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$23;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$24;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$3;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$4;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$5;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$6;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$7;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$8;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$9;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusPlayerProxy;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PBI, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PBI implements C0PWJ {
    public final C0PCZ LIZ;
    public final C0C8C LIZIZ;
    public final Lazy LIZJ;
    public final CompositeDisposable LIZLLL;
    public final Map<String, Function1<JsonObject, JsonObject>> LJ;
    public final Map<String, Function1<JsonObject, JsonObject>> LJFF;

    public final C0PBJ LIZIZ() {
        return this.LIZ.getMusicPlayer();
    }

    public final IAudioFilterManager LIZ() {
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        C0C8C c0c8c = this.LIZIZ;
        if (c0c8c == null || (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) == null || (c0cbiLJLJLJ = c0c8g.LJLJLJ()) == null || (interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ()) == null) {
            return null;
        }
        return interfaceC639450OvsLJIIIZ.getAudioFilterMgr();
    }

    @Override // X.C0PWJ
    public final JsonObject handleDynamicJsbGetAction(JsonObject jsonObject) {
        JsonElement jsonElement;
        String asString;
        Function1 function1;
        if (jsonObject == null || (jsonElement = jsonObject.get("act_type")) == null || (asString = jsonElement.getAsString()) == null) {
            return null;
        }
        JsonElement jsonElement2 = jsonObject.get("params");
        if (!(jsonElement2 instanceof JsonObject) || jsonElement2 == null || (function1 = this.LJ.get(asString)) == null) {
            return null;
        }
        return (JsonObject) function1.invoke(jsonElement2);
    }

    @Override // X.C0PWJ
    public final JsonObject handleDynamicJsbUpdateAction(JsonObject jsonObject) {
        JsonElement jsonElement;
        String asString;
        Function1 function1;
        if (jsonObject == null || (jsonElement = jsonObject.get("act_type")) == null || (asString = jsonElement.getAsString()) == null) {
            return null;
        }
        JsonElement jsonElement2 = jsonObject.get("params");
        if (!(jsonElement2 instanceof JsonObject) || jsonElement2 == null || (function1 = this.LJFF.get(asString)) == null) {
            return null;
        }
        return (JsonObject) function1.invoke(jsonElement2);
    }

    public C0PBI(VideoChorusPlayerProxy ktvPlayerProxy, C0C8C c0c8c) {
        Intrinsics.checkNotNullParameter(ktvPlayerProxy, "ktvPlayerProxy");
        this.LIZ = ktvPlayerProxy;
        this.LIZIZ = c0c8c;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(237));
        this.LIZLLL = new CompositeDisposable();
        this.LJ = MapsKt__MapsKt.mapOf(TuplesKt.to("isOriginState", new KtvJsbHandler$actionGetHandlers$1(this)), TuplesKt.to("isMusicAvailable", new KtvJsbHandler$actionGetHandlers$2(this)), TuplesKt.to("getOrederedSongList", new KtvJsbHandler$actionGetHandlers$3(this)), TuplesKt.to("getMidiAverageScore", new KtvJsbHandler$actionGetHandlers$4(this)), TuplesKt.to("getMidiScoreInfo", new KtvJsbHandler$actionGetHandlers$5(this)), TuplesKt.to("isSupportEarMonitor", new KtvJsbHandler$actionGetHandlers$6(this)), TuplesKt.to("getPitchShift", new KtvJsbHandler$actionGetHandlers$7(this)), TuplesKt.to("isEnableLoudNorm", new KtvJsbHandler$actionGetHandlers$8(this)), TuplesKt.to("getHeadSetState", new KtvJsbHandler$actionGetHandlers$9(this)), TuplesKt.to("getPlayerVolume", new KtvJsbHandler$actionGetHandlers$10(this)));
        this.LJFF = MapsKt__MapsKt.mapOf(TuplesKt.to("playMusic", new KtvJsbHandler$actionUpdateHandlers$1(this)), TuplesKt.to("pauseMusic", new KtvJsbHandler$actionUpdateHandlers$2(this)), TuplesKt.to("createMusicPlayer", new KtvJsbHandler$actionUpdateHandlers$3(this)), TuplesKt.to("destroyMusicPlayer", new KtvJsbHandler$actionUpdateHandlers$4(this)), TuplesKt.to("seekMusic", new KtvJsbHandler$actionUpdateHandlers$5(this)), TuplesKt.to("setOriginEnable", new KtvJsbHandler$actionUpdateHandlers$6(this)), TuplesKt.to("setOnlyMixWithRTC", new KtvJsbHandler$actionUpdateHandlers$7(this)), TuplesKt.to("setMixerEnable", new KtvJsbHandler$actionUpdateHandlers$8(this)), TuplesKt.to("downloadMusic", new KtvJsbHandler$actionUpdateHandlers$9(this)), TuplesKt.to("sendSei", new KtvJsbHandler$actionUpdateHandlers$10(this)), TuplesKt.to("setEchoMode", new KtvJsbHandler$actionUpdateHandlers$11(this)), TuplesKt.to("setEarMonitorVolume", new KtvJsbHandler$actionUpdateHandlers$12(this)), TuplesKt.to("setPitchShift", new KtvJsbHandler$actionUpdateHandlers$13(this)), TuplesKt.to("setLoudNormParams", new KtvJsbHandler$actionUpdateHandlers$14(this)), TuplesKt.to("setEnableLoudNorm", new KtvJsbHandler$actionUpdateHandlers$15(this)), TuplesKt.to("setKtvEffect", new KtvJsbHandler$actionUpdateHandlers$16(this)), TuplesKt.to("downloadTuningEffect", new KtvJsbHandler$actionUpdateHandlers$17(this)), TuplesKt.to("setVoiceVolume", new KtvJsbHandler$actionUpdateHandlers$18(this)), TuplesKt.to("setOthersVolume", new KtvJsbHandler$actionUpdateHandlers$19(this)), TuplesKt.to("setPlayerVolume", new KtvJsbHandler$actionUpdateHandlers$20(this)), TuplesKt.to("setBgmPlayerVolume", new KtvJsbHandler$actionUpdateHandlers$21(this)), TuplesKt.to("setBGMPushVolume", new KtvJsbHandler$actionUpdateHandlers$22(this)), TuplesKt.to("notifySingStateChanged", new KtvJsbHandler$actionUpdateHandlers$23(this)), TuplesKt.to("openOrderSongPanel", new KtvJsbHandler$actionUpdateHandlers$24(this)));
    }
}
