package com.bytedance.android.livesdk.ktvimpl.crossplatform.earmonitor;

import X.C0C07;
import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0CLA;
import X.C0PAM;
import X.C0PBY;
import X.C0PRG;
import X.C1621630sBy;
import X.C289910BHu;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC313400CAd;
import X.InterfaceC639450Ovs;
import X.InterfaceC651300PZt;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.MiddleWareToolUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.config.KTV_HARDWARE_ECHO_AB;
import com.bytedance.android.livesdk.config.LIVE_KTV_OPPO_ECHO_FEATURE_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_KTV_SOUND_CARD_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_KTV_SUPPORT_SOFT_WARE_EAR_MONITOR;
import com.bytedance.android.livesdk.config.RTChorusNetCellularConfig;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS25S0010000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvEarMonitor implements InterfaceC651300PZt {
    public final C0C8C LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final CompositeDisposable LJ = new CompositeDisposable();
    public final Boolean LJFF = LIVE_KTV_OPPO_ECHO_FEATURE_ENABLE.INSTANCE.getValue();
    public final MutableLiveData<Boolean> LJI;
    public final AtomicBoolean LJII;
    public final C0PBY LJIIIIZZ;
    public final KtvEarMonitor$liveStreamInfoListener$1 LJIIIZ;

    @Override // X.InterfaceC651300PZt
    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LJIILIIL() {
        return ((RTChorusNetCellularConfig) KtvSettingHelper.LJJIIJ.getValue()).getCellularEnable();
    }

    public final boolean LJIILJJIL() {
        if (!LIZLLL() && !LJIJ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIILL() {
        IAudioFilterManager iAudioFilterManagerLJ = LJ();
        if (iAudioFilterManagerLJ == null || !iAudioFilterManagerLJ.isSupportHardWareEarMonitor()) {
            return false;
        }
        return true;
    }

    public final boolean LJFF() {
        Boolean value = this.LJI.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC651300PZt
    public final boolean LJI() {
        Boolean boolLIZ = C0C07.LJIIJJI.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    public final InterfaceC639450Ovs LJIIIIZZ() {
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        C0C8C c0c8c = this.LIZ;
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
            return c0cbiLJLJLJ.LJIIIZ();
        }
        return null;
    }

    public final boolean LJIIJJI() {
        Boolean boolLIZ = C0C07.LJJJJIZL.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    public final IAudioFilterManager LJ() {
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        C0C8C c0c8c = this.LIZ;
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ()) != null) {
            return interfaceC639450OvsLJIIIZ.getAudioFilterMgr();
        }
        return null;
    }

    public final void LIZJ() {
        boolean z;
        boolean zBooleanValue;
        if (!LIZLLL() && !LJIJ()) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolLIZ = C0C07.LJIIJJI.LIZ();
        if (boolLIZ != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (z && zBooleanValue) {
            if ((LIVE_KTV_SOUND_CARD_ENABLE.INSTANCE.getValue().booleanValue() && this.LIZIZ) || !LJFF()) {
                return;
            }
            LIZ(true, false);
        }
    }

    @Override // X.InterfaceC651300PZt
    public final boolean LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportHardWareEcho: ktv_hardware_echo_ab=");
        KTV_HARDWARE_ECHO_AB ktv_hardware_echo_ab = KTV_HARDWARE_ECHO_AB.INSTANCE;
        sb.append(ktv_hardware_echo_ab.getValue());
        sb.append(" ;;audioFilterManager?.isSupportHardWareEarMonitor=");
        sb.append(LJIILL());
        C0PAM.LIZ("KtvEarMonitor", StringBuilderCache.release(sb));
        Boolean value = ktv_hardware_echo_ab.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() && LJIILL()) {
            return true;
        }
        return false;
    }

    public final void LJIIJ() {
        if (!this.LJII.get() && !LJIILL()) {
            InterfaceC639450Ovs interfaceC639450OvsLJIIIIZZ = LJIIIIZZ();
            if (interfaceC639450OvsLJIIIIZZ != null) {
                interfaceC639450OvsLJIIIIZZ.J(this.LJIIIZ);
            }
            IAudioFilterManager iAudioFilterManagerLJ = LJ();
            if (iAudioFilterManagerLJ != null) {
                iAudioFilterManagerLJ.initEarMonitor();
            }
            if (!this.LIZLLL && LIZLLL()) {
                this.LIZLLL = true;
                C0PRG.LIZIZ.getClass();
                C0PRG.LJJIIZI(LinkMonitorData.BusinessEchoSdkInit, new JSONObject());
                return;
            }
            return;
        }
        LIZJ();
        if (this.LJII.get() || !LJIILL()) {
            return;
        }
        this.LJII.set(true);
    }

    public final boolean LJIJ() {
        boolean z;
        IAudioFilterManager iAudioFilterManagerLJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportSoftWareEcho: setting=");
        LIVE_KTV_SUPPORT_SOFT_WARE_EAR_MONITOR live_ktv_support_soft_ware_ear_monitor = LIVE_KTV_SUPPORT_SOFT_WARE_EAR_MONITOR.INSTANCE;
        Boolean value = live_ktv_support_soft_ware_ear_monitor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        sb.append(value.booleanValue());
        sb.append(" ;; enable_ktv_software_echo=");
        IAudioFilterManager iAudioFilterManagerLJ2 = LJ();
        if (iAudioFilterManagerLJ2 != null && iAudioFilterManagerLJ2.isSupportSoftWareEarMonitor()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C0PAM.LIZ("KtvEarMonitor", StringBuilderCache.release(sb));
        Boolean value2 = live_ktv_support_soft_ware_ear_monitor.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        if (value2.booleanValue() && (iAudioFilterManagerLJ = LJ()) != null && iAudioFilterManagerLJ.isSupportSoftWareEarMonitor()) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ() {
        boolean zBooleanValue;
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLb;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBb;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa;
        Observable<Boolean> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa2;
        C0PAM.LIZ("KtvEarMonitor", "init");
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (interfaceC1162204ZtUa2 = interfaceC1591810rPsLJIIJ.Ua()) != null) {
            zBooleanValue = interfaceC1162204ZtUa2.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        LJIILLIIL(zBooleanValue);
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ2 != null && (interfaceC1162204ZtUa = interfaceC1591810rPsLJIIJ2.Ua()) != null && (observableOnValueChanged3 = interfaceC1162204ZtUa.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 498), 217))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.LJ);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ3 = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ3 != null && (interfaceC1162204ZtBb = interfaceC1591810rPsLJIIJ3.bb()) != null && (observableOnValueChanged2 = interfaceC1162204ZtBb.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 499), 217))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LJ);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ4 = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ4 != null && (interfaceC1162204ZtLb = interfaceC1591810rPsLJIIJ4.lb()) != null && (observableOnValueChanged = interfaceC1162204ZtLb.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, LivePhotoEditExperiments.DEFAULT), 217))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJ);
        }
        C0C8C c0c8c = this.LIZ;
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw = c0c8g.mw()) != null) {
            interfaceC313400CAdMw.LJIJJ(this.LJIIIIZZ, true);
        }
    }

    public final boolean LJIIL() {
        boolean z;
        Object systemService;
        boolean z2;
        boolean z3;
        PackageManager packageManager;
        AudioManager audioManager;
        if (!MiddleWareToolUtils.isOppoDevice() && !MiddleWareToolUtils.isOnePlusDevice() && !MiddleWareToolUtils.isRealMeDevice()) {
            z = false;
        } else {
            z = true;
        }
        boolean zExists = new File("/my_product/etc/permissions/oplus.product.feature_ktv.xml").exists();
        Context contextLJI = C1621630sBy.LJI();
        String parameters = null;
        if (contextLJI != null) {
            systemService = contextLJI.getSystemService("audio");
        } else {
            systemService = null;
        }
        if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null) {
            parameters = audioManager.getParameters("OPLUS_AUDIO_GET_KARAOKE_V2_SUPPORT");
        }
        boolean zAreEqual = Intrinsics.areEqual(parameters, "true");
        Context contextLJI2 = C1621630sBy.LJI();
        if (contextLJI2 != null && (packageManager = contextLJI2.getPackageManager()) != null && packageManager.hasSystemFeature("oplus.software.audio.karaoke_v2.support")) {
            z2 = true;
        } else {
            z2 = false;
            if (!zAreEqual && !zExists) {
                z3 = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isOppoDevice == ");
            sb.append(z);
            sb.append("  ;; isSupportOppoEcho = ");
            sb.append(z3);
            sb.append(" ;; hasEchoModeFeature == ");
            sb.append(z2);
            sb.append(" ;; hasOppoKaraokeV2Support == ");
            sb.append(zAreEqual);
            sb.append(" ;; isOppoEchoFileExists == ");
            sb.append(zExists);
            C0PAM.LIZ("KtvEarMonitor", StringBuilderCache.release(sb));
            if (z || !z3 || !this.LJFF.booleanValue()) {
                return false;
            }
            return true;
        }
        z3 = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isOppoDevice == ");
        sb2.append(z);
        sb2.append("  ;; isSupportOppoEcho = ");
        sb2.append(z3);
        sb2.append(" ;; hasEchoModeFeature == ");
        sb2.append(z2);
        sb2.append(" ;; hasOppoKaraokeV2Support == ");
        sb2.append(zAreEqual);
        sb2.append(" ;; isOppoEchoFileExists == ");
        sb2.append(zExists);
        C0PAM.LIZ("KtvEarMonitor", StringBuilderCache.release(sb2));
        return z ? false : false;
    }

    @Override // X.InterfaceC651300PZt
    public final void LJII(boolean z) throws JSONException {
        LiveCore liveCore;
        AudioDeviceModule adm;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSoundCardMode: enable=");
        sb.append(z);
        C0PAM.LIZ("KtvEarMonitor", StringBuilderCache.release(sb));
        this.LIZIZ = z;
        UtilityKotlinExtentionsKt.LIZJ(this, new ALambdaS25S0010000_15(z, 2));
        InterfaceC639450Ovs interfaceC639450OvsLJIIIIZZ = LJIIIIZZ();
        if (interfaceC639450OvsLJIIIIZZ != null && (liveCore = interfaceC639450OvsLJIIIIZZ.getLiveCore()) != null && (adm = liveCore.getADM()) != null) {
            adm.enableExternalSoundCard(z);
        }
    }

    public final void LJIILLIIL(boolean z) {
        this.LJI.setValue(Boolean.valueOf(z));
        UtilityKotlinExtentionsKt.LIZJ(this, new ALambdaS25S0010000_15(z, 1));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWiredStateChange: ");
        sb.append(z);
        C0PAM.LIZ("KtvEarMonitor", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0PBY] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.android.livesdk.ktvimpl.crossplatform.earmonitor.KtvEarMonitor$liveStreamInfoListener$1] */
    public KtvEarMonitor(C0C8C c0c8c) {
        this.LIZ = c0c8c;
        Boolean boolLIZ = C0C07.LJIIJJI.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        boolLIZ.booleanValue();
        this.LJI = new MutableLiveData<>();
        this.LJII = new AtomicBoolean(false);
        this.LJIIIIZZ = new C0CLA() { // from class: X.0PBY
            @Override // X.C0CA4
            public final /* synthetic */ void A2() {
            }

            @Override // X.C0CLA
            public final void A3(ILinkerMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void B() {
            }

            @Override // X.InterfaceC316060CKj
            public final void C2(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC313320C9v
            public final void Fb(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C0CLA
            public final void K9(ILinkMicMessage msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC316280CLf
            public final void L2(Client client, int i, long j, Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void LJJJJ() {
            }

            @Override // X.InterfaceC316050CKi
            public final void LLFII(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C0CLA
            public final void LLIIII(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC299950BiY
            public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
                C299920BiV.LIZ(operateType, baseCheckException);
            }

            @Override // X.InterfaceC299950BiY
            public final void LLLLLLLLL(long j, OperateType operationType) {
                Intrinsics.checkNotNullParameter(operationType, "operationType");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void LLLLLLLZIL() {
            }

            @Override // X.C0CLA
            public final void LLLZIL(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CLA
            public final void LLZLL(C0CLR error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.InterfaceC316050CKi
            public final void LLZZ(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316350CLm
            public final void T8(int i, int i2, Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }

            @Override // X.C0CLA
            public final void W2(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CA3
            public final /* synthetic */ void W4() {
            }

            @Override // X.InterfaceC313320C9v
            public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                return null;
            }

            @Override // X.InterfaceC316070CKk
            public final void Z1(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316070CKk
            public final void Z6(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316080CKl
            public final void ab(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC313320C9v
            public final void cb(long j, InterfaceC316240CLb client) {
                Intrinsics.checkNotNullParameter(client, "client");
            }

            @Override // X.InterfaceC316060CKj
            public final void e5(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void g1(Client client, String str) {
                C0C93.LIZIZ(client, str);
            }

            @Override // X.InterfaceC316350CLm
            public final /* synthetic */ void ha(int i, int i2, int i3) {
            }

            @Override // X.InterfaceC316040CKh
            public final void ja(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                C0C93.LIZ(interfaceC316240CLb, str);
            }

            @Override // X.InterfaceC316040CKh
            public final void n7(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316080CKl
            public final void oe(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316290CLg
            public final void p3(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316290CLg
            public final void q1(long j, Client client) {
                Intrinsics.checkNotNullParameter(client, "client");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void q9() {
            }

            @Override // X.C0CLA
            public final void u(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC316280CLf
            public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
            }

            @Override // X.InterfaceC316260CLd
            public final void q0() {
                C0PAM.LIZ("KtvEarMonitor", "onReleaseLiveClient");
                this.a.LJII.set(false);
            }

            @Override // X.InterfaceC316260CLd
            public final void o0() {
                C0PAM.LIZ("KtvEarMonitor", "onPreReleaseLiveClient");
                this.a.LIZ(false, false);
                InterfaceC639450Ovs interfaceC639450OvsLJIIIIZZ = this.a.LJIIIIZZ();
                if (interfaceC639450OvsLJIIIIZZ != null) {
                    interfaceC639450OvsLJIIIIZZ.c0(this.a.LJIIIZ);
                }
            }
        };
        this.LJIIIZ = new ILiveStream.ILiveStreamInfoListener() { // from class: com.bytedance.android.livesdk.ktvimpl.crossplatform.earmonitor.KtvEarMonitor$liveStreamInfoListener$1
            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
            public final /* synthetic */ void onInfo(int i, int i2, String str) {
                ILiveStream.ILiveStreamInfoListener.CC.$default$onInfo(this, i, i2, str);
            }

            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
            public final void onInfo(int i, int i2, int i3) {
                if (i != 23) {
                    if (i == 31) {
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(this.a, 402));
                    }
                } else {
                    if (i2 != 1 || !this.a.LIZLLL()) {
                        return;
                    }
                    C0PRG.LIZIZ.getClass();
                    C0PRG.LJJIIZI(LinkMonitorData.BusinessEchoSdkOpenSuccess, new JSONObject());
                }
            }
        };
    }

    public final void LJIIZILJ(float f) {
        if (LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setHardwareEarMonitorVolume: volume=");
            sb.append(f);
            C0PAM.LIZ("KtvEarMonitor", StringBuilderCache.release(sb));
            IAudioFilterManager iAudioFilterManagerLJ = LJ();
            if (iAudioFilterManagerLJ != null) {
                iAudioFilterManagerLJ.setHardwareEarMonitorVolume(f);
                return;
            }
            return;
        }
        if (!LJIJ()) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setSoftwareEarMonitorVolume: volume=");
        sb2.append(f);
        C0PAM.LIZ("KtvEarMonitor", StringBuilderCache.release(sb2));
        IAudioFilterManager iAudioFilterManagerLJ2 = LJ();
        if (iAudioFilterManagerLJ2 == null) {
            return;
        }
        iAudioFilterManagerLJ2.setSoftwareEarMonitorVolume(f);
    }

    @Override // X.InterfaceC651300PZt
    public final void LIZ(boolean z, boolean z2) {
        if (LIZLLL()) {
            this.LIZJ = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setHardwareEchoMode: enable=");
            sb.append(z);
            C0PAM.LIZ("KtvEarMonitor", StringBuilderCache.release(sb));
            IAudioFilterManager iAudioFilterManagerLJ = LJ();
            if (iAudioFilterManagerLJ != null) {
                iAudioFilterManagerLJ.setHardwareEchoMode(z);
            }
        } else if (LJIJ()) {
            this.LIZJ = z;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setSoftwareEchoMode: enable=");
            sb2.append(z);
            C0PAM.LIZ("KtvEarMonitor", StringBuilderCache.release(sb2));
            IAudioFilterManager iAudioFilterManagerLJ2 = LJ();
            if (iAudioFilterManagerLJ2 != null) {
                iAudioFilterManagerLJ2.setSoftwareEchoMode(z);
            }
        }
        if (z2) {
            PluginProperty<Boolean> pluginProperty = C0C07.LJIIJJI;
            Boolean boolValueOf = Boolean.valueOf(z);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
            this.LIZIZ = false;
        }
    }
}
