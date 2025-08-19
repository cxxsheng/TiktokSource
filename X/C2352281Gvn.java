package X;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.port.in.live.LiveCoreRenderListener;
import com.ss.android.ugc.aweme.port.in.live.SurfaceInfo;
import com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1Gvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2352281Gvn extends AbstractC2270291Dmq implements ByteXGenericLifecycleObserver {
    public final Context a;
    public final IRecordingOperationPanel b;
    public FrameLayout c;
    public ILivePreviewContainer d;
    public ILivePreviewContainer e;
    public InterfaceC1453760npD f;
    public C2352371Gvw g;
    public final boolean h;
    public InterfaceC2352261Gvl i;
    public final View j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public ILiveCoreExtraCameraListener.ExtraCameraListener f4935m;
    public LiveCoreRenderListener n;
    public InterfaceC2352431Gw2 o;
    public final C2352411Gw0 p = new InterfaceC639670OwE() { // from class: X.1Gw0
        @Override // X.InterfaceC639670OwE
        public final View G() {
            ILiveCoreExtraCameraListener.ExtraCameraListener extraCameraListener = this.a.f4935m;
            if (extraCameraListener == null) {
                return null;
            }
            return extraCameraListener.getSurfaceView();
        }

        @Override // X.InterfaceC639670OwE
        public final Point LJIILJJIL() {
            InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.o;
            if (interfaceC2352431Gw2 != null) {
                return interfaceC2352431Gw2.LJIILJJIL();
            }
            return null;
        }

        @Override // X.InterfaceC639670OwE
        public final boolean LJJJLL() {
            InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.o;
            if (interfaceC2352431Gw2 != null) {
                return interfaceC2352431Gw2.LJJJLL();
            }
            return true;
        }

        @Override // X.InterfaceC639670OwE
        public final List<Point> LLD() {
            return this.a.o.LLD();
        }

        @Override // X.InterfaceC639670OwE
        public final Point LLIILZL() {
            return this.a.o.LLIILZL();
        }

        @Override // X.InterfaceC639670OwE
        public final float getPreviewFps() {
            ILiveCoreExtraCameraListener.ExtraCameraListener extraCameraListener = this.a.f4935m;
            if (extraCameraListener != null) {
                return extraCameraListener.getPreviewFps();
            }
            return 0.0f;
        }

        @Override // X.InterfaceC639670OwE
        public final C637690Ot2 getCameraECInfo() {
            C695820RAz cameraECInfo;
            InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.o;
            if (interfaceC2352431Gw2 == null || (cameraECInfo = interfaceC2352431Gw2.getCameraECInfo()) == null) {
                return null;
            }
            C637690Ot2 c637690Ot2 = new C637690Ot2();
            c637690Ot2.LIZ = cameraECInfo.LIZ;
            c637690Ot2.LIZJ = cameraECInfo.LIZJ;
            c637690Ot2.LIZIZ = cameraECInfo.LIZIZ;
            return c637690Ot2;
        }

        @Override // X.InterfaceC639670OwE
        public final void openCamera() {
            C2352281Gvn c2352281Gvn = this.a;
            InterfaceC2352431Gw2 interfaceC2352431Gw2 = c2352281Gvn.o;
            if (interfaceC2352431Gw2 != null && c2352281Gvn.n != null && !interfaceC2352431Gw2.LJJJLL()) {
                this.a.n.LJIIL();
                this.a.o.LJIIL();
            }
        }

        @Override // X.InterfaceC639670OwE
        public final void closeCamera() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("closeCamera mCameraStateListener: ");
            sb.append(this.a.o);
            C1EWD.LIZJ(6, "TTLiveBroadcastViewV2", StringBuilderCache.release(sb));
            InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.o;
            if (interfaceC2352431Gw2 != null) {
                interfaceC2352431Gw2.LIZIZ();
            }
        }

        @Override // X.InterfaceC639670OwE
        public final void startZoom(float f) {
            this.a.o.startZoom(f);
        }

        @Override // X.InterfaceC639670OwE
        public final void ge(boolean z) {
            InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.o;
            if (interfaceC2352431Gw2 != null) {
                interfaceC2352431Gw2.LIZLLL(z);
            }
        }

        @Override // X.InterfaceC639670OwE
        public final void x2(int i) {
            InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.o;
            if (interfaceC2352431Gw2 != null) {
                interfaceC2352431Gw2.LIZJ(i);
            }
        }

        @Override // X.InterfaceC639670OwE
        public final void LLZILL(int i, int i2) {
            this.a.o.LLZILL(i, i2);
        }

        @Override // X.InterfaceC639670OwE
        public final void setPreviewSize(int i, int i2) {
            InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.o;
            if (interfaceC2352431Gw2 != null) {
                interfaceC2352431Gw2.setPreviewSize(i, i2);
            }
        }

        @Override // X.InterfaceC639670OwE
        public final void nI(float f, float f2, float f3, float f4) {
            InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.o;
            if (interfaceC2352431Gw2 != null) {
                interfaceC2352431Gw2.LIZ(f3, f4);
            }
        }
    };
    public final C2352291Gvo q = new C2352291Gvo(this);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    static {
        Live.getService();
    }

    @Override // X.InterfaceC2270281Dmp
    public final View getView() {
        return this.c;
    }

    @Override // X.InterfaceC2270281Dmp
    public final void LJIIIZ() {
        if (!this.k) {
            return;
        }
        this.k = false;
        ILiveCoreExtraCameraListener.ExtraCameraListener extraCameraListener = this.f4935m;
        if (extraCameraListener != null) {
            extraCameraListener.LJ();
        }
        ILivePreviewContainer iLivePreviewContainer = this.d;
        if (iLivePreviewContainer != null) {
            iLivePreviewContainer.onHideFragment();
        }
        this.c.setVisibility(8);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyRecordSurfaceReady start:");
        sb.append(false);
        sb.append(" mPreviewStrategy:");
        sb.append(this.h);
        C1EWD.LIZJ(3, "BroadcastView", StringBuilderCache.release(sb));
        if (this.f4935m != null) {
            C1EWD.LIZJ(3, "BroadcastView", "notifyRecordSurfaceReady mOnVeCaptureListener check");
            C1EWD.LIZJ(3, "BroadcastView", "notifyRecordSurfaceReady mOnLiveCoreReleaseListener check");
            if (this.n != null) {
                C1EWD.LIZJ(3, "BroadcastView", "notifyRecordSurfaceReady onPrepareReleaseLiveCore");
                this.n.LJIIIIZZ();
            }
            this.f4935m.onStop("dismissLiveLayout", false);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        FragmentTransaction fragmentTransactionBeginTransaction = this.b.fragmentManager().beginTransaction();
        ILivePreviewContainer iLivePreviewContainer = this.d;
        if (iLivePreviewContainer != null) {
            fragmentTransactionBeginTransaction.remove(iLivePreviewContainer.getFragment());
            fragmentTransactionBeginTransaction.remove(this.f.getFragment());
            if (this.g != null) {
                ((C639520Ovz) Live.getService().startLiveManager()).LJ(this.g);
            }
            this.f.U1(null);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.i = null;
        EventBusWrapper.unregister(this);
        this.o = null;
        C944780aaH.LIZIZ();
    }

    @Override // X.InterfaceC2270281Dmp
    public final void LJ(C695810RAy c695810RAy) {
        this.o = c695810RAy;
    }

    @Override // X.AbstractC2270291Dmq, X.InterfaceC2270281Dmp
    public final void LJIIIIZZ(InterfaceC1776170wDE interfaceC1776170wDE) {
        this.n = interfaceC1776170wDE;
    }

    @Override // X.AbstractC2270291Dmq, X.InterfaceC2270281Dmp
    public final SurfaceInfo getLiveCoreInputSurface(int i) {
        C1EWD.LIZJ(3, "BroadcastView", "getLiveCoreInputSurface");
        if (this.f4935m == null) {
            return null;
        }
        C1EWD.LIZJ(3, "BroadcastView", "mExtraCameraListener check");
        ILiveCoreExtraCameraListener.SurfaceInfo surfaceInfoOnCreateSurface = this.f4935m.onCreateSurface(i);
        return new SurfaceInfo(surfaceInfoOnCreateSurface.LIZ, surfaceInfoOnCreateSurface.LIZIZ, surfaceInfoOnCreateSurface.LIZJ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvnet(C1420630mxm c1420630mxm) {
        if (this.k && this.d != null) {
            HashMap<String, String> mapLIZ = LiveOuterService.LLLLLLIL().LJJJJZ().LIZ();
            if (c1420630mxm != null && c1420630mxm.LIZ == 1 && c1420630mxm.LIZIZ) {
                mapLIZ.put("live_agreement", ProfileManager.VERSION);
                mapLIZ.put("live_answer", ProfileManager.VERSION);
            }
            this.d.LJJLJ(mapLIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARN: Type inference failed for: r1v28, types: [X.1Gvq] */
    /* JADX WARN: Type inference failed for: r1v39, types: [X.1Gvw] */
    @Override // X.InterfaceC2270281Dmp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2352281Gvn.LJII(android.os.Bundle):void");
    }

    @Override // X.AbstractC2270291Dmq, X.InterfaceC2270281Dmp
    public final void sendCameraPipelineLog(String str, String str2) {
        ILiveCoreExtraCameraListener.ExtraCameraListener extraCameraListener = this.f4935m;
        if (extraCameraListener != null) {
            extraCameraListener.sendCameraPipelineLog(str, str2);
        }
    }

    @Override // X.InterfaceC2270281Dmp
    public final void LIZIZ(int i, Effect effect) {
        ILivePreviewContainer iLivePreviewContainer = this.d;
        if (iLivePreviewContainer != null) {
            iLivePreviewContainer.LLII(i, C1434670nKQ.LIZIZ(effect));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Gw0] */
    public C2352281Gvn(Context context, IRecordingOperationPanel iRecordingOperationPanel, boolean z, int[] iArr) {
        EventBusWrapper.register(this);
        this.a = context;
        this.b = iRecordingOperationPanel;
        this.h = z;
        if (iRecordingOperationPanel != null) {
            iRecordingOperationPanel.getLifecycle().addObserver(this);
        }
        this.j = null;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setVisibility(4);
        FrameLayout frameLayout2 = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout2.setId(R.id.o2m);
        SceneContextHookUtil.setViewInvokePoint(frameLayout2, "com.ss.android.ugc.aweme.live.sdk.chatroom.ui.TTLiveBroadcastViewV2.initView()");
        this.c.addView(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, new FrameLayout.LayoutParams(-1, -1));
        frameLayout3.setId(R.id.o2n);
        SceneContextHookUtil.setViewInvokePoint(frameLayout3, "com.ss.android.ugc.aweme.live.sdk.chatroom.ui.TTLiveBroadcastViewV2.initView()");
        this.c.addView(frameLayout3);
        Bundle bundle = new Bundle();
        if (z) {
            bundle.putInt("camera_type", 2);
        } else {
            bundle.putInt("camera_type", 1);
        }
        if (iArr.length >= 2) {
            bundle.putInt("camera_width", iArr[0]);
            bundle.putInt("camera_height", iArr[1]);
            bundle.putBoolean("inject_surface", false);
        }
        this.e = Live.getService().createPreviewContainerFragment(bundle);
        this.i = iRecordingOperationPanel.videoRecorder();
    }
}
