package X;

import Y.ARunnableS371S0100000_35;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.vesdk.TERecorder;
import com.ss.android.vesdk.VEAudioCapture;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.camera.ICameraCapture;
import com.ss.android.vesdk.camera.ICameraPreview;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.runtime.persistence.VESP;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762100vqX implements InterfaceC1755810vgO {
    public final /* synthetic */ TERecorder LIZ;
    public AsyncContext _async_context;

    @Override // X.InterfaceC1755810vgO
    public final void onCallback(int i, int i2, float f, String str) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ(i, i2, f, str);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C1762100vqX(TERecorder tERecorder) {
        this.LIZ = tERecorder;
    }

    @Override // X.InterfaceC1755810vgO
    public final void LIZ(int i, int i2, float f, long j) {
        Iterator it = ((ArrayList) this.LIZ.LJIIJ()).iterator();
        while (it.hasNext()) {
            VECommonCallback vECommonCallback = (VECommonCallback) it.next();
            if (vECommonCallback != null) {
                vECommonCallback.onCallBackForTrack(i, i2, f, j);
            }
        }
    }

    public final void LIZIZ(int i, final int i2, float f, String str) throws JSONException, InterruptedException {
        InterfaceC1763570vsu interfaceC1763570vsu;
        List<C1764030vte> listLIZJ;
        VEAudioCapture vEAudioCapture;
        ICameraCapture iCameraCapture;
        ICameraPreview iCameraPreview;
        long j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Callback:: type: 0x");
        sb.append(Integer.toHexString(i));
        sb.append("; msg: ");
        sb.append(str);
        C1765120vvP.LIZ("TERecorder", StringBuilderCache.release(sb));
        this.LIZ.LJIIIZ(i, i2, str);
        if (i == VEInfo.TE_RECORD_INFO_RECORD_STOPPED) {
            this.LIZ.LJJJJI.post(new Runnable() { // from class: X.0vr4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VEListener.VECallListener vECallListener = this.b.LIZ.LJIJ;
                    if (vECallListener != null) {
                        vECallListener.onDone(i2);
                    }
                    TERecorder tERecorder = this.b.LIZ;
                    tERecorder.LJIJ = null;
                    if (tERecorder.LJJJJIZL) {
                        tERecorder.LJIILL(1022, i2, "stopRecord in stopPreview!!");
                        this.b.LIZ.LJJJJIZL = false;
                    }
                }
            });
            C1763970vtY.LJIIIZ(0);
        } else if (i == VEInfo.TE_RECORD_INFO_START_RECORD) {
            TERecorder tERecorder = this.LIZ;
            tERecorder.LJJIIZ = 0;
            tERecorder.LJJJJI.post(new Runnable() { // from class: X.0vrD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VEListener.VECallListener vECallListener = this.b.LIZ.LJIIZILJ;
                    if (vECallListener != null) {
                        vECallListener.onDone(i2);
                    }
                    this.b.LIZ.LJIIZILJ = null;
                }
            });
        } else if (i == VEInfo.TE_RECORD_INFO_PREPLAY_STOPPED) {
            VEListener.VECallListener vECallListener = this.LIZ.LJIJI;
            if (vECallListener != null) {
                vECallListener.onDone(i2);
            }
        } else if (i == 1051) {
            C1768290w0W.LIZ("TECamera-start");
            TERecorder tERecorder2 = this.LIZ;
            if (tERecorder2.LIZJ != null && (iCameraPreview = tERecorder2.LJII) != null && i2 == 0) {
                tERecorder2.LIZJ(iCameraPreview, false);
            } else if (i2 == 1 && (iCameraCapture = tERecorder2.LJI) != null) {
                tERecorder2.LIZJ(iCameraCapture, false);
            }
            C1768290w0W.LIZIZ();
        } else if (i == 1000) {
            TERecorder tERecorder3 = this.LIZ;
            if (tERecorder3.mIsBindingViewMode && tERecorder3.LJI != null) {
                ((ReentrantLock) tERecorder3.LJJLIIIJILLIZJL).lock();
                while (true) {
                    this.LIZ.getClass();
                    try {
                        this.LIZ.LJJLIIIJJI.await();
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.TERecorder$1", "com_ss_android_vesdk_TERecorder$1_fork_by_transmit_onCallback", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        } else if (i == VEInfo.TE_RECORD_INFO_ENGINE_INIT) {
            TERecorder tERecorder4 = this.LIZ;
            if (tERecorder4.mIsBindingViewMode) {
                ((ReentrantLock) tERecorder4.LJJLIIIJLJLI).lock();
                TERecorder tERecorder5 = this.LIZ;
                tERecorder5.LJJLIIJ = true;
                tERecorder5.LJJLIIIJLLLLLLLZ.signalAll();
                ((ReentrantLock) this.LIZ.LJJLIIIJLJLI).unlock();
                TERecorder tERecorder6 = this.LIZ;
                VEDisplaySettings vEDisplaySettings = tERecorder6.LJJJLIIL;
                if (vEDisplaySettings != null) {
                    tERecorder6.setDisplaySettings(vEDisplaySettings);
                }
            }
        } else if (i == VEInfo.TE_INFO_COUNT_OF_LAST_FRAG_FRAMES) {
            this.LIZ.LJJIIZ = i2;
        } else if (i == VEInfo.TE_INFO_RECORD_NEED_MIC) {
            TERecorder tERecorder7 = this.LIZ;
            if (tERecorder7.LJIIJJI() == 0 && (vEAudioCapture = tERecorder7.mVEAudioCapture) != null) {
                vEAudioCapture.start(tERecorder7.LJLL);
            }
        } else if (i != VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN) {
            if (i == VEInfo.TE_INFO_PREVIEW_RENDER_FPS) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preview render fps = ");
                sb2.append(f);
                C1765120vvP.LIZ("TERecorder", StringBuilderCache.release(sb2));
                this.LIZ.previewRenderFps = f;
            } else if (i == VEInfo.TE_INFO_PREVIEW_SUB_RENDER_FPS) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("preview sub render fps = ");
                sb3.append(f);
                C1765120vvP.LIZ("TERecorder", StringBuilderCache.release(sb3));
                this.LIZ.previewSubRenderFps = f;
            } else if (i == VEInfo.TE_INFO_CAMERA_OPEN_PREVIEW_FIRST_N_FRAME_INTERVALS_AVERAGE) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("camera open preview first n frame intervals average = ");
                sb4.append(f);
                C1765120vvP.LIZ("TERecorder", StringBuilderCache.release(sb4));
                this.LIZ.cameraOpenpreviewFirstNFrameIntervalsAverageMS = f;
            } else if (i == VEInfo.TE_INFO_PREVIEW_FIRST_N_FRAME_INTERVALS_AVERAGE) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("preview first n frame intervals average = ");
                sb5.append(f);
                C1765120vvP.LIZ("TERecorder", StringBuilderCache.release(sb5));
                this.LIZ.previewFirstNFrameIntervalsAverageMS = f;
            } else if (i == VEInfo.TE_INFO_RECORD_FIRST_N_FRAME_INTERVALS_AVERAGE) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("encode first n frame intervals average = ");
                sb6.append(f);
                C1765120vvP.LIZ("TERecorder", StringBuilderCache.release(sb6));
                this.LIZ.recordFirstNFrameIntervalsAverageMS = f;
            } else if (i == VEInfo.TE_INFO_RECORD_RENDER_FPS) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("record render fps = ");
                sb7.append(f);
                C1765120vvP.LIZ("TERecorder", StringBuilderCache.release(sb7));
                this.LIZ.recordRenderFps = f;
            } else if (i == VEInfo.TE_INFO_RECORD_WRITE_FPS) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("record write fps = ");
                sb8.append(f);
                C1765120vvP.LIZ("TERecorder", StringBuilderCache.release(sb8));
                this.LIZ.recordWriteFps = f;
            } else if (i == VEInfo.TE_INFO_PREVIEW_FRAME_SCREEN) {
                VERecorder.OnFrameAvailableListenerExt onFrameAvailableListenerExt = this.LIZ.mOnFrameAvailableListenerExt;
                if (onFrameAvailableListenerExt != null) {
                    onFrameAvailableListenerExt.OnFrameAvailable(null);
                }
            } else if (i == 1093) {
                TERecorder tERecorder8 = this.LIZ;
                if (tERecorder8.LJII != null) {
                    if (i2 == 1) {
                        if (tERecorder8.LJLJJLL.LIZJ().size() != 2) {
                            this.LIZ.LJLJJLL.LIZIZ();
                            C1763750vtC<C1764030vte> capturePipelines = this.LIZ.LIZJ.getCapturePipelines();
                            if (capturePipelines.LIZJ().size() == 1) {
                                C1765120vvP.LJI("TERecorder", "switchSingleOrDualCamera, use the single camera pipeline as the first pipeline of dual-camera.");
                                listLIZJ = capturePipelines.LIZJ();
                            } else {
                                TERecorder tERecorder9 = this.LIZ;
                                listLIZJ = tERecorder9.LIZJ.createCapturePipeline(tERecorder9.LJII, false).LIZJ();
                            }
                            TERecorder tERecorder10 = this.LIZ;
                            List<C1764030vte> listLIZJ2 = tERecorder10.LJLJJL.createCapturePipeline(tERecorder10.LJII, false).LIZJ();
                            Iterator<C1764030vte> it = listLIZJ.iterator();
                            while (it.hasNext()) {
                                this.LIZ.LJLJJLL.LIZ(it.next());
                            }
                            for (C1764030vte c1764030vte : listLIZJ2) {
                                c1764030vte.LJFF = false;
                                this.LIZ.LJLJJLL.LIZ(c1764030vte);
                            }
                        }
                        TERecorder tERecorder11 = this.LIZ;
                        ICameraPreview iCameraPreview2 = tERecorder11.LJII;
                        if (iCameraPreview2 instanceof VECameraCapture) {
                            C1763750vtC<C1764030vte> c1763750vtC = tERecorder11.LJLJJLL;
                            ((VECameraCapture) iCameraPreview2).j = c1763750vtC;
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("addCapturePipelines, pipelines = ");
                            sb9.append(c1763750vtC.LIZJ());
                            C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb9));
                            C1765120vvP.LJI("TERecorder", "switchSingleOrDualCamera, add dual-camera capture pipelines.");
                        }
                    } else if (i2 == 0) {
                        C1763750vtC<C1764030vte> capturePipelines2 = tERecorder8.LIZJ.getCapturePipelines();
                        if ((this.LIZ.LJII instanceof VECameraCapture) && capturePipelines2.LIZJ().size() == 1) {
                            ((VECameraCapture) this.LIZ.LJII).j = capturePipelines2;
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("addCapturePipelines, pipelines = ");
                            sb10.append(capturePipelines2.LIZJ());
                            C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb10));
                            C1765120vvP.LJI("TERecorder", "switchSingleOrDualCamera, add single camera capture pipeline.");
                        }
                    }
                }
            } else if (i == VEInfo.TE_RECORD_INFO_PERFORMANCE_DYNAMIC_CONTROL) {
                C1765120vvP.LJI("TERecorder", "performance callback");
            } else if (i == VEInfo.TE_INFO_RECORD_RENDER_BLUR_END) {
                Pair pair = (Pair) ((HashMap) this.LIZ.LJJIIJ).get(31);
                if (pair != null && (interfaceC1763570vsu = ((VEBaseFilterParam) pair.first).callback) != null) {
                    interfaceC1763570vsu.LIZ();
                    C1765120vvP.LIZ("TERecorder", "first blur frame render end");
                }
            } else if (i == VEInfo.TE_MSG_AUDIO_BACKEND_READY) {
                C1765120vvP.LJI("TERecorder", "backend ready");
                TERecorder tERecorder12 = this.LIZ;
                tERecorder12.mIsBackendReady = true;
                VEEffectFilterParam vEEffectFilterParam = tERecorder12.mEffectFilterparam;
                if (vEEffectFilterParam != null) {
                    tERecorder12.switchEffect(vEEffectFilterParam);
                    this.LIZ.mEffectFilterparam = null;
                }
            } else if (i == VEInfo.TE_MSG_AUDIO_BACKEND_DESTROY) {
                C1765120vvP.LJI("TERecorder", "backend destroy");
                this.LIZ.mIsBackendReady = false;
            }
        }
        if (i != VEInfo.TE_RECORD_INFO_ENGINE_START || i2 != -124) {
            this.LIZ.LJIILLIIL(i, i2, f, str);
            TERecorder tERecorder13 = this.LIZ;
            tERecorder13.getClass();
            if (i == VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN && VEConfigCenter.getInstance().getValueIgnoreByteBench("veabtest_delay_report_camera_capacity", false).booleanValue() && (tERecorder13.LJII instanceof VECameraCapture) && !((Boolean) VESP.LIZIZ().LIZ("camera_capacity_reported", Boolean.FALSE)).booleanValue()) {
                VECameraCapture vECameraCapture = (VECameraCapture) tERecorder13.LJII;
                ARunnableS371S0100000_35 aRunnableS371S0100000_35 = new ARunnableS371S0100000_35(tERecorder13, 20);
                if (vECameraCapture.k != null) {
                    TECameraServer.INSTANCE.collectCameraCapabilities(aRunnableS371S0100000_35);
                }
                VESP.LIZIZ().LIZLLL(Boolean.TRUE, "camera_capacity_reported", false);
            }
        }
        this.LIZ.getClass();
        if (i != VEInfo.TE_INFO_PREVIEW_RENDER_FPS && i != VEInfo.TE_INFO_RECORD_RECORDING_BGM_TIMESTAMP) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i2);
                jSONObject.put("recordType", i);
                if (i == VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            j = jCurrentTimeMillis - C1763460vsj.LIZIZ;
                            jSONObject.put("duration", j);
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("First frame of switchCamera, te_preview_switch_camera_screen_time = ");
                            sb11.append(jCurrentTimeMillis - C1763460vsj.LIZIZ);
                            sb11.append("ms, facing = ");
                            sb11.append(str);
                            C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb11));
                        } else {
                            j = 0;
                        }
                    } else {
                        j = jCurrentTimeMillis - C1763460vsj.LIZ;
                        jSONObject.put("duration", j);
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("First frame of openCamera, te_preview_first_frame_screen_time = ");
                        sb12.append(jCurrentTimeMillis - C1763460vsj.LIZ);
                        sb12.append("ms, facing = ");
                        sb12.append(str);
                        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb12));
                    }
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("first frame screen cost ");
                    sb13.append(j);
                    sb13.append("ms, ret = ");
                    sb13.append(i2);
                    C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb13));
                }
                C1765520vw3.onEvent("vesdk_event_record_performance", jSONObject, "performance");
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ve.ter", "mod", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }
}
