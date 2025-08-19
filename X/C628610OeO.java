package X;

import O.O;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.videocapture.control.VideoCaptureType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OeO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628610OeO implements InterfaceC629280OfT, InterfaceC628910Oes {
    public final InterfaceC628910Oes LIZ;
    public final C628630OeQ LIZIZ;
    public final InterfaceC628800Oeh LIZJ;
    public final Handler LIZLLL;
    public volatile C628520OeF LJ;
    public final AtomicInteger LJFF;
    public final Handler LJI;
    public boolean LJII;
    public final AtomicBoolean LJIIIIZZ;

    @Override // X.InterfaceC629280OfT
    public final C628520OeF LIZ() {
        return this.LJ;
    }

    public final void LJIIIIZZ() {
        ALogger.d("LiveVideoHandlerImp", "pause");
        if (this.LJFF.get() != 7) {
            this.LJI.post(new Runnable() { // from class: X.0OeV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    C628520OeF c628520OeF;
                    C628610OeO c628610OeO = this.a;
                    c628610OeO.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doBackgroundPause Switch to frontground: VideoCaptureDevice ");
                    C628520OeF c628520OeF2 = c628610OeO.LJ;
                    if (c628520OeF2 != null) {
                        numValueOf = Integer.valueOf(c628520OeF2.LJIILJJIL());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
                    c628610OeO.LJII = true;
                    if (c628610OeO.LJFF.get() != 7 && (c628520OeF = c628610OeO.LJ) != null) {
                        c628520OeF.LJIJI();
                    }
                }
            });
        }
    }

    public final void LJIIL() {
        ALogger.d("LiveVideoHandlerImp", "resume");
        if (this.LJFF.get() != 7) {
            this.LJI.post(new Runnable() { // from class: X.0OeX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    C628520OeF c628520OeF;
                    C628610OeO c628610OeO = this.a;
                    c628610OeO.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doBackgroundResume Switch to frontground: VideoCaptureDevice ");
                    C628520OeF c628520OeF2 = c628610OeO.LJ;
                    if (c628520OeF2 != null) {
                        numValueOf = Integer.valueOf(c628520OeF2.LJIILJJIL());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
                    c628610OeO.LJII = false;
                    if (c628610OeO.LJFF.get() != 7 && (c628520OeF = c628610OeO.LJ) != null) {
                        c628520OeF.LJJI();
                    }
                }
            });
        }
    }

    public final void LJIILJJIL() {
        ALogger.d("LiveVideoHandlerImp", "stopVideoCapture");
        if (this.LJFF.get() != 7) {
            this.LJI.post(new Runnable() { // from class: X.0Oej
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.LJFF.get() != 7) {
                        this.a.LJFF.set(4);
                        C628610OeO c628610OeO = this.a;
                        C628520OeF c628520OeF = c628610OeO.LJ;
                        if (c628520OeF != null) {
                            c628520OeF.LJJIIJZLJL();
                        }
                        C628520OeF c628520OeF2 = c628610OeO.LJ;
                        if (c628520OeF2 != null) {
                            c628520OeF2.LJIJJLI();
                        }
                        c628610OeO.LJ = null;
                    }
                }
            });
        }
    }

    public final void LJIILIIL() {
        ALogger.d("LiveVideoHandlerImp", "startVideoCapture");
        if (this.LJFF.get() != 7) {
            this.LJI.post(new Runnable() { // from class: X.0OeM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C628520OeF c628520OeF;
                    if (this.a.LJFF.get() != 7) {
                        C628610OeO c628610OeO = this.a;
                        c628610OeO.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("doStartVideoCaptureusingByteCastSink:");
                        sb.append(c628610OeO.LJIIIIZZ.get());
                        ALogger.d("LiveVideoHandlerImp", StringBuilderCache.release(sb));
                        if (c628610OeO.LJFF.get() == 8) {
                            ALogger.i("LiveVideoHandlerImp", "Try to start video capture while mStatus is STATUS_ERROR");
                            return;
                        }
                        C628520OeF c628520OeF2 = c628610OeO.LJ;
                        if (c628520OeF2 != null && c628520OeF2.LJJIIJ() == 1) {
                            ALogger.i("LiveVideoHandlerImp", "Already start video capture");
                            return;
                        }
                        c628610OeO.LJFF.set(2);
                        if (c628610OeO.LJIIIIZZ.get()) {
                            c628520OeF = new C628600OeN(c628610OeO.LIZIZ.LIZJ(), c628610OeO.LIZLLL, c628610OeO, c628610OeO.LIZIZ, c628610OeO.LIZJ);
                        } else {
                            c628520OeF = new C628520OeF(c628610OeO.LIZIZ.LIZJ(), c628610OeO.LIZLLL, c628610OeO, c628610OeO.LIZIZ, c628610OeO.LIZJ);
                        }
                        c628610OeO.LJ = c628520OeF;
                        C628630OeQ c628630OeQ = c628610OeO.LIZIZ;
                        C628620OeP c628620OeP = c628630OeQ.LIZ.LIZIZ;
                        c628610OeO.LJ(c628620OeP.LJIIJ, c628620OeP.LJIIJJI, c628630OeQ.LJFF());
                        ALogger.d("LiveVideoHandlerImp", "startVideoSourceOnBackground");
                        if (c628610OeO.LJII) {
                            ALogger.i("LiveVideoHandlerImp", "startVideoSourceOnBackground");
                            C628520OeF c628520OeF3 = c628610OeO.LJ;
                            if (c628520OeF3 == null) {
                                return;
                            }
                            c628520OeF3.LJJIII(c628610OeO.LIZIZ.LJ(), c628610OeO.LIZIZ.LIZLLL().LIZJ, c628610OeO.LIZIZ.LIZLLL().LIZLLL);
                            return;
                        }
                        C628520OeF c628520OeF4 = c628610OeO.LJ;
                        if (c628520OeF4 == null) {
                            return;
                        }
                        c628520OeF4.LJJII(c628610OeO.LIZIZ.LJ(), c628610OeO.LIZIZ.LIZLLL().LIZJ, c628610OeO.LIZIZ.LIZLLL().LIZLLL);
                    }
                }
            });
        } else {
            ALogger.i("LiveVideoHandlerImp", "Try to start video capture while mStatus is STATUS_END");
        }
    }

    public final void LJIIJJI() throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject = this.LIZIZ.LIZJ;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
        }
        Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        ALogger.i("LiveVideoHandlerImp", O.C("resetSdkParams:", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        try {
            JSONObject jSONObject2 = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "PushBase");
            jSONObject3.put("width", this.LIZIZ.LIZLLL);
            jSONObject3.put("height", this.LIZIZ.LJ);
            jSONObject3.put("cap_adapted_width", this.LIZIZ.LIZLLL);
            jSONObject3.put("cap_adapted_height", this.LIZIZ.LJ);
            jSONObject2.put("PushBase", jSONObject3);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.vid.liv181", "res6sdp", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIIZILJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    @Override // X.InterfaceC628910Oes
    public final void LIZIZ(final Map<String, String> map) {
        this.LJI.post(new Runnable() { // from class: X.0Oea
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iLIZJ;
                this.a.LIZ.LIZIZ(map);
                C628610OeO c628610OeO = this.a;
                InterfaceC628910Oes interfaceC628910Oes = c628610OeO.LIZ;
                C628520OeF c628520OeF = c628610OeO.LJ;
                if (c628520OeF != null) {
                    iLIZJ = c628520OeF.LJIILL();
                } else {
                    iLIZJ = this.a.LIZIZ.LIZJ();
                }
                interfaceC628910Oes.onVideoCaptureInfo(6, iLIZJ, 0, "onVideoCaptureStopped");
            }
        });
    }

    @Override // X.InterfaceC628910Oes
    public final void LIZLLL(final Map<String, String> map) {
        this.LJI.post(new Runnable() { // from class: X.0OeZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iLJIILLIIL;
                int iLIZJ;
                C628520OeF c628520OeF = this.a.LJ;
                if (c628520OeF != null) {
                    iLJIILLIIL = c628520OeF.LJIILLIIL();
                } else {
                    iLJIILLIIL = 0;
                }
                this.a.LIZ.LIZLLL(map);
                C628610OeO c628610OeO = this.a;
                InterfaceC628910Oes interfaceC628910Oes = c628610OeO.LIZ;
                C628520OeF c628520OeF2 = c628610OeO.LJ;
                if (c628520OeF2 != null) {
                    iLIZJ = c628520OeF2.LJIILJJIL();
                } else {
                    iLIZJ = this.a.LIZIZ.LIZJ();
                }
                interfaceC628910Oes.onVideoCaptureInfo(5, iLIZJ, iLJIILLIIL, "onVideoCaptureStarted");
            }
        });
    }

    public final void LJI(final boolean z) {
        this.LJI.post(new Runnable() { // from class: X.0Oew
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C628520OeF c628520OeF = this.a.LJ;
                if (c628520OeF != null) {
                    c628520OeF.LJIIJJI(z);
                }
            }
        });
    }

    public final void LJII(final boolean z) {
        this.LJI.post(new Runnable() { // from class: X.0OeY
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b = true;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Call enableMirror(");
                sb.append(z);
                sb.append(", ");
                sb.append(this.b);
                sb.append("), last mirror status: ");
                C628520OeF c628520OeF = this.LJ;
                if (c628520OeF != null) {
                    boolValueOf = Boolean.valueOf(c628520OeF.LJIIZILJ(this.b));
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
                C628520OeF c628520OeF2 = this.LJ;
                if (c628520OeF2 != null) {
                    c628520OeF2.LJIIL(z, this.b);
                }
            }
        });
    }

    public final void LJIIJ(C628670OeU cameraResolutionListener) {
        Intrinsics.checkNotNullParameter(cameraResolutionListener, "cameraResolutionListener");
        C628520OeF c628520OeF = this.LJ;
        if (c628520OeF != null) {
            c628520OeF.LJIJJ(cameraResolutionListener);
        }
    }

    public final void LJIILL(final VideoCaptureType videoCaptureType) {
        Intrinsics.checkNotNullParameter(videoCaptureType, "videoCaptureType");
        this.LJI.post(new Runnable() { // from class: X.0Oeu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoCaptureType videoCaptureType2 = videoCaptureType;
                if (videoCaptureType2 == VideoCaptureType.LIVE_VIDEO_CAPTURE) {
                    this.LJIIIIZZ.set(false);
                } else {
                    if (videoCaptureType2 != VideoCaptureType.BYTE_CAST_SINK_CAPTURE) {
                        return;
                    }
                    this.LJIIIIZZ.set(true);
                }
            }
        });
    }

    public final void LJIILLIIL(final int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Call switchVideoCapture.from");
        sb.append(this.LIZIZ.LIZJ());
        sb.append(" ,to ");
        sb.append(i);
        ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
        if (this.LJFF.get() != 7) {
            this.LJI.post(new Runnable() { // from class: X.0OeL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (this.a.LJFF.get() == 7) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Call switchVideoCapture. from ");
                    sb2.append(this.a.LIZIZ.LIZJ());
                    sb2.append(", to ");
                    sb2.append(i);
                    ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb2));
                    this.a.LIZIZ.LIZLLL().LIZ = i;
                    C628520OeF c628520OeF = this.a.LJ;
                    if (c628520OeF != null && c628520OeF.LJJIIJ() == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Switch video capture to ");
                        sb3.append(i);
                        ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb3));
                        C628520OeF c628520OeF2 = this.a.LJ;
                        if (c628520OeF2 != null) {
                            c628520OeF2.LJJIIZ(i, null);
                            return;
                        }
                        return;
                    }
                    ALogger.e("LiveVideoHandlerImp", "mVideoCapturer status error.", null);
                }
            });
        }
    }

    public final void LJIIZILJ(String str) {
        if (str != null && str.length() != 0) {
            try {
                LJIJ(new JSONObject(str));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.vid.liv181", "usdp", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJIJ(JSONObject jSONObject) {
        boolean z;
        try {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "PushBase");
            Bundle bundle = new Bundle();
            if (!jSONObject2.isNull("width") && !jSONObject2.isNull("height")) {
                bundle.putInt("width", JSONObjectProtectorUtils.getInt(jSONObject2, "width"));
                bundle.putInt("height", JSONObjectProtectorUtils.getInt(jSONObject2, "height"));
                bundle.putInt("cap_adapted_width", JSONObjectProtectorUtils.getInt(jSONObject2, "width"));
                bundle.putInt("cap_adapted_height", JSONObjectProtectorUtils.getInt(jSONObject2, "height"));
                z = true;
            } else {
                z = false;
            }
            if (!jSONObject2.isNull("cap_adapted_width") && !jSONObject2.isNull("cap_adapted_height")) {
                bundle.putInt("cap_adapted_width", JSONObjectProtectorUtils.getInt(jSONObject2, "cap_adapted_width"));
                bundle.putInt("cap_adapted_height", JSONObjectProtectorUtils.getInt(jSONObject2, "cap_adapted_height"));
                z = true;
            }
            if (!jSONObject2.isNull("fps")) {
                bundle.putInt("fps", JSONObjectProtectorUtils.getInt(jSONObject2, "fps"));
                z = true;
            }
            if (!jSONObject2.isNull("cap_adapted_quirks")) {
                bundle.putInt("cap_adapted_quirks", JSONObjectProtectorUtils.getInt(jSONObject2, "cap_adapted_quirks") & 1);
                z = true;
            }
            if (jSONObject2.isNull("videoCaptureWidth") && jSONObject2.isNull("videoCaptureHeight")) {
                if (!z) {
                    return;
                }
            } else {
                bundle.putInt("videoCaptureWidth", JSONObjectProtectorUtils.getInt(jSONObject2, "videoCaptureWidth"));
                bundle.putInt("videoCaptureHeight", JSONObjectProtectorUtils.getInt(jSONObject2, "videoCaptureHeight"));
            }
            LJIJI(bundle);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.vid.liv181", "usdp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJIJI(Bundle bundle) {
        if (!bundle.containsKey("from")) {
            bundle.putString("from", "user");
        }
        int iLJFF = this.LIZIZ.LJFF();
        C628630OeQ c628630OeQ = this.LIZIZ;
        C628620OeP c628620OeP = c628630OeQ.LIZ.LIZIZ;
        Boolean bool = Boolean.FALSE;
        Boolean[] boolArr = {bool};
        Boolean[] boolArr2 = {bool};
        c628630OeQ.LIZLLL = C628630OeQ.LIZ(bundle, "width", c628630OeQ.LIZLLL, boolArr);
        c628630OeQ.LJ = C628630OeQ.LIZ(bundle, "height", c628630OeQ.LJ, boolArr);
        if (c628620OeP.LJIILIIL != 1) {
            c628630OeQ.LIZLLL().LIZIZ = C628630OeQ.LIZ(bundle, "videoCaptureWidth", c628630OeQ.LIZLLL().LIZIZ, boolArr);
            c628630OeQ.LIZLLL().LIZJ = C628630OeQ.LIZ(bundle, "videoCaptureHeight", c628630OeQ.LIZLLL().LIZJ, boolArr);
        }
        if (bundle.containsKey("capWidthRate") && bundle.containsKey("capHeightRate")) {
            int i = (int) (bundle.getDouble("capWidthRate") * c628630OeQ.LIZLLL);
            int i2 = (int) (bundle.getDouble("capHeightRate") * c628630OeQ.LJ);
            if (i > 0 && i2 > 0) {
                c628620OeP.LJIIJ = (((i + 2) - 1) / 2) * 2;
                c628620OeP.LJIIJJI = (((i2 + 2) - 1) / 2) * 2;
            }
        } else {
            c628620OeP.LJIIJ = C628630OeQ.LIZ(bundle, "cap_adapted_width", c628620OeP.LJIIJ, boolArr2);
            c628620OeP.LJIIJJI = C628630OeQ.LIZ(bundle, "cap_adapted_height", c628620OeP.LJIIJJI, boolArr2);
        }
        c628620OeP.LJIILJJIL = C628630OeQ.LIZ(bundle, "cap_adapted_quirks", c628620OeP.LJIILJJIL, boolArr2);
        c628620OeP.LJIIIZ = C628630OeQ.LIZ(bundle, "fps", c628620OeP.LJIIIZ, boolArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("capAdaptedWidth:");
        sb.append(c628620OeP.LJIIJ);
        sb.append("capAdaptedHeight:");
        sb.append(c628620OeP.LJIIJJI);
        sb.append("videoAdapterCropMode:");
        sb.append(c628620OeP.LJIILIIL);
        ALogger.d("LiveStreamBuilder", StringBuilderCache.release(sb));
        boolArr[0].booleanValue();
        if (iLJFF != this.LIZIZ.LJFF()) {
            ALogger.i("LiveVideoHandlerImp", "updateSdkParams update fps");
        }
        C628630OeQ c628630OeQ2 = this.LIZIZ;
        C628620OeP c628620OeP2 = c628630OeQ2.LIZ.LIZIZ;
        LJ(c628620OeP2.LJIIJ, c628620OeP2.LJIIJJI, c628630OeQ2.LJFF());
        int iLJ = this.LIZIZ.LJ();
        int i3 = this.LIZIZ.LIZLLL().LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Encode Params changed(updateCaptureVideoResolution): Change to:(");
        sb2.append(iLJ);
        sb2.append(',');
        sb2.append(i3);
        sb2.append(')');
        ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb2));
        C628520OeF c628520OeF = this.LJ;
        if (c628520OeF != null) {
            c628520OeF.LJJIIZI(iLJ, i3);
        }
    }

    public final void LJFF(C630900Oi5 liveCameraAlgCallBack, String modelPath) {
        Intrinsics.checkNotNullParameter(liveCameraAlgCallBack, "liveCameraAlgCallBack");
        Intrinsics.checkNotNullParameter(modelPath, "modelPath");
        C628520OeF c628520OeF = this.LJ;
        if (c628520OeF != null) {
            c628520OeF.LJIIIZ(liveCameraAlgCallBack, modelPath);
        }
    }

    @Override // X.InterfaceC628910Oes
    public final void LIZJ(final int i, final int i2, final Exception exc) {
        this.LJI.post(new Runnable() { // from class: X.0Oef
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF.set(8);
                this.a.LIZ.LIZJ(i, i2, exc);
                C628520OeF c628520OeF = this.a.LJ;
                if (c628520OeF != null) {
                    c628520OeF.LJJIIJZLJL();
                }
            }
        });
    }

    public final void LJ(final int i, final int i2, final int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Encode Params changed(changeAdaptedResolution): Change to:(");
        sb.append(i);
        sb.append(',');
        sb.append(i2);
        sb.append(',');
        sb.append(i3);
        sb.append(')');
        ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
        Handler handler = this.LJI;
        Runnable runnable = new Runnable() { // from class: X.0OeH
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:30:0x012b  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 520
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC628540OeH.run():void");
            }
        };
        if (ThreadMethodProxy.getLooperThread(handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    @Override // X.InterfaceC628910Oes
    public final void onVideoCaptureInfo(final int i, final int i2, final int i3, final String str) {
        this.LJI.post(new Runnable() { // from class: X.0OeS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i;
                if (i4 != 2) {
                    if (i4 == 3) {
                        this.LIZ.onVideoCaptureInfo(38, i2, i3, str);
                        return;
                    }
                    return;
                }
                this.LIZIZ.LIZLLL().LIZIZ = i2;
                this.LIZIZ.LIZLLL().LIZJ = i3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fallback using capture resolution:");
                sb.append(i2);
                sb.append(',');
                sb.append(i3);
                ALogger.w("LiveVideoHandlerImp", StringBuilderCache.release(sb), null);
                this.LIZ.onVideoCaptureInfo(37, i2, i3, str);
            }
        });
    }

    public C628610OeO(C630670Ohi observer, C628630OeQ cameraBuilder, C629410Ofg iLiveVideoFrameCallBack, Handler handler) {
        int i;
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(cameraBuilder, "cameraBuilder");
        Intrinsics.checkNotNullParameter(iLiveVideoFrameCallBack, "iLiveVideoFrameCallBack");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = observer;
        this.LIZIZ = cameraBuilder;
        this.LIZJ = iLiveVideoFrameCallBack;
        this.LIZLLL = handler;
        this.LJFF = new AtomicInteger(1);
        this.LJI = handler;
        this.LJIIIIZZ = new AtomicBoolean(false);
        int i2 = cameraBuilder.LIZLLL;
        int i3 = cameraBuilder.LJ;
        C628620OeP c628620OeP = cameraBuilder.LIZ.LIZIZ;
        boolean z = c628620OeP.LJIIL;
        if (z) {
            i = 16;
        } else {
            i = 2;
        }
        int i4 = (((i2 + i) - 1) / i) * i;
        int i5 = z ? 16 : 2;
        int i6 = (((i3 + i5) - 1) / i5) * i5;
        cameraBuilder.LIZLLL = i4;
        cameraBuilder.LJ = i6;
        int i7 = c628620OeP.LJIIJ;
        if (c628620OeP.LJIIJJI < 1 || i7 < 1) {
            c628620OeP.LJIIJ = i4;
            c628620OeP.LJIIJJI = i6;
        }
    }

    public final void LJIIIZ(int i, int i2, int i3, float[] var6, long j, Bundle var9) {
        C628520OeF c628520OeF = this.LJ;
        if (c628520OeF instanceof C628600OeN) {
            C628600OeN c628600OeN = (C628600OeN) c628520OeF;
            c628600OeN.getClass();
            Intrinsics.checkNotNullParameter(var6, "var6");
            Intrinsics.checkNotNullParameter(var9, "var9");
            if (!c628600OeN.L) {
                c628600OeN.K.pushVideoFrame(i, true, i2, i3, 0, var6, j, var9);
            }
        }
    }
}
