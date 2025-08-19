package Y;

import X.AbstractC659440Pn1;
import X.C0OZK;
import X.C0OZN;
import X.C0OZO;
import X.C0P0B;
import X.C0P8Q;
import X.C0P8R;
import X.C0Q71;
import X.C0Q7A;
import X.C0Q7G;
import X.C0QJY;
import X.C0QK2;
import X.C1435400nLb;
import X.C1449060nhd;
import X.C1479980oVV;
import X.C1621630sBy;
import X.C1G0W;
import X.C289870BHq;
import X.C442650HHg;
import X.C627050Obs;
import X.C630620Ohd;
import X.C639520Ovz;
import X.C643350P5e;
import X.C657550Pjy;
import X.C657570Pk0;
import X.C672780QKj;
import X.C672790QKk;
import X.InterfaceC1447900nfl;
import X.InterfaceC2399651Iq0;
import X.InterfaceC639450Ovs;
import X.InterfaceC672850QKq;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ieslivestreamsdk.log.LiveStreamLogService;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.avframework.livestreamv2.LiveStream;
import com.ss.avframework.livestreamv2.log.ILogUploader;
import com.ss.avframework.livestreamv2.utils.TinyGLTextureFrameBufferPool;
import com.ss.avframework.livestreamv2.utils.TinyTextureBufferPool;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class ARunnableS351S0100000_15 implements Runnable {
    public final int $t;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        ((TinyTextureBufferPool) aRunnableS351S0100000_15.l0).release();
    }

    public static final void run$1(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        ((TinyGLTextureFrameBufferPool) aRunnableS351S0100000_15.l0).release();
    }

    public static final void run$11(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        ((C1G0W) aRunnableS351S0100000_15.l0).LJIIL.setLength(0);
    }

    public static final void run$14(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        C0P8Q c0p8q = (C0P8Q) aRunnableS351S0100000_15.l0;
        if (c0p8q.LJI != c0p8q.LJFF) {
            c0p8q.LIZ(c0p8q.LJI);
        }
    }

    public static final void run$17(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        C0P8R c0p8r = (C0P8R) aRunnableS351S0100000_15.l0;
        if (c0p8r.LJI != c0p8r.LJFF) {
            c0p8r.LIZ(c0p8r.LJI);
        }
    }

    public static final void run$19(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        BitmapFactory.decodeResource(((Context) aRunnableS351S0100000_15.l0).getResources(), R.drawable.__res_0x7f081878);
    }

    public static final void run$20(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        BitmapFactory.decodeResource(((Context) aRunnableS351S0100000_15.l0).getResources(), R.drawable.__res_0x7f087455);
    }

    public static final void run$4(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        C672780QKj c672780QKj = (C672780QKj) aRunnableS351S0100000_15.l0;
        TimonTransmit.android_view_View_post(c672780QKj.c, new ARunnableS351S0100000_15(c672780QKj, 5));
    }

    public static final void run$9(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        ((IRTCEngineEventHandler) aRunnableS351S0100000_15.l0).onError(8303);
    }

    public static final void run$10(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL;
        C643350P5e c643350P5e = ((C0P0B) aRunnableS351S0100000_15.l0).LJIIIIZZ;
        if (c643350P5e != null && (iRTCEngineEventHandlerLJIILL = c643350P5e.LJIILL()) != null) {
            iRTCEngineEventHandlerLJIILL.onError(1217);
        }
    }

    public static final void run$12(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        C1G0W c1g0w = (C1G0W) aRunnableS351S0100000_15.l0;
        c1g0w.LJJIII = false;
        if (c1g0w.LJII) {
            c1g0w.LJIIIIZZ.SAMICoreDestroyHandle();
        }
        c1g0w.LJJIIJ.quit();
        c1g0w.LJJIIJZLJL = null;
    }

    public static final void run$13(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        EGLContext[] eGLContextArr = (EGLContext[]) aRunnableS351S0100000_15.l0;
        EGL egl = EGLContext.getEGL();
        if (egl instanceof EGL10) {
            eGLContextArr[0] = ((EGL10) egl).eglGetCurrentContext();
        }
    }

    public static final void run$18(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        C627050Obs c627050Obs = (C627050Obs) aRunnableS351S0100000_15.l0;
        c627050Obs.a.removeAudioSink(4, c627050Obs.b);
        c627050Obs.a.stopRecording();
        c627050Obs.a.stopPlayer();
        c627050Obs.setStatus(VeLivePipeNode.VeLiveStatusNull);
    }

    public static final void run$6(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        C672780QKj c672780QKj = (C672780QKj) aRunnableS351S0100000_15.l0;
        c672780QKj.c.setVisibility(0);
        synchronized (c672780QKj.w) {
            c672780QKj.v = true;
            c672780QKj.vV();
        }
    }

    public static final void run$7(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        C0QJY c0qjy = (C0QJY) aRunnableS351S0100000_15.l0;
        C0QK2 c0qk2 = c0qjy.LIZ.N;
        if (c0qk2 != null && c0qk2.Vt() && c0qjy.LIZ.N.LLJILLL()) {
            c0qjy.LIZ.N.LLJJIJI();
        }
    }

    public static final void run$8(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        LiveThemeController liveThemeController;
        C0Q7A c0q7a = (C0Q7A) aRunnableS351S0100000_15.l0;
        C0Q71 c0q71 = c0q7a.A;
        if (c0q71 != null) {
            c0q71.LJIJ = true;
        }
        C0Q7G c0q7g = c0q7a.y;
        if (c0q7g != null) {
            IVoiceLiveTheme iVoiceLiveThemeLJI = c0q7a.y.LJI(c0q7g.LJ());
            if (iVoiceLiveThemeLJI != null && (liveThemeController = c0q7a.E) != null) {
                liveThemeController.changeTheme(iVoiceLiveThemeLJI);
            }
        }
    }

    public static final void run$16(ARunnableS351S0100000_15 aRunnableS351S0100000_15) throws JSONException {
        boolean z;
        LiveStreamLogService liveStreamLogService = (LiveStreamLogService) aRunnableS351S0100000_15.l0;
        liveStreamLogService.getClass();
        long jNanoTime = TimeUtils.nanoTime() / 1000000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = liveStreamLogService.G;
        if (i != 200) {
            z = false;
        } else {
            z = true;
        }
        JSONObject jSONObjectLIZJ = liveStreamLogService.LIZJ(jCurrentTimeMillis);
        if (jSONObjectLIZJ != null) {
            try {
                new JSONObject().put("clockMs", jNanoTime);
                jSONObjectLIZJ.put("event_key", "push_stream_result").put("success", z).put("error_code", i).put("is_cancelled_manually", 0).put("is_server_mix_started", false).put("upload_interval_mill_second", jCurrentTimeMillis - liveStreamLogService.H).put("report_time_mill_second", liveStreamLogService.E * 1000);
                ILogUploader iLogUploader = liveStreamLogService.h;
                if (iLogUploader != null) {
                    iLogUploader.uploadLog(jSONObjectLIZJ);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.log.liv17", "rpusstr1res", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        liveStreamLogService.G = -1;
    }

    public static final void run$2(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        C672780QKj c672780QKj = (C672780QKj) aRunnableS351S0100000_15.l0;
        c672780QKj.d.setImageAlpha(0);
        UIUtils.setViewVisibility(c672780QKj.d, 4);
        UIUtils.setViewVisibility(c672780QKj.e, 8);
        c672780QKj.wV();
        InterfaceC639450Ovs interfaceC639450Ovs = c672780QKj.g;
        if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                extraInfo.setHashTokenValue(822682757);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200009, "com/bytedance/android/live/pushstream/ILiveStream", "startVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.startVideoCapture();
    }

    public static final void run$3(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        C672780QKj c672780QKj = (C672780QKj) aRunnableS351S0100000_15.l0;
        InterfaceC2399651Iq0 interfaceC2399651Iq0 = (InterfaceC2399651Iq0) c672780QKj.q.createStartLiveFragment().getFragment();
        c672780QKj.k = interfaceC2399651Iq0;
        if (interfaceC2399651Iq0 != null) {
            interfaceC2399651Iq0.X8(c672780QKj);
            c672780QKj.k.U1(c672780QKj);
            c672780QKj.k.setBundle(c672780QKj.getArguments());
            c672780QKj.k.mp();
            ((C639520Ovz) ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).startLiveManager()).LIZLLL(c672780QKj);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = c672780QKj.getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.e30, c672780QKj.k.getFragment());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public static final void run$15(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        LiveStream liveStream;
        C0OZK c0ozk = (C0OZK) aRunnableS351S0100000_15.l0;
        WeakReference<LiveStream> weakReference = c0ozk.LIZ;
        if (weakReference != null && weakReference.get() != null) {
            if (c0ozk.LJ.size() > 0) {
                int i = c0ozk.LJI.fps;
                if (i != c0ozk.LJII) {
                    c0ozk.LIZJ.clear();
                    c0ozk.LIZLLL.clear();
                    c0ozk.LJII = i;
                }
                WeakReference<LiveStream> weakReference2 = c0ozk.LIZ;
                if (weakReference2 != null && (liveStream = weakReference2.get()) != null) {
                    c0ozk.LIZJ.add(Double.valueOf(liveStream.getStaticsInfoWithKey("vsourc_deliver_fps")));
                    WeakReference<LiveStream> weakReference3 = c0ozk.LIZ;
                    if (weakReference3 != null && weakReference3.get() != null && c0ozk.LIZJ.size() >= 20) {
                        C0OZN c0ozn = new C0OZN();
                        c0ozn.LIZLLL = c0ozk.LIZJ.size();
                        c0ozk.LJIIIIZZ.setLength(0);
                        c0ozk.LJIIIIZZ.append("fps of last 1 minute: ");
                        Iterator<Double> it = c0ozk.LIZJ.iterator();
                        double dDoubleValue = 0.0d;
                        while (it.hasNext()) {
                            Double next = it.next();
                            StringBuilder sb = c0ozk.LJIIIIZZ;
                            sb.append(Math.round(next.doubleValue()));
                            sb.append(' ');
                            dDoubleValue += next.doubleValue();
                            int i2 = c0ozk.LJI.fps;
                            if (next.doubleValue() < i2 - 1) {
                                c0ozn.LIZIZ++;
                            }
                            if (next.doubleValue() < i2 - 3) {
                                c0ozn.LIZJ++;
                            }
                        }
                        c0ozn.LIZ = dDoubleValue / c0ozk.LIZJ.size();
                        StringBuilder sb2 = c0ozk.LJIIIIZZ;
                        sb2.append(". Summary: average ");
                        sb2.append(String.format(Locale.getDefault(), "%.2f", Double.valueOf(c0ozn.LIZ)));
                        sb2.append(", minus_1_count/total ");
                        sb2.append(c0ozn.LIZIZ);
                        sb2.append('/');
                        sb2.append(c0ozn.LIZLLL);
                        sb2.append(", minus_3_count/total ");
                        sb2.append(c0ozn.LIZJ);
                        sb2.append('/');
                        sb2.append(c0ozn.LIZLLL);
                        AVLog.iod(C0OZK.LJIIIZ, c0ozk.LJIIIIZZ.toString());
                        c0ozk.LIZJ.clear();
                        c0ozk.LIZLLL.add(c0ozn);
                        while (c0ozk.LIZLLL.size() > 10) {
                            c0ozk.LIZLLL.remove(0);
                        }
                        synchronized (c0ozk.LJ) {
                            Iterator<C0OZO> it2 = c0ozk.LJ.iterator();
                            while (it2.hasNext()) {
                                it2.next().LIZ(c0ozk.LIZLLL);
                            }
                        }
                    }
                }
            } else {
                c0ozk.LIZJ.clear();
                c0ozk.LIZLLL.clear();
            }
            c0ozk.LIZIZ.postDelayed(c0ozk.LJFF, PageSessionHandleDelay.DEFAULT);
        }
    }

    public static final void run$5(ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        int i;
        C1449060nhd c1449060nhdLJIIIIZZ;
        C657550Pjy c657550PjyLJIIJ;
        IHostApp iHostApp;
        C672780QKj c672780QKj = (C672780QKj) aRunnableS351S0100000_15.l0;
        c672780QKj.getClass();
        ARunnableS351S0100000_15 aRunnableS351S0100000_152 = new ARunnableS351S0100000_15(c672780QKj, 6);
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        if (((Integer) C289870BHq.LIZIZ(pluginProperty)).intValue() == 0) {
            i = 2;
        } else {
            i = 1;
        }
        c672780QKj.l = i;
        FragmentActivity activity = c672780QKj.getActivity();
        if (activity != null) {
            Intent intent = activity.getIntent();
            if (intent != null && StringUtils.equal(intent.getStringExtra("orientation"), "landscape")) {
                C672780QKj.x = OpenOptimizeTakePhotoMaxH.OPTION_H;
                C672780QKj.y = OpenOptimizeTakePhotoMaxW.OPTION_W;
            } else {
                C672780QKj.x = OpenOptimizeTakePhotoMaxW.OPTION_W;
                C672780QKj.y = OpenOptimizeTakePhotoMaxH.OPTION_H;
            }
        }
        C1479980oVV.LIZJ().LIZIZ();
        if (c672780QKj.getContext() == null && ((iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class)) == null || iHostApp.getTopActivity() == null)) {
            C442650HHg.LIZ();
        }
        C630620Ohd c630620Ohd = new C630620Ohd(c672780QKj.getContext());
        c630620Ohd.LJIIIZ = C672780QKj.y;
        c630620Ohd.LJIIIIZZ = C672780QKj.x;
        c630620Ohd.LJI = 30;
        c630620Ohd.LJIL = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
        InterfaceC1447900nfl interfaceC1447900nfl = c672780QKj.p;
        C657570Pk0 c657570Pk0LIZ = null;
        if (interfaceC1447900nfl != null) {
            c1449060nhdLJIIIIZZ = interfaceC1447900nfl.LJIIIIZZ();
        } else {
            c1449060nhdLJIIIIZZ = null;
        }
        c630620Ohd.LJJIIZ = c1449060nhdLJIIIIZZ;
        InterfaceC1447900nfl interfaceC1447900nfl2 = c672780QKj.p;
        if (interfaceC1447900nfl2 != null) {
            c657550PjyLJIIJ = interfaceC1447900nfl2.LJIIJ();
        } else {
            c657550PjyLJIIJ = null;
        }
        c630620Ohd.LJIJJ = c657550PjyLJIIJ;
        InterfaceC1447900nfl interfaceC1447900nfl3 = c672780QKj.p;
        if (interfaceC1447900nfl3 != null) {
            c657570Pk0LIZ = interfaceC1447900nfl3.LIZ();
        }
        c630620Ohd.LJJIIZI = c657570Pk0LIZ;
        c630620Ohd.LJIJ = i;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list = LiveEffectContext.LJII;
        c630620Ohd.LJJIJIIJI = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJFF();
        c630620Ohd.LJJIJIIJIL = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJI(c672780QKj.getContext());
        int i2 = C672780QKj.x;
        int i3 = C672780QKj.y;
        c630620Ohd.LJJIJL = i2;
        c630620Ohd.LJJIJLIJ = i3;
        c630620Ohd.LJIJI = 5;
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_DEGRADE_CAPTURE_FRAME;
        if (settingKey.getValue().intValue() > 0) {
            c630620Ohd.LJII = settingKey.getValue().intValue();
        }
        try {
            InterfaceC639450Ovs interfaceC639450OvsCreateLiveStreamWithConfig = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).createLiveStreamWithConfig(c630620Ohd.LIZ());
            c672780QKj.g = interfaceC639450OvsCreateLiveStreamWithConfig;
            interfaceC639450OvsCreateLiveStreamWithConfig.getLiveCore().startAudioPlayer();
            AbstractC659440Pn1 cameraCaptureInst = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getCameraCaptureInst(c672780QKj.c, c672780QKj.g);
            c672780QKj.f = cameraCaptureInst;
            if (cameraCaptureInst != null) {
                cameraCaptureInst.LJIIIIZZ(new C672790QKk(c672780QKj, aRunnableS351S0100000_152));
            }
            InterfaceC672850QKq interfaceC672850QKq = c672780QKj.r;
            if (interfaceC672850QKq != null) {
                interfaceC672850QKq.LJFF(c672780QKj);
            }
        } catch (NoClassDefFoundError | UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.StartLivePreviewFragmentForSaaS", "incamcap", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            ALogger.e("StartLivePreviewFragment", "createLiveStreamWithConfig :", e);
            c672780QKj.p.LJIIJJI(c672780QKj.getContext(), "StartLivePreviewFragment", e);
        }
    }

    public ARunnableS351S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
