package com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability;

import X.C0AYH;
import X.C0AZG;
import X.C0C07;
import X.C0CBI;
import X.C0CC3;
import X.C0CF1;
import X.C0P8T;
import X.C0PH8;
import X.C0PQY;
import X.C0PRB;
import X.C0PRG;
import X.C0PWP;
import X.C0PWW;
import X.C268450AXg;
import X.C268680AYd;
import X.C269190Aa2;
import X.C269530Aaa;
import X.C269950AbG;
import X.C289910BHu;
import X.C307620Buv;
import X.C309360Bxj;
import X.C310600Bzj;
import X.C311420C2n;
import X.C630650Ohg;
import X.C648770PQa;
import X.C648910PQo;
import X.C648960PQt;
import X.C650040PUx;
import X.C650330PWa;
import X.C662830PsU;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import X.InterfaceC648780PQb;
import X.InterfaceC649050PRc;
import X.InterfaceC650530PWu;
import X.InterfaceC651310PZu;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MiddleWareToolUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.config.RTChorusNetCellularConfig;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.effect.IAudioStrangeVoice;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KSongTuningCore implements InterfaceC650530PWu, C0PQY {
    public final InterfaceC639450Ovs LIZ;
    public final InterfaceC651310PZu LIZIZ;
    public final WeakReference<Context> LIZJ;
    public final boolean LIZLLL;
    public final C648910PQo LJ;
    public boolean LJFF;
    public boolean LJI;
    public long LJII;
    public final MutableLiveData<List<TuningEffectItem>> LJIIIIZZ;
    public final C648960PQt LJIIIZ;
    public final Lazy LJIIJ;
    public final IAudioFilterManager LJIIJJI;
    public final Lazy LJIIL;
    public double LJIILIIL;
    public String LJIILJJIL;
    public float LJIILL;
    public float LJIILLIIL;
    public float LJIIZILJ;
    public float LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;

    @Override // X.InterfaceC650530PWu
    public final int LJJJ() {
        return (int) this.LJIILIIL;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIJJLI() {
        return this.LJI;
    }

    @Override // X.C0PQY
    public final boolean LJJIIJZLJL() {
        return this.LJFF;
    }

    @Override // X.C0PQY
    public final String LJJJZ() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC650530PWu
    public final float LJJLI() {
        return this.LJIJ;
    }

    @Override // X.InterfaceC650530PWu
    public final MutableLiveData<Boolean> LJIILLIIL() {
        return this.LJ.LJIIIIZZ;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJIJIL() {
        return isInRealTimeChorus();
    }

    @Override // X.C0PQY
    public final Boolean LJJJJLI() {
        C648910PQo c648910PQo = this.LJ;
        Boolean bool = c648910PQo.LIZJ;
        c648910PQo.LIZJ = null;
        return bool;
    }

    @Override // X.InterfaceC650530PWu
    public final Boolean LJIIZILJ() {
        return this.LJ.LIZ.getValue();
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIIZI() {
        this.LJIILIIL = 0.0d;
        IAudioFilterManager iAudioFilterManager = this.LJIIJJI;
        if (iAudioFilterManager != null) {
            iAudioFilterManager.setPitchShift(0.0d);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final int LJJJJIZL() {
        return KtvSettingHelper.LIZJ().LJII();
    }

    public final boolean LJJLIIIJL() {
        IAudioFilterManager iAudioFilterManager = this.LJIIJJI;
        if (iAudioFilterManager == null || !iAudioFilterManager.isSupportHardWareEarMonitor()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean isInRealTimeChorus() {
        C311420C2n.c.getClass();
        return C648770PQa.LJI();
    }

    @Override // X.InterfaceC650530PWu
    public final void onPageCreate() {
        C648910PQo c648910PQo = this.LJ;
        c648910PQo.LIZLLL = false;
        c648910PQo.LJ = Boolean.FALSE;
    }

    @Override // X.InterfaceC650530PWu
    public final float LIZJ() {
        if (this.LJIILL > LJJJIL()) {
            return LJJJIL();
        }
        return this.LJIILL;
    }

    @Override // X.InterfaceC650530PWu
    public final float LJ() {
        if (this.LJ.LJII > LJIL()) {
            return LJIJ();
        }
        return this.LJ.LJII;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJI() {
        this.LJ.getClass();
        Boolean boolLIZ = C0C07.LJIIJJI.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIIJ() {
        if (this.LJ.LJI.get()) {
            if (LIZLLL() || LJJJLL()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0PQY
    public final long LJIILJJIL() {
        MusicPanel musicPanelLJIIJ;
        InterfaceC651310PZu interfaceC651310PZu = this.LIZIZ;
        if (interfaceC651310PZu != null && (musicPanelLJIIJ = interfaceC651310PZu.LJIIJ()) != null && musicPanelLJIIJ.getMusic() != null) {
            return this.LJII;
        }
        return 0L;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJIILL() {
        if (Intrinsics.areEqual(this.LJ.LJIIIIZZ.getValue(), Boolean.TRUE)) {
            LJJLIIIJLLLLLLLZ(false);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final int LJIJ() {
        if (isInRealTimeChorus()) {
            return KtvSettingHelper.LIZJ().LJI();
        }
        return C668970Q5s.LJJIJL().LJ();
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIJI() {
        if (C310600Bzj.LIZ() && ((RTChorusNetCellularConfig) KtvSettingHelper.LJJIIJ.getValue()).getCellularEnable()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJIJL() {
        Boolean boolLIZ = C0C07.LJJJJIZL.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    @Override // X.InterfaceC650530PWu
    public final int LJJJIL() {
        if (isInRealTimeChorus()) {
            return KtvSettingHelper.LIZJ().getMaxVoiceVolume();
        }
        return C668970Q5s.LJJIJL().getMaxVoiceVolume();
    }

    @Override // X.InterfaceC650530PWu
    public final float LJJJJ() {
        if (this.LJIIZILJ > LJIJ()) {
            return LJIJ();
        }
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC650530PWu
    public final int LJJJLIIL() {
        if (isInRealTimeChorus()) {
            return KtvSettingHelper.LIZJ().LIZIZ();
        }
        return C668970Q5s.LJJIJL().LJ();
    }

    @Override // X.InterfaceC650530PWu
    public final float LJJL() {
        if (this.LJIILLIIL > LJJJJIZL()) {
            return LJJJJIZL();
        }
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJLIIIIJ() {
        if (!LJJLIIIJILLIZJL(false)) {
            LJJJJI(false);
        } else {
            LJJLIIIJJI(this.LJIIIIZZ.getValue());
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LLJ() {
        C648910PQo c648910PQo = this.LJ;
        c648910PQo.LJ = c648910PQo.LJIIIIZZ.getValue();
        LJIILL();
        this.LJ.LIZLLL = true;
    }

    @Override // X.InterfaceC650530PWu
    public final void onPageResume() {
        C648910PQo c648910PQo = this.LJ;
        c648910PQo.LIZLLL = false;
        Boolean bool = c648910PQo.LJ;
        if (bool != null) {
            LJJLIIIJLLLLLLLZ(bool.booleanValue());
        }
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportHardWareEcho: ktv_hardware_echo_ab=");
        sb.append(C668970Q5s.LIZIZ());
        sb.append(" ;;audioFilterManager?.isSupportHardWareEarMonitor=");
        sb.append(LJJLIIIJL());
        ALogger.e("KSongTuningCore", StringBuilderCache.release(sb));
        if (C668970Q5s.LIZIZ() && LJJLIIIJL()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJFF() {
        NextLiveData nextLiveData;
        C648960PQt c648960PQt = this.LJIIIZ;
        ((CompositeDisposable) c648960PQt.LIZLLL.getValue()).clear();
        DownloadTask downloadTask = c648960PQt.LJ;
        if (downloadTask != null) {
            downloadTask.mainThreadListener(null);
        }
        KtvContext.L1.getClass();
        C0AYH value = C0PWP.LJI().al1().getValue();
        if (value != null && (nextLiveData = value.h) != null) {
            nextLiveData.removeObserver((Observer) this.LJIIL.getValue());
        }
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIIL() {
        InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
        InterfaceC648780PQb value;
        C311420C2n.c.getClass();
        C311420C2n c311420C2nLIZ = C648770PQa.LIZ();
        if (c311420C2nLIZ == null || (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) == null || (value = interfaceC1702406epZk1.getValue()) == null || value.X9() == 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC650530PWu
    public final int LJIL() {
        if (isInRealTimeChorus()) {
            return KtvSettingHelper.LIZJ().getMaxEarVolume();
        }
        if (LJJIFFI()) {
            return KtvSettingHelper.LIZLLL().LIZLLL();
        }
        return C668970Q5s.LJJIJL().LIZLLL();
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJIFFI() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ == null || (room = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value = room.getValue()) == null || (linkerDetail = value.getLinkerDetail()) == null || (playModes = linkerDetail.getPlayModes()) == null || !playModes.contains(39L)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJJI() {
        if (((Boolean) C668970Q5s.LJLLI.getValue(null, C668970Q5s.LIZ[88])).booleanValue()) {
            KtvContext.L1.getClass();
            if (C0PWP.LJI().Dl1().getValue().booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJLIIIJ() {
        boolean z;
        boolean zBooleanValue = false;
        if (!LIZLLL() && !LJJJLL()) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolLIZ = C0C07.LJIIJJI.LIZ();
        if (boolLIZ != null) {
            zBooleanValue = boolLIZ.booleanValue();
        }
        if (z && zBooleanValue && !LJJJI()) {
            LJJI(true);
        }
    }

    public final void LJJLIIIJLJLI() {
        List<TuningEffectItem> value = this.LJIIIIZZ.getValue();
        if ((value == null || value.isEmpty()) && KtvSettingHelper.LJFF().getLiveKtvTuningEnable()) {
            LJI((C0PRB) this.LJIIJ.getValue());
            LJIIJ((C0PRB) this.LJIIJ.getValue());
        } else {
            LJJLIIIIJ();
        }
        LIZ();
    }

    @Override // X.InterfaceC650530PWu
    public final void LIZ() {
        if (!this.LJ.LJI.get() && !LJJLIIIJL()) {
            InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
            if (interfaceC639450Ovs != null) {
                interfaceC639450Ovs.J((ILiveStream.ILiveStreamInfoListener) this.LJIJI.getValue());
            }
            IAudioFilterManager iAudioFilterManager = this.LJIIJJI;
            if (iAudioFilterManager != null) {
                iAudioFilterManager.initEarMonitor();
            }
            if (!this.LJ.LJFF && LIZLLL()) {
                this.LJ.LJFF = true;
                C0PRG.LIZIZ.getClass();
                C0PRG.LJJIIZI(LinkMonitorData.BusinessEchoSdkInit, new JSONObject());
                return;
            }
            return;
        }
        LJJLIIIJ();
        if (this.LJ.LJI.get() || !LJJLIIIJL()) {
            return;
        }
        this.LJ.LJI.set(true);
        RxBus.LIZJ().LIZ(new C0PH8(0));
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIL() {
        IAudioStrangeVoice audioStrangeVoice;
        IAudioStrangeVoice audioStrangeVoice2;
        IAudioFilterManager iAudioFilterManager = this.LJIIJJI;
        if (iAudioFilterManager != null && (audioStrangeVoice = iAudioFilterManager.getAudioStrangeVoice()) != null && audioStrangeVoice.isEnable() && (audioStrangeVoice2 = this.LJIIJJI.getAudioStrangeVoice()) != null) {
            audioStrangeVoice2.setEnable(false);
        }
        IAudioFilterManager iAudioFilterManager2 = this.LJIIJJI;
        if (iAudioFilterManager2 != null && !iAudioFilterManager2.isEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableAudioFilterManager ");
            sb.append(this.LJIIJJI);
            sb.append(" ;; ");
            sb.append(this.LIZ);
            C0AZG.LIZ("KSongTuningCore", StringBuilderCache.release(sb));
            this.LJIIJJI.setEnable(true);
            Lazy lazy = KtvSettingHelper.LIZ;
            if (((Boolean) KtvSettingHelper.LIZIZ.getValue()).booleanValue()) {
                this.LJIIJJI.setMixerEnable(true);
            }
            this.LJIIJJI.setLoopEnable(false);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJJL() {
        MusicPanel musicPanelLJIIJ;
        KtvMusic music;
        C268450AXg c268450AXgLJIIIZ;
        MusicPanel musicPanelLJIIJ2;
        KtvMusic music2;
        if (C668970Q5s.LJIILLIIL().getEnableAutoTune()) {
            if (this.LJI) {
                InterfaceC651310PZu interfaceC651310PZu = this.LIZIZ;
                if (interfaceC651310PZu != null && (musicPanelLJIIJ2 = interfaceC651310PZu.LJIIJ()) != null && (music2 = musicPanelLJIIJ2.getMusic()) != null) {
                    c268450AXgLJIIIZ = music2.LJIIL();
                } else {
                    return;
                }
            } else {
                InterfaceC651310PZu interfaceC651310PZu2 = this.LIZIZ;
                if (interfaceC651310PZu2 == null || (musicPanelLJIIJ = interfaceC651310PZu2.LJIIJ()) == null || (music = musicPanelLJIIJ.getMusic()) == null) {
                    return;
                } else {
                    c268450AXgLJIIIZ = music.LJIIIZ();
                }
            }
            if (c268450AXgLJIIIZ != null) {
                IAudioFilterManager iAudioFilterManager = this.LJIIJJI;
                if (iAudioFilterManager != null) {
                    iAudioFilterManager.setVoiceTargetLufs(C668970Q5s.LJIILLIIL().getVoiceTarget());
                }
                IAudioFilterManager iAudioFilterManager2 = this.LJIIJJI;
                if (iAudioFilterManager2 != null) {
                    iAudioFilterManager2.setVoiceAccompanyTargetLufs(C668970Q5s.LJIILLIIL().getMusicTarget());
                }
                IAudioFilterManager iAudioFilterManager3 = this.LJIIJJI;
                if (iAudioFilterManager3 != null) {
                    iAudioFilterManager3.setVoiceAccompanySourceLufs((float) c268450AXgLJIIIZ.LIZLLL);
                }
                IAudioFilterManager iAudioFilterManager4 = this.LJIIJJI;
                if (iAudioFilterManager4 != null) {
                    iAudioFilterManager4.setVoiceAccompanySourcePeak((float) c268450AXgLJIIIZ.LJ);
                }
            }
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJZ() {
        IRoom iRoom;
        if (C668970Q5s.LJIILLIIL().getEnableAutoTune()) {
            DataCenter dataCenter = (DataCenter) this.LJIJJ.getValue();
            String ownerUserIdString = null;
            if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) != null) {
                ownerUserIdString = iRoom.getOwnerUserIdString();
            }
            PluginProperty<Set<String>> pluginProperty = C0C07.LJIILL;
            Set<String> setLIZ = pluginProperty.LIZ();
            if (!setLIZ.contains(ownerUserIdString)) {
                ToastUtil.centerToast(R.string.__res_0x7f119d6e);
                setLIZ.add(ownerUserIdString);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, setLIZ);
            }
        }
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJJLL() {
        boolean z;
        IAudioFilterManager iAudioFilterManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportSoftWareEcho: setting=");
        sb.append(C668970Q5s.LJJIJIL());
        sb.append(" ;; enable_ktv_software_echo=");
        IAudioFilterManager iAudioFilterManager2 = this.LJIIJJI;
        if (iAudioFilterManager2 != null && iAudioFilterManager2.isSupportSoftWareEarMonitor()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.e("KSongTuningCore", StringBuilderCache.release(sb));
        if (C668970Q5s.LJJIJIL() && (iAudioFilterManager = this.LJIIJJI) != null && iAudioFilterManager.isSupportSoftWareEarMonitor()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final void clearData() {
        LJJJJI(false);
        LJIILL();
        LJJIIZI();
        LJFF();
        ((CompositeDisposable) this.LJIJJLI.getValue()).clear();
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.c0((ILiveStream.ILiveStreamInfoListener) this.LJIJI.getValue());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy ;; hashcode == ");
        sb.append(hashCode());
        ALogger.i("KSongTuningCore", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJIII() {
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
        Context context = this.LIZJ.get();
        String parameters = null;
        if (context != null) {
            systemService = context.getSystemService("audio");
        } else {
            systemService = null;
        }
        if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null) {
            parameters = audioManager.getParameters("OPLUS_AUDIO_GET_KARAOKE_V2_SUPPORT");
        }
        boolean zAreEqual = Intrinsics.areEqual(parameters, "true");
        Context context2 = this.LIZJ.get();
        if (context2 != null && (packageManager = context2.getPackageManager()) != null && packageManager.hasSystemFeature("oplus.software.audio.karaoke_v2.support")) {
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
            ALogger.i("KSongTuningCore", StringBuilderCache.release(sb));
            if (z || !z3 || !this.LIZLLL) {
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
        ALogger.i("KSongTuningCore", StringBuilderCache.release(sb2));
        return z ? false : false;
    }

    public final void LJJLIIIJJIZ() {
        boolean zBooleanValue;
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
        NextLiveData nextLiveData;
        KtvContext.L1.getClass();
        C0AYH value = C0PWP.LJI().al1().getValue();
        if (value != null && (nextLiveData = value.h) != null) {
            nextLiveData.observeForever((Observer) this.LJIIL.getValue());
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (interfaceC1162204ZtUa2 = interfaceC1591810rPsLJIIJ.Ua()) != null) {
            zBooleanValue = interfaceC1162204ZtUa2.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        LJJJJLL(zBooleanValue);
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ2 != null && (interfaceC1162204ZtUa = interfaceC1591810rPsLJIIJ2.Ua()) != null && (observableOnValueChanged3 = interfaceC1162204ZtUa.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 486), 203))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, (CompositeDisposable) this.LJIJJLI.getValue());
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ3 = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ3 != null && (interfaceC1162204ZtBb = interfaceC1591810rPsLJIIJ3.bb()) != null && (observableOnValueChanged2 = interfaceC1162204ZtBb.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 487), 203))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, (CompositeDisposable) this.LJIJJLI.getValue());
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ4 = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ4 != null && (interfaceC1162204ZtLb = interfaceC1591810rPsLJIIJ4.lb()) != null && (observableOnValueChanged = interfaceC1162204ZtLb.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 488), 203))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, (CompositeDisposable) this.LJIJJLI.getValue());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate ;; hashcode == ");
        sb.append(hashCode());
        ALogger.i("KSongTuningCore", StringBuilderCache.release(sb));
    }

    public final void LJJLIIJ() throws JSONException {
        MusicPanel musicPanel;
        KtvContext.L1.getClass();
        if (C0PWP.LJI().Fl1()) {
            LJJLIIIJLJLI();
            InterfaceC651310PZu interfaceC651310PZuLJ = KSongTuningPanelHelperKt.LJ();
            if (interfaceC651310PZuLJ != null) {
                KtvCoreController value = C0PWP.LJI().nl1().getValue();
                if (value != null) {
                    musicPanel = value.LJIIIIZZ;
                } else {
                    musicPanel = null;
                }
                interfaceC651310PZuLJ.LJI(musicPanel);
            }
            KtvContext.L1.getClass();
            LJJIJLIJ(KtvUtilsKt.LIZ(C269950AbG.LIZ(C0PWP.LJI()), false), false);
            ALogger.i("KSongTuningCore", "syncTuningEffects ;; check currentUserIsSinger");
        }
        C311420C2n.c.getClass();
        if (C648770PQa.LJI() && C648770PQa.LJIIIIZZ()) {
            LJJLIIIJLJLI();
            ALogger.i("KSongTuningCore", "syncTuningEffectsForViceSinger");
        }
        Disposable disposableKl1 = C0PWP.LJI().Kl1(null, false, new AConsumerS102S0100000_15(this, 204));
        if (disposableKl1 != null) {
            RxUtilKt.LIZIZ(disposableKl1, (CompositeDisposable) this.LJIJJLI.getValue());
        }
    }

    @Override // X.C0PQY
    public final void LIZIZ(long j) {
        this.LJII = j;
    }

    @Override // X.C0PQY
    public final void LJJ(boolean z) {
        boolean z2;
        if (z && this.LJI) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJFF = z2;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJLL(boolean z) {
        this.LJ.LIZ.setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC650530PWu
    public final void LJII(boolean z) throws JSONException {
        LiveCore liveCore;
        AudioDeviceModule adm;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null && (adm = liveCore.getADM()) != null) {
            adm.enableExternalSoundCard(z);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJI(boolean z) {
        C648910PQo c648910PQo = this.LJ;
        if (c648910PQo.LIZLLL) {
            c648910PQo.LJ = Boolean.valueOf(z);
        } else {
            LJJLIIIJLLLLLLLZ(z);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIIJ(double d) {
        double d2 = this.LJIILIIL + d;
        this.LJIILIIL = d2;
        double dCoerceAtMost = RangesKt___RangesKt.coerceAtMost(d2, 4.0d);
        this.LJIILIIL = dCoerceAtMost;
        IAudioFilterManager iAudioFilterManager = this.LJIIJJI;
        if (iAudioFilterManager != null) {
            iAudioFilterManager.setPitchShift(dCoerceAtMost);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIJ(double d) {
        double d2 = this.LJIILIIL - d;
        this.LJIILIIL = d2;
        double dCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(d2, -4.0d);
        this.LJIILIIL = dCoerceAtLeast;
        IAudioFilterManager iAudioFilterManager = this.LJIIJJI;
        if (iAudioFilterManager != null) {
            iAudioFilterManager.setPitchShift(dCoerceAtLeast);
        }
    }

    public final void LJJLIIIJJI(List<TuningEffectItem> list) {
        TuningEffectItem tuningEffectItemLIZJ;
        if (list != null && (!list.isEmpty()) && (tuningEffectItemLIZJ = LIZJ()) != null) {
            LJIJJ(tuningEffectItemLIZJ, false);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIIJJI(boolean z) {
        if (!Intrinsics.areEqual(this.LJ.LIZ.getValue(), Boolean.TRUE)) {
            if (z) {
                ToastUtil.centerToast(R.string.__res_0x7f119f2d);
            }
            return false;
        }
        if (!LJIIJ()) {
            if (z) {
                ToastUtil.centerToast(R.string.__res_0x7f119e32);
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIIZ(float f) {
        C0P8T iAudioFilterManagerProxy;
        if (0.0f <= f && f <= LJJJLIIL()) {
            if (isInRealTimeChorus()) {
                PluginProperty<Float> pluginProperty = C0C07.LJJZ;
                Float fValueOf = Float.valueOf(f);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, fValueOf);
            }
            IMultiLinkServiceExternal iMultiLinkServiceExternal = (IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class);
            if (iMultiLinkServiceExternal != null && (iAudioFilterManagerProxy = iMultiLinkServiceExternal.getIAudioFilterManagerProxy(this.LJIIJJI)) != null) {
                iAudioFilterManagerProxy.LIZIZ(f / 100.0f);
            }
            this.LJIJ = f;
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJJ(boolean z) {
        this.LJ.getClass();
        PluginProperty<Boolean> pluginProperty = C0C07.LJIIJJI;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        KtvContext.L1.getClass();
        C0PWP.LJI().Dl1().setValue(Boolean.FALSE);
    }

    @Override // X.InterfaceC650530PWu
    public final void setTuningEffect(String effectName) {
        Object next;
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        List<TuningEffectItem> value = this.LJIIIIZZ.getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    TuningEffectItem tuningEffectItem = (TuningEffectItem) next;
                    if (Intrinsics.areEqual(effectName, tuningEffectItem.getName()) && !tuningEffectItem.isSelected()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TuningEffectItem tuningEffectItem2 = (TuningEffectItem) next;
            if (tuningEffectItem2 != null) {
                LJIJJ(tuningEffectItem2, true);
            }
        }
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIIIIZZ(TuningVolumeType volumeType) {
        Intrinsics.checkNotNullParameter(volumeType, "volumeType");
        if (volumeType == TuningVolumeType.ACCOMPANIMENT_VOLUME) {
            C307620Buv.f.getClass();
            if (!C269530Aaa.LIZLLL() || C269530Aaa.LIZ() != 2) {
                return true;
            }
            ToastUtil.centerToast(R.string.__res_0x7f119de6);
            return false;
        }
        if (volumeType == TuningVolumeType.TONE_VOLUME) {
            C307620Buv.f.getClass();
            if (C269530Aaa.LIZLLL() && C269530Aaa.LIZ() == 2) {
                ToastUtil.centerToast(R.string.__res_0x7f119de3);
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJIIIZ(float f) {
        IAudioFilterManager iAudioFilterManager;
        if (0.0f <= f && f <= LJIL()) {
            float f2 = f / 100.0f;
            if (isInRealTimeChorus()) {
                PluginProperty<Float> pluginProperty = C0C07.LJJLIIIJ;
                Float fValueOf = Float.valueOf(f / LJIL());
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, fValueOf);
            } else {
                PluginProperty<Float> pluginProperty2 = C0C07.LJJLIIIIJ;
                Float fValueOf2 = Float.valueOf(f / LJIL());
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, fValueOf2);
            }
            if (LIZLLL()) {
                IAudioFilterManager iAudioFilterManager2 = this.LJIIJJI;
                if (iAudioFilterManager2 != null) {
                    iAudioFilterManager2.setHardwareEarMonitorVolume(f2);
                }
            } else if (LJJJLL() && (iAudioFilterManager = this.LJIIJJI) != null) {
                iAudioFilterManager.setSoftwareEarMonitorVolume(f2);
            }
            this.LJ.LJII = f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    @Override // X.InterfaceC650530PWu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(boolean r5) {
        /*
            r4 = this;
            java.lang.String r1 = "KSongTuningCore"
            java.lang.String r0 = "closeTuningEffect"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            com.ss.avframework.livestreamv2.filter.IAudioFilterManager r2 = r4.LJIIJJI
            if (r2 == 0) goto L16
            r0 = 2131861292(0x7f119f2c, float:1.9356453E38)
            java.lang.String r1 = X.C1621630sBy.LJJIII(r0)
            r0 = 0
            r2.setTuningParams(r0, r1)
        L16:
            kotlin.Lazy r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJJLJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L63
            if (r5 != 0) goto L63
            androidx.lifecycle.MutableLiveData<java.util.List<com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem>> r0 = r4.LJIIIIZZ
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L59
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L3f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L53
            java.lang.Object r1 = r2.next()
            com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem r1 = (com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem) r1
            r0 = 0
            r1.setSelected(r0)
            r3.add(r1)
            goto L3f
        L53:
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r3)
            if (r1 != 0) goto L5e
        L59:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L5e:
            androidx.lifecycle.MutableLiveData<java.util.List<com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem>> r0 = r4.LJIIIIZZ
            r0.setValue(r1)
        L63:
            java.lang.String r0 = "none"
            r4.LJIILJJIL = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability.KSongTuningCore.LJJJJI(boolean):void");
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJLZIJ(boolean z) throws JSONException {
        MusicPanel musicPanelLJIIJ;
        MusicPanel musicPanelLJIIJ2;
        if (this.LJI != z) {
            InterfaceC651310PZu interfaceC651310PZu = this.LIZIZ;
            if (interfaceC651310PZu != null && interfaceC651310PZu.LJIIJJI()) {
                LJJIJLIJ(z, false);
                KtvContext.L1.getClass();
                InterfaceC649050PRc value = C0PWP.LJI().tl1().getValue();
                if (value != null) {
                    value.LIZLLL(z);
                    return;
                }
                return;
            }
            InterfaceC651310PZu interfaceC651310PZu2 = this.LIZIZ;
            if (interfaceC651310PZu2 != null && (musicPanelLJIIJ2 = interfaceC651310PZu2.LJIIJ()) != null && com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIILL(musicPanelLJIIJ2)) {
                ToastUtil.centerToast(R.string.__res_0x7f119e80);
                return;
            }
            InterfaceC651310PZu interfaceC651310PZu3 = this.LIZIZ;
            if (interfaceC651310PZu3 == null || (musicPanelLJIIJ = interfaceC651310PZu3.LJIIJ()) == null || !com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIILJJIL(musicPanelLJIIJ)) {
                return;
            }
            ToastUtil.centerToast(R.string.__res_0x7f119e82);
        }
    }

    public final boolean LJJLIIIJILLIZJL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTuningEffectAvailable ;; isSinger == ");
        KtvContext.L1.getClass();
        sb.append(C0PWP.LJI().Fl1());
        sb.append("  ;; isViceSinger == ");
        C311420C2n.c.getClass();
        sb.append(C648770PQa.LJIIIIZZ());
        sb.append(" ;; wiredState == ");
        sb.append(this.LJ.LIZ.getValue());
        ALogger.i("KSongTuningCore", StringBuilderCache.release(sb));
        if (KtvSettingHelper.LJFF().getLiveKtvTuningEnable() && Intrinsics.areEqual(this.LJ.LIZ.getValue(), Boolean.TRUE) && (C0PWP.LJI().Fl1() || C648770PQa.LJIIIIZZ())) {
            return true;
        }
        if (z) {
            ToastUtil.centerToast(R.string.__res_0x7f119f2d);
        }
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIJIIJI(float f) {
        Client client;
        C0CBI c0cbiRtcManger;
        if (0.0f <= f && f <= LJJJJIZL()) {
            PluginProperty<Float> pluginProperty = C0C07.LJJLIL;
            Float fValueOf = Float.valueOf(f / LJJJJIZL());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, fValueOf);
            C311420C2n.c.getClass();
            if (C648770PQa.LJFF()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setPlayerVolume ");
                sb.append(f / LJJJJIZL());
                C0AZG.LIZ("KSongTuningCore", StringBuilderCache.release(sb));
                ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
                if (currentClient != null) {
                    currentClient.setPlayerVolume(f / LJJJJIZL());
                }
            } else {
                C0CF1.LLLIIIIL.getClass();
                C0CF1 c0cf1LIZ = C0CC3.LIZ();
                if (c0cf1LIZ != null && (c0cbiRtcManger = c0cf1LIZ.rtcManger()) != null) {
                    client = c0cbiRtcManger.getClient();
                } else {
                    client = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setPlayerVolume  normal ");
                sb2.append(f);
                sb2.append(' ');
                sb2.append(client);
                C0AZG.LIZ("KSongTuningCore", StringBuilderCache.release(sb2));
                if (client != null) {
                    client.LLF((int) f);
                }
            }
            this.LJIILLIIL = f;
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJL(float f) {
        C0P8T iAudioFilterManagerProxy;
        if (0.0f <= f && f <= LJIJ()) {
            float f2 = f / 100.0f;
            if (isInRealTimeChorus()) {
                PluginProperty<Float> pluginProperty = C0C07.LJJZZIII;
                Float fValueOf = Float.valueOf(f / LJIJ());
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, fValueOf);
            } else {
                PluginProperty<Float> pluginProperty2 = C0C07.LJJLL;
                Float fValueOf2 = Float.valueOf(f / LJIJ());
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, fValueOf2);
            }
            Lazy lazy = KtvSettingHelper.LIZ;
            if (((Boolean) KtvSettingHelper.LJJJJJL.getValue()).booleanValue()) {
                IMultiLinkServiceExternal iMultiLinkServiceExternal = (IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class);
                if (iMultiLinkServiceExternal != null) {
                    iAudioFilterManagerProxy = iMultiLinkServiceExternal.getIAudioFilterManagerProxy(this.LJIIJJI);
                    if (iAudioFilterManagerProxy != null) {
                        iAudioFilterManagerProxy.LIZ(f2);
                    }
                } else {
                    iAudioFilterManagerProxy = null;
                }
                if (isInRealTimeChorus()) {
                    if (iAudioFilterManagerProxy != null) {
                        iAudioFilterManagerProxy.LIZIZ(this.LJIJ / 100.0f);
                    }
                } else if (iAudioFilterManagerProxy != null) {
                    iAudioFilterManagerProxy.LIZIZ(f2);
                }
            } else {
                IAudioFilterManager iAudioFilterManager = this.LJIIJJI;
                if (iAudioFilterManager != null) {
                    iAudioFilterManager.setBGMVolume(f2);
                }
            }
            this.LJIIZILJ = f;
        }
    }

    public final void LJJLIIIJLLLLLLLZ(boolean z) {
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa;
        if (z && LIZLLL()) {
            C0PRG.LIZIZ.getClass();
            C0PRG.LJJIIZI(LinkMonitorData.BusinessEchoSdkOpen, new JSONObject());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEchoModeInner ;; open == ");
        sb.append(z);
        ALogger.i("KSongTuningCore", StringBuilderCache.release(sb));
        if (LIZLLL()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setEchoModeInner ;; supportHardWareEcho ;;  open == ");
            sb2.append(z);
            ALogger.i("KSongTuningCore", StringBuilderCache.release(sb2));
            if (((Boolean) KtvSettingHelper.LJJI.getValue()).booleanValue()) {
                LJIIIZ(LJ());
            }
            IAudioFilterManager iAudioFilterManager = this.LJIIJJI;
            if (iAudioFilterManager != null) {
                iAudioFilterManager.setHardwareEchoMode(z);
            }
        } else if (LJJJLL()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setEchoModeInner ;; supportSoftWareEcho ;;  open == ");
            sb3.append(z);
            ALogger.i("KSongTuningCore", StringBuilderCache.release(sb3));
            if (((Boolean) KtvSettingHelper.LJJI.getValue()).booleanValue()) {
                LJIIIZ(LJ());
            }
            IAudioFilterManager iAudioFilterManager2 = this.LJIIJJI;
            if (iAudioFilterManager2 != null) {
                iAudioFilterManager2.setSoftwareEchoMode(z);
            }
        }
        this.LJ.LJIIIIZZ.setValue(Boolean.valueOf(z));
        if (z && !Intrinsics.areEqual(Boolean.valueOf(z), this.LJ.LIZJ) && (interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ()) != null && (interfaceC1162204ZtUa = interfaceC1591810rPsLJIIJ.Ua()) != null && interfaceC1162204ZtUa.getValue().booleanValue() && C0C07.LJIIJJI.LIZ().booleanValue()) {
            this.LJ.LIZJ = Boolean.TRUE;
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJIILIIL(LifecycleOwner owner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LJIIIIZZ.observe(owner, observer);
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJII(LifecycleOwner owner, com.ss.android.ugc.aweme.compat.nullable.Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LJ.LIZIZ.observe(owner, observer);
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIZ(LifecycleOwner owner, com.ss.android.ugc.aweme.compat.nullable.Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LJ.LIZ.observe(owner, observer);
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIJLIJ(boolean z, boolean z2) throws JSONException {
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4ACl1;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        if (!z2 && this.LJI == z) {
            return;
        }
        this.LJI = z;
        C0PRG.LIZIZ.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("isOrigin", z ? 1 : 0);
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessChangeOrigin;
        Intrinsics.checkNotNull(jSONObjectPut);
        C0PRG.LJJIIZI(linkMonitorData, jSONObjectPut);
        IAudioFilterManager iAudioFilterManager = this.LJIIJJI;
        if (iAudioFilterManager != null) {
            iAudioFilterManager.setOriginEnable(z);
        }
        LJJJJJL();
        KtvContext.L1.getClass();
        if (!C0PWP.LJIIIZ() && !C0PWP.LJIIIIZZ()) {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.o) != null) {
                mutableLiveData.setValue(Boolean.valueOf(z));
                return;
            }
            return;
        }
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ == null || (interfaceC1616790s4ACl1 = c650040PUxLIZ.cl1()) == null) {
            return;
        }
        interfaceC1616790s4ACl1.LIZ(Boolean.valueOf(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e A[PHI: r5
      0x002e: PHI (r5v5 java.lang.String) = (r5v0 java.lang.String), (r5v6 java.lang.String) binds: [B:11:0x002c, B:9:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[PHI: r5
      0x0034: PHI (r5v4 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:11:0x002c, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037 A[PHI: r3 r5
      0x0037: PHI (r3v0 java.lang.String) = (r3v4 java.lang.String), (r3v5 java.lang.String) binds: [B:15:0x0035, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r5v1 java.lang.String) = (r5v4 java.lang.String), (r5v5 java.lang.String) binds: [B:15:0x0035, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[PHI: r3 r5
      0x003d: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:17:0x003b, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:17:0x003b, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC650530PWu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(final com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem r9, final boolean r10) {
        /*
            r8 = this;
            java.lang.String r0 = "targetEffect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r8.LJJLIIIJILLIZJL(r10)
            if (r0 != 0) goto Lc
            return
        Lc:
            if (r10 == 0) goto Ld5
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            X.04Zy r0 = r0.tl1()
            java.lang.Object r0 = r0.getValue()
            X.0PRc r0 = (X.InterfaceC649050PRc) r0
            java.lang.String r7 = ""
            if (r0 == 0) goto L2b
            java.lang.String r5 = r0.getEnterFrom()
            if (r5 != 0) goto L2e
        L2b:
            r5 = r7
            if (r0 == 0) goto L34
        L2e:
            java.lang.String r3 = r0.LIZIZ()
            if (r3 != 0) goto L37
        L34:
            r3 = r7
            if (r0 == 0) goto L3d
        L37:
            java.lang.String r2 = r0.LIZ()
            if (r2 != 0) goto L3e
        L3d:
            r2 = r7
        L3e:
            java.lang.String r4 = X.C270760AcZ.LIZLLL()
            java.lang.String r1 = X.C270760AcZ.LIZLLL()
            java.lang.String r6 = r9.getName()
            java.lang.String r0 = "liveType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "roomType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "effectName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r0 = "room_type"
            r4.put(r0, r1)
            java.lang.String r0 = "effect_type"
            r4.put(r0, r6)
            java.lang.String r1 = "function_type"
            java.lang.String r0 = com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJIJIIJI(r7)
            r4.put(r1, r0)
            java.lang.String r1 = com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJIJIIJIL()
            java.lang.String r0 = "user_type"
            r4.put(r0, r1)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.String> r0 = X.C0C07.LJI
            java.lang.Object r0 = r0.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            java.lang.String r1 = "if_default"
            if (r0 == 0) goto Le0
            java.lang.String r0 = "0"
            r4.put(r1, r0)
        L8d:
            java.lang.String r1 = com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJIIZI()
            java.lang.String r0 = "live_type"
            r4.put(r0, r1)
            com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJLIIIJLLLLLLLZ(r4)
            java.lang.String r0 = "enter_from"
            r4.put(r0, r5)
            java.lang.String r0 = "ksong_element_source"
            r4.put(r0, r3)
            java.lang.String r0 = "element_open_method"
            r4.put(r0, r2)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            java.lang.String r1 = r0.getFunctionType2()
            java.lang.String r0 = "function_type2"
            r4.put(r0, r1)
            X.C648850PQi.LIZIZ(r4)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            X.0Aj3 r1 = new X.0Aj3
            r1.<init>()
            r0 = 1
            r2[r0] = r1
            java.lang.String r0 = "anchor_ksong_audio_effect_click"
            r3.sendLog(r0, r4, r2)
        Ld5:
            X.0PQt r1 = r8.LJIIIZ
            X.0PQn r0 = new X.0PQn
            r0.<init>()
            r1.LIZIZ(r9, r0)
            return
        Le0:
            java.lang.String r0 = "1"
            r4.put(r1, r0)
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability.KSongTuningCore.LJIJJ(com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem, boolean):void");
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIJIIJIL(float f, boolean z, boolean z2) {
        if (0.0f <= f && f <= LJJJIL()) {
            float f2 = f / 100.0f;
            if (z) {
                if (isInRealTimeChorus()) {
                    PluginProperty<Float> pluginProperty = C0C07.LJJLIIIJLLLLLLLZ;
                    Float fValueOf = Float.valueOf(f / LJJJIL());
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, fValueOf);
                } else {
                    PluginProperty<Float> pluginProperty2 = C0C07.LJJLIIIJL;
                    Float fValueOf2 = Float.valueOf(f / LJJJIL());
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, fValueOf2);
                }
            }
            if (z2) {
                this.LJIILL = f;
            }
            IAudioFilterManager iAudioFilterManager = this.LJIIJJI;
            if (iAudioFilterManager != null) {
                iAudioFilterManager.setVoiceVolume(f2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateVoiceVolume ");
            sb.append(f2);
            C0AZG.LIZ("KSongTuningCore", StringBuilderCache.release(sb));
            C630650Ohg.LIZ(f2, "KSongTuningCore#updateVoiceVolume");
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJZI(String reason, Function1 callback, boolean z) {
        C0CBI c0cbiRtcManger;
        Client client;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCellularConfig : ");
        sb.append(z);
        sb.append(", reason : ");
        sb.append(reason);
        ALogger.i("KSongTuningCore", StringBuilderCache.release(sb));
        C0CF1.LLLIIIIL.getClass();
        C0CF1 c0cf1LIZ = C0CC3.LIZ();
        if (c0cf1LIZ != null && (c0cbiRtcManger = c0cf1LIZ.rtcManger()) != null && (client = c0cbiRtcManger.getClient()) != null) {
            client.LLJLILLLLZIIL(z, z, z, false, false);
        }
        callback.invoke(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01b5  */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0PQt] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public KSongTuningCore(X.InterfaceC639450Ovs r6, com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability.KSongTuningMusicControl r7, java.lang.ref.WeakReference r8) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability.KSongTuningCore.<init>(X.0Ovs, com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability.KSongTuningMusicControl, java.lang.ref.WeakReference):void");
    }
}
