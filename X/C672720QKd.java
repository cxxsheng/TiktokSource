package X;

import Y.ATListenerS622S0100000_15;
import android.content.Intent;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import io.reactivex.disposables.Disposable;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;

/* renamed from: X.0QKd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C672720QKd extends C04YA implements InterfaceC639540Ow1 {
    public static int q = 720;
    public static int r = 1280;
    public SurfaceView c;
    public AbstractC659440Pn1 d;
    public InterfaceC639450Ovs e;
    public View f;
    public InterfaceC672830QKo g;
    public GestureDetectLayout h;
    public GestureDetector j;
    public int k = 1;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f2020m;
    public InterfaceC1447900nfl n;
    public C0QCN o;
    public final ATListenerS622S0100000_15 p;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/preview/StartLivePreviewFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StartLivePreviewFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        AbstractC659440Pn1 abstractC659440Pn1 = this.d;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LJ();
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.e;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.pause("start live preview");
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        BroadcastFullLink.INSTANCE.getCommonArgs().put("sdk_foreground", Boolean.valueOf(C280640AsV.LIZ()));
    }

    @Override // X.InterfaceC639540Ow1
    public final void LJZI() {
        AbstractC659440Pn1 abstractC659440Pn1 = this.d;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LJ();
            this.d.LIZJ();
            this.d = null;
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.e;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.pause("preview before start live");
            this.e.release();
            this.e = null;
        }
        getActivity().finish();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        AbstractC659440Pn1 abstractC659440Pn1 = this.d;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LIZJ();
            this.d = null;
        }
        Disposable disposable = this.f2020m;
        if (disposable != null && !disposable.isDisposed()) {
            this.f2020m.dispose();
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.e;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.release();
            this.e = null;
        }
        ((C639520Ovz) ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).startLiveManager()).LJ(this);
        super.onDestroy();
    }

    public C672720QKd() {
        new C638280Otz() { // from class: X.0QKf
            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final void G0(String str, boolean z) {
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final void MI(Map<String, String> map) {
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final void a8() {
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final void dt(Sticker sticker, String str) {
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final void onViewCreated() {
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final void qF(Sticker sticker, String str) {
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final int LJJJJZI() {
                InterfaceC672830QKo interfaceC672830QKo = this.a.g;
                if (interfaceC672830QKo != null) {
                    interfaceC672830QKo.LIZJ();
                    return 0;
                }
                return 0;
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final void onCloseButtonClick() {
                this.a.getActivity().finish();
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final int LJJJJLL() {
                try {
                    InterfaceC672830QKo interfaceC672830QKo = this.a.g;
                    if (interfaceC672830QKo != null) {
                        interfaceC672830QKo.show();
                        return 0;
                    }
                    return 0;
                } catch (FileNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.StartLivePreviewFragment$3", "setComposerResourcePath", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    ALogger.e("StartLivePreviewFragment", e);
                    return -1;
                }
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final int LJIIJ(String[] strArr) {
                InterfaceC672830QKo interfaceC672830QKo = this.a.g;
                if (interfaceC672830QKo != null && strArr.length != 0) {
                    interfaceC672830QKo.LJ(strArr, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
                    return 0;
                }
                return 0;
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final int LJJIJIL(String[] strArr) {
                InterfaceC672830QKo interfaceC672830QKo = this.a.g;
                if (interfaceC672830QKo != null) {
                    interfaceC672830QKo.LIZLLL(strArr);
                    return 0;
                }
                return 0;
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final void LJJLIIJ(int i) {
                C672720QKd c672720QKd = this.a;
                if (i == c672720QKd.k) {
                    return;
                }
                c672720QKd.k = i;
                AbstractC659440Pn1 abstractC659440Pn1 = c672720QKd.d;
                if (abstractC659440Pn1 != null) {
                    abstractC659440Pn1.LJIIIZ();
                }
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final int LJJIIJ(String[] strArr, String[] strArr2) {
                InterfaceC672830QKo interfaceC672830QKo = this.a.g;
                if (interfaceC672830QKo != null && strArr.length != 0) {
                    interfaceC672830QKo.LJIIIIZZ(strArr, strArr2, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
                    return 0;
                }
                return 0;
            }

            @Override // X.C638280Otz, X.InterfaceC1445130nbI
            public final int LJJLIIIJJI(String str, String str2) {
                InterfaceC672830QKo interfaceC672830QKo = this.a.g;
                if (interfaceC672830QKo != null) {
                    interfaceC672830QKo.LJII(str, str2, true);
                    return 0;
                }
                return 0;
            }
        };
        this.p = new ATListenerS622S0100000_15(this, 0);
        BroadcastService.Companion.getClass();
        C1455060nrJ c1455060nrJLIZIZ = ((C1454900nr3) BroadcastService.diComponent).LIZIZ();
        this.n = c1455060nrJLIZIZ.LIZ.LIZIZ.get();
        this.o = c1455060nrJLIZIZ.LIZ.LJIIJ.get();
        BroadcastFullLink.INSTANCE.getCommonArgs().put("sdk_foreground", Boolean.TRUE);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AbstractC659440Pn1 abstractC659440Pn1 = this.d;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LJFF();
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.e;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
                Object[] objArr = {"start live preview"};
                if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(-1131957167);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.resume("start live preview");
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        C1449060nhd c1449060nhdLJIIIIZZ;
        C657550Pjy c657550PjyLJIIJ;
        Intent intent;
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && StringUtils.equal(intent.getStringExtra("orientation"), "landscape")) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, 0);
        }
        C1621630sBy.LJJI();
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ipe);
        this.h = (GestureDetectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.s32);
        this.c = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zkf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ipf);
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        if (((Integer) C289870BHq.LIZIZ(pluginProperty)).intValue() == 0) {
            i = 2;
        } else {
            i = 1;
        }
        this.k = i;
        InterfaceC1447900nfl interfaceC1447900nfl = this.n;
        if (interfaceC1447900nfl != null) {
            interfaceC1447900nfl.init();
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJIIIIZZ(this.n.LJII());
        }
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LJFF();
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            Intent intent2 = activity2.getIntent();
            if (intent2 != null && StringUtils.equal(intent2.getStringExtra("orientation"), "landscape")) {
                q = OpenOptimizeTakePhotoMaxH.OPTION_H;
                r = OpenOptimizeTakePhotoMaxW.OPTION_W;
            } else {
                q = OpenOptimizeTakePhotoMaxW.OPTION_W;
                r = OpenOptimizeTakePhotoMaxH.OPTION_H;
            }
        }
        C630620Ohd c630620Ohd = new C630620Ohd(getContext());
        c630620Ohd.LJIIIZ = r;
        c630620Ohd.LJIIIIZZ = q;
        c630620Ohd.LJI = 30;
        c630620Ohd.LJIL = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
        InterfaceC1447900nfl interfaceC1447900nfl2 = this.n;
        C657570Pk0 c657570Pk0LIZ = null;
        if (interfaceC1447900nfl2 != null) {
            c1449060nhdLJIIIIZZ = interfaceC1447900nfl2.LJIIIIZZ();
        } else {
            c1449060nhdLJIIIIZZ = null;
        }
        c630620Ohd.LJJIIZ = c1449060nhdLJIIIIZZ;
        InterfaceC1447900nfl interfaceC1447900nfl3 = this.n;
        if (interfaceC1447900nfl3 != null) {
            c657550PjyLJIIJ = interfaceC1447900nfl3.LJIIJ();
        } else {
            c657550PjyLJIIJ = null;
        }
        c630620Ohd.LJIJJ = c657550PjyLJIIJ;
        InterfaceC1447900nfl interfaceC1447900nfl4 = this.n;
        if (interfaceC1447900nfl4 != null) {
            c657570Pk0LIZ = interfaceC1447900nfl4.LIZ();
        }
        c630620Ohd.LJJIIZI = c657570Pk0LIZ;
        c630620Ohd.LJIJ = i;
        c630620Ohd.LJJIJIIJI = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LJFF();
        c630620Ohd.LJJIJIIJIL = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LJI(getContext());
        int i2 = q;
        int i3 = r;
        c630620Ohd.LJJIJL = i2;
        c630620Ohd.LJJIJLIJ = i3;
        c630620Ohd.LJIJI = 0;
        C670580QBx c670580QBx = C670580QBx.LIZ;
        if (c670580QBx.getValue().intValue() > 0) {
            c630620Ohd.LJII = c670580QBx.getValue().intValue();
        }
        try {
            this.e = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).createLiveStreamWithConfig(c630620Ohd.LIZ());
            AbstractC659440Pn1 cameraCaptureInst = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getCameraCaptureInst(this.c, this.e);
            this.d = cameraCaptureInst;
            if (cameraCaptureInst != null) {
                cameraCaptureInst.LJIIIIZZ(new C672730QKe(this));
            }
        } catch (NoClassDefFoundError | UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.sta46", "incamcap", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            ALogger.e("StartLivePreviewFragment", "createLiveStreamWithConfig :", e);
            this.n.LJIIJJI(getContext(), "StartLivePreviewFragment", e);
        }
        this.j = new GestureDetector(getActivity(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0QKg
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }
        });
        this.h.LIZIZ(this.p);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d379c, viewGroup, false);
    }
}
