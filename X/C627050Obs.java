package X;

import Y.ARunnableS351S0100000_15;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;
import com.bytedance.ieslivestreamsdk.audio.AudioSinkForPipeline;
import com.bytedance.ieslivestreamsdk.audio.filter.LiveCoreKaraokFilter2;
import com.bytedance.ieslivestreamsdk.legacy.AudioDeviceModuleImpl2;
import com.bytedance.ieslivestreamsdk.legacy.LiveStreamPrinter;
import com.bytedance.live.pipenode.VeLiveFrame;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Obs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627050Obs extends VeLivePipeNode implements InterfaceC627350OcM, AudioDeviceModule.Observer, C0P8A, AudioCapturer.AudioCaptureObserver {
    public final AudioDeviceModule a;
    public final AudioSinkForPipeline b;
    public final AudioDeviceModuleImpl2 c;
    public final PthreadHandlerThreadV2 d;
    public final TransmitHandler e;
    public C627090Obw f;
    public final LiveCoreKaraokFilter2 g;
    public final AtomicBoolean h;

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final boolean onProcess(VeLiveFrame veLiveFrame, boolean z) {
        return false;
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final synchronized void release() {
        if (this.mReleased) {
            return;
        }
        C2268621Dk9.LIZ(this.e, new ARunnableS351S0100000_15(this, 18));
        super.release();
        try {
            this.d.quitSafely();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.nodes.scr1.AudioDeviceModuleNode", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            this.d.quit();
        }
    }

    public C627050Obs(String str) {
        super(str, true);
        this.h = new AtomicBoolean(false);
        AudioSinkForPipeline audioSinkForPipeline = new AudioSinkForPipeline(this);
        this.b = audioSinkForPipeline;
        setupNode(audioSinkForPipeline.LIZ());
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LiveWorkThread");
        this.d = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "AudioDeviceModuleNode_<init>_mHandler");
        this.e = transmitHandler;
    }

    @Override // X.C0P8A
    public final void onAudioDeviceStatus(JSONArray jSONArray) {
        try {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, 0);
            if (JSONObjectProtectorUtils.getInt(jSONObject, "type") == 1) {
                LIZIZ(JSONObjectProtectorUtils.getInt(jSONObject, "type"), 0, 0, JSONObjectProtectorUtils.getBoolean(jSONObject, "is_mute"));
            } else {
                LIZIZ(JSONObjectProtectorUtils.getInt(jSONObject, "type"), JSONObjectProtectorUtils.getInt(jSONObject, "loudness_db"), JSONObjectProtectorUtils.getInt(jSONObject, "abnormal_continue_time_in_ms"), false);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.nodes.scr1.AudioDeviceModuleNode", "oaudevsta", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final boolean onSetStatus(int i) {
        if (i != VeLivePipeNode.VeLiveStatusNull) {
            if (i == VeLivePipeNode.VeLiveStatusPause) {
                if (this.h.get()) {
                    synchronized (this) {
                        this.h.set(false);
                        this.a.stopRecording();
                        LIZJ(9, 0, 0);
                    }
                    return true;
                }
            } else if (i != VeLivePipeNode.VeLiveStatusReady && i == VeLivePipeNode.VeLiveStatusPlaying && !this.h.get()) {
                int iStartRecording = this.a.startRecording();
                this.h.set(true);
                if (iStartRecording != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AudioDeviceModule.startRecording() failed: ");
                    sb.append(iStartRecording);
                    AVLog.ioe("AudioDeviceModuleNode", StringBuilderCache.release(sb));
                    Exception exc = new Exception("ADM startRecording error.");
                    C627090Obw c627090Obw = this.f;
                    if (c627090Obw != null) {
                        c627090Obw.LJFF.LIZ(7, iStartRecording, exc);
                    }
                }
                this.a.addAudioSink(4, this.b);
                LIZJ(8, 0, 0);
            }
        }
        return true;
    }

    public C627050Obs(C627040Obr c627040Obr) throws JSONException {
        boolean z;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        this(c627040Obr.LIZ);
        this.f = c627040Obr.LJIIIZ;
        C627080Obv c627080Obv = new C627080Obv();
        c627080Obv.LIZ = this;
        c627080Obv.LIZIZ = c627040Obr.LJIIJ;
        c627080Obv.LIZJ = this.e;
        c627080Obv.LIZLLL = c627040Obr.LIZIZ;
        c627080Obv.LJ = c627040Obr.LIZJ;
        c627080Obv.LJFF = c627040Obr.LIZLLL;
        c627080Obv.LJI = c627040Obr.LJ;
        c627080Obv.LJII = c627040Obr.LJFF;
        c627080Obv.LJIIIIZZ = c627040Obr.LJI;
        c627080Obv.LJIIIZ = false;
        c627080Obv.LJIIJ = c627040Obr.LJII;
        c627080Obv.LJIIJJI = c627040Obr.LJIIIIZZ;
        c627080Obv.LJIIL = false;
        AudioDeviceModule audioDeviceModule = new AudioDeviceModule(c627080Obv);
        this.a = audioDeviceModule;
        C627090Obw c627090Obw = c627040Obr.LJIIIZ;
        if (c627090Obw != null) {
            LiveStreamBuilder liveStreamBuilder = c627090Obw.LJ;
            if (liveStreamBuilder instanceof LiveCore.Builder) {
                LiveCore.Builder builder = (LiveCore.Builder) liveStreamBuilder;
                audioDeviceModule.enableAecOnHeadSetMode(builder.isEnableAecOnHeadsetMode());
                audioDeviceModule.enableAecAutoSwitch(builder.isEnableAecAutoSwitch());
                audioDeviceModule.setAudioQuantizeGapPeriod(builder.getAudioQuantizeGapPeriod());
                audioDeviceModule.enableAuxReport(builder.isEnableAuxReport());
                audioDeviceModule.enableBuiltInAEC(!builder.isEnableAecAutoSwitch());
                audioDeviceModule.enableNew3ARmsStatistics(builder.enableNew3ARmsStatistics());
                audioDeviceModule.enableEchoMode(false);
                audioDeviceModule.getRenderMixer().setEnable(true);
                TEBundle tEBundle = new TEBundle();
                audioDeviceModule.getRenderMixer().getParameter(tEBundle);
                tEBundle.setBool("adm_render_mix_enable_read_mode", builder.isEnableADMRenderReadMode());
                audioDeviceModule.getRenderMixer().setParameter(tEBundle);
                tEBundle.release();
                audioDeviceModule.setupHeadsetListener();
                audioDeviceModule.setTimeSyncMode(builder.getPushBase().timestampSynMode);
                audioDeviceModule.enableEarMonitorRoute(builder.getPushBase().enableEarMonitorRoute);
                audioDeviceModule.setServerMixStopBaestream(builder.getPushBase().stopBaePushStreamWhenServerMix);
                audioDeviceModule.enableAudioSinkStartOpt(builder.getPushBase().audioRenderSinkStartOpt);
                com.bytedance.ieslivestreamsdk.audio.TEBundle parameter = audioDeviceModule.getParameter();
                if (builder.getPushBase().samiDiagnosisInVpaas != null) {
                    JSONObject jSONObject = builder.getPushBase().samiDiagnosisInVpaas;
                    try {
                        parameter.LJIIIIZZ("SamiDiagnosisParameters", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "SamiDiagnosisParameters")));
                        parameter.LJIIIIZZ("SamiDiagnosisThresholds", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "SamiDiagnosisThresholds")));
                        parameter.LJIIIIZZ("SamiDiagnosisModelPath", JSONObjectProtectorUtils.getString(jSONObject, "SamiDiagnosisModelPath"));
                        parameter.LJ("SamiEnableDiagnosis", JSONObjectProtectorUtils.getBoolean(jSONObject, "SamiEnableDiagnosis"));
                        parameter.LJIIIIZZ("SamiDiagnosisSwitch", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "SamiDiagnosisSwitch")));
                        parameter.LJII("SamiDiagnosisSwitchSampleFreq", JSONObjectProtectorUtils.getLong(jSONObject, "SamiDiagnosisSwitchSampleFreq"));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.nodes.scr1.AudioDeviceModuleNode", "inp", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                parameter.LJ("delay_enable_aec", builder.getPushBase().mDelayEnableAec);
                parameter.LJI("audio_db_cal_switch", builder.getAudioCalDBSwitch());
                parameter.LJI("audio_sample", builder.getAudioCaptureSampleHZ());
                parameter.LJI("audio_channels", builder.getAudioCaptureChannel());
                parameter.LJI("adm_audio_cap_sample_voip_mode", builder.getAudioCaptureSampleHZOnVoIP());
                parameter.LJI("adm_audio_cap_channel_voip_mode", builder.getAudioCaptureChannelOnVoIP());
                if (builder.usingAecV2Algorithm()) {
                    parameter.LJI("adm_enable_agc", builder.usingAudioAgcOnAecV2Mode() ? 1 : 0);
                    parameter.LJI("adm_enable_ns", builder.usingAudioRNNoise());
                    parameter.LJ("enable_aec_v2", true);
                } else {
                    parameter.LJFF("adm_aec_volume_coeff", 2.0d);
                }
                parameter.LJFF("noise_suppress", builder.getNoiseSuppress());
                parameter.LJ("enable_auto_volume", builder.isEnableAutoVolume());
                parameter.LJ("enable_ns_work_thread", builder.getPushBase().enableNsInWorkThread);
                parameter.LJ("enableStereoProcess", builder.getPushBase().enableStereoProcess);
                if (builder.getAudioCaptureDevice() == 5) {
                    parameter.LJ("adm_enable_audio_high_quality", builder.isEnableAudioHighQuality());
                    parameter.LJ("adm_using_direct_echo", true);
                    if (builder.getAudioQuantizeGapPeriod() > 0) {
                        parameter.LJI("adm_audio_record_power_gap_ms", builder.getAudioQuantizeGapPeriod());
                    }
                }
                StringBuilder sb = new StringBuilder("ADM: Using audio adm as captuer [");
                if (builder.getAudioCaptureDevice() == 5) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append("]");
                AVLog.iod("AudioDeviceModuleNode", sb.toString());
                AVLog.iod("AudioDeviceModuleNode", "ADM: Using audio echo at adm [" + parameter.LIZIZ("adm_using_direct_echo") + "]");
                AVLog.iod("AudioDeviceModuleNode", "ADM: Using audio high quality [" + builder.isEnableAudioHighQuality() + "]");
                AVLog.iod("AudioDeviceModuleNode", "ADM: Using audio AecV2 [" + builder.usingAecV2Algorithm() + " ns " + builder.usingAudioRNNoise() + "]");
                AVLog.iod("AudioDeviceModuleNode", "ADM: audio capture config  " + builder.getAudioCaptureSampleHZOnVoIP() + "HZ@" + builder.getAudioCaptureChannelOnVoIP() + "c on VoIP mode");
                parameter.LJI("adm_audio_player_channel", builder.getAudioChannel());
                parameter.LJI("adm_audio_player_sample", builder.getAudioSampleHZ());
                parameter.LJI("audio_bit_width", builder.getAudioBitwidth());
                parameter.LJI("audio_aec_auto_switch", builder.isEnableAecAutoSwitch() ? 1 : 0);
                parameter.LJ("adm_enable_filter_optimized", builder.isEnableByteAudioFilterOptimize());
                JSONObject admServerCfg = builder.getAdmServerCfg();
                if (builder.getAdmType() == 1) {
                    if (admServerCfg != null) {
                        if (builder.getPushBase().settinsByteAudioConfigLevel) {
                            parameter.LJI("byteaudio_engine_opt_set_config_level", 1);
                        }
                        AVLog.iod("AudioDeviceModuleNode", "ByteAudio: server config:" + admServerCfg);
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(admServerCfg);
                    }
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                } else if (admServerCfg != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(admServerCfg);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                parameter.LJIIIIZZ("adm_server_cfg", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                parameter.LJ("adm_audio_player_force_media_mode", true);
                parameter.LJI("adm_support_hardware_ear_monitor", builder.getPushBase().supportHardWareEarMonitor);
                if (builder.getPushBase().admHardwareAudioEffectTable != null) {
                    parameter.LJIIIIZZ("adm_hardware_audio_effect_table", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(builder.getPushBase().admHardwareAudioEffectTable));
                }
                try {
                    JSONObject jSONObject2 = builder.getPushBase().admHardwareAudioEffectTable;
                    if (jSONObject2 != null) {
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            int i = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject2, next), "effect");
                            int i2 = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject2, next), "eq");
                            parameter.LJI("adm_hardware_audio_effect_table_" + next + "_effect", i);
                            parameter.LJI("adm_hardware_audio_effect_table_" + next + "_eq", i2);
                        }
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ieslivestreamsdk.nodes.scr1.AudioDeviceModuleNode", "set3harearmo", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                parameter.LJ("fix_single_chorus_two_voices", builder.getPushBase().enableSingleChorusTwoVoicesFix);
                if (builder.getPushBase().enableOptimizeAudioMicObserver) {
                    parameter.LJ("enable_optimize_mic_observer", builder.getPushBase().enableOptimizeAudioMicObserver);
                }
                if (builder.getPushBase().enableAudioTimestampAscend) {
                    parameter.LJ("enable_audio_timestamp_ascend", builder.getPushBase().enableAudioTimestampAscend);
                }
                parameter.LJ("enable_sami_men_leak_fix", builder.getPushBase().enableSamiMemLeakFix);
                this.a.setParameter(parameter);
                parameter.release();
            }
        }
        this.a.setAudioCaptureObserver(this);
        this.a.addAudioSink(4, this.b);
        AudioDeviceModuleImpl2 audioDeviceModuleImpl2 = new AudioDeviceModuleImpl2(this.a);
        this.c = audioDeviceModuleImpl2;
        C627090Obw c627090Obw2 = c627040Obr.LJIIIZ;
        this.f = c627090Obw2;
        if (c627090Obw2 != null) {
            c627090Obw2.LIZ = this.a;
            c627090Obw2.LIZIZ = audioDeviceModuleImpl2;
            boolean z2 = c627090Obw2.LJ.getPushBase().enableKaraokFilterCpp;
            LiveCoreKaraokFilter2 liveCoreKaraokFilter2 = new LiveCoreKaraokFilter2(this.a, this.e, this.f.LJ);
            this.g = liveCoreKaraokFilter2;
            if (this.a != null && !liveCoreKaraokFilter2.isDummy() && !z2) {
                this.a.setAudioProcessor(null);
            }
            AudioDeviceModule audioDeviceModule2 = this.a;
            if (audioDeviceModule2 != null) {
                audioDeviceModule2.enableCalculateAudioLoudness(this.f.LJ.isEnableCalculateAudioLoudness());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("enableCalculateAudioLoudness enable: ");
                sb2.append(this.f.LJ.isEnableCalculateAudioLoudness());
                AVLog.iod("AudioDeviceModuleNode", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer.AudioCaptureObserver
    public final void onAudioCaptureError(int i, Exception exc) {
        C627090Obw c627090Obw = this.f;
        if (c627090Obw != null) {
            c627090Obw.LJFF.LIZ(3, i, exc);
        }
    }

    public final void LIZJ(int i, int i2, int i3) {
        C627090Obw c627090Obw = this.f;
        if (c627090Obw != null) {
            c627090Obw.LJFF.LIZIZ(i, i2, i3);
        }
    }

    @Override // com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.Observer
    public final void onADMInfo(int i, int i2, long j) {
        switch (i) {
            case 0:
                LIZJ(33, i2, (int) j);
                break;
            case 1:
                LIZJ(32, i2, (int) j);
                break;
            case 2:
                LIZJ(22, i2, 0);
                break;
            case 3:
                LIZJ(23, i2, 0);
                break;
            case 4:
                LIZJ(24, i2, 0);
                break;
            case 5:
                C627090Obw c627090Obw = this.f;
                if (c627090Obw != null) {
                    C627060Obt c627060Obt = c627090Obw.LJFF;
                    c627060Obt.getClass();
                    try {
                        ILiveStream.ILiveStreamDataListener iLiveStreamDataListener = c627060Obt.LIZLLL;
                        if (iLiveStreamDataListener != null) {
                            iLiveStreamDataListener.onData(1, i2, 0);
                        }
                        LiveStreamPrinter.INSTANCE.println("reportDataInfo code1: 1, code2: " + i2 + ", code3: 0");
                        break;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.lis2.ListenerManager", "reportDataInfo", "java/lang/Throwable", ProfileManager.VERSION);
                        return;
                    }
                }
                break;
            case 6:
                LIZJ(25, i2, 0);
                break;
            case 7:
                LIZJ(26, i2, 0);
                break;
            case 10:
                LIZJ(31, i2, (int) j);
                break;
            case 11:
                LIZJ(36, i2, (int) j);
                break;
        }
    }

    public final void LIZIZ(int i, int i2, int i3, boolean z) {
        C627090Obw c627090Obw = this.f;
        if (c627090Obw != null) {
            C627060Obt c627060Obt = c627090Obw.LJFF;
            c627060Obt.getClass();
            try {
                ILiveStream.ILiveStreamAudioDeviceInfoListener iLiveStreamAudioDeviceInfoListener = c627060Obt.LIZIZ;
                if (iLiveStreamAudioDeviceInfoListener != null) {
                    iLiveStreamAudioDeviceInfoListener.onInfo(i, z, i2, i3);
                }
                LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportAudioDeviceInfo type: ");
                sb.append(i);
                sb.append(", isMute: ");
                sb.append(z);
                sb.append(", loudnessDb: ");
                sb.append(i2);
                sb.append(", abnormalContinueTimeInMs: ");
                sb.append(i3);
                liveStreamPrinter.println(StringBuilderCache.release(sb));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.lis2.ListenerManager", "reportAudioDeviceInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
