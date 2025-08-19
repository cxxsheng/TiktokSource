package X;

import Y.AContinuationS695S0100000_51;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

@Deprecated(message = "在拍摄页直播与工具线解偶AB完成后删除")
/* renamed from: X.1Gvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2352271Gvm extends AbstractC2270291Dmq implements ByteXGenericLifecycleObserver {
    public final Context a;
    public final IRecordingOperationPanel b;
    public FrameLayout c;
    public SimpleDraweeView d;
    public C2352301Gvp e;
    public InterfaceC1453760npD f;
    public InterfaceC1453760npD g;
    public C2352361Gvv h;
    public InterfaceC2352261Gvl i;
    public InterfaceC694530R6a j;
    public boolean k;
    public C1447130neW l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4933m;
    public boolean n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC2352431Gw2 f4934t;
    public InterfaceC694780R6z u;
    public JSONObject v;
    public Bundle w;
    public C2352331Gvs x;
    public final C2352251Gvk y;
    public final C2352421Gw1 z;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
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

    public final void LIZ() {
        InterfaceC1453760npD interfaceC1453760npD = this.f;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.O1();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (this.k && this.f4933m) {
            Task.delay(500L).continueWith(new AContinuationS695S0100000_51(this, 21), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // X.InterfaceC2270281Dmp
    public final void LJIIIZ() {
        if (!this.k) {
            return;
        }
        this.k = false;
        InterfaceC1453760npD interfaceC1453760npD = this.f;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.LLJI();
        }
        C2352301Gvp c2352301Gvp = this.e;
        c2352301Gvp.LIZIZ = 2;
        c2352301Gvp.LIZ();
        this.d.setVisibility(8);
        InterfaceC694530R6a interfaceC694530R6a = this.j;
        if (interfaceC694530R6a != null) {
            interfaceC694530R6a.LIZIZ();
        }
        InterfaceC2352261Gvl interfaceC2352261Gvl = this.i;
        if (interfaceC2352261Gvl != null) {
            interfaceC2352261Gvl.LJIIIZ(this.q, this.o);
            this.i.LJII(this.p);
            this.i.LJ(this.r, this.s);
            this.i.LIZJ(new ArrayList());
            this.i.f();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        FragmentTransaction fragmentTransactionBeginTransaction = this.b.fragmentManager().beginTransaction();
        InterfaceC1453760npD interfaceC1453760npD = this.f;
        if (interfaceC1453760npD != null) {
            fragmentTransactionBeginTransaction.remove(interfaceC1453760npD.getFragment());
            this.f.L2(null);
            this.f.U1(null);
            if (this.h != null && Live.getService() != null && Live.getService().startLiveManager() != null) {
                ((C639520Ovz) Live.getService().startLiveManager()).LJ(this.h);
            }
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.i = null;
        this.v = null;
        EventBusWrapper.unregister(this);
        C944780aaH.LIZIZ();
    }

    public final void LIZJ() {
        if (Live.getService() != null && Live.getService().createStartLiveFragment() != null) {
            if (this.f != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.b.fragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(this.f.getFragment());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            InterfaceC1453760npD interfaceC1453760npDCreateStartLiveFragment = Live.getService().createStartLiveFragment();
            this.g = interfaceC1453760npDCreateStartLiveFragment;
            this.f = interfaceC1453760npDCreateStartLiveFragment;
            interfaceC1453760npDCreateStartLiveFragment.L2(this.y);
            this.f.U1(this.z);
            FragmentTransaction fragmentTransactionBeginTransaction2 = this.b.fragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.o2m, this.f.getFragment());
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            this.f.M2();
            if (this.f.getFragment() instanceof InterfaceC2352391Gvy) {
                ((InterfaceC2352391Gvy) this.f.getFragment()).LIZ();
            }
            if (Live.getService() != null && Live.getService().startLiveManager() != null) {
                ((C639520Ovz) Live.getService().startLiveManager()).LIZLLL(this.h);
            }
        }
    }

    @Override // X.InterfaceC2270281Dmp
    public final void LJ(C695810RAy c695810RAy) {
        this.f4934t = c695810RAy;
    }

    @Override // X.AbstractC2270291Dmq, X.InterfaceC2270281Dmp
    public final void LJI(C694710R6s c694710R6s) {
        this.u = c694710R6s;
    }

    @Override // X.AbstractC2270291Dmq, X.InterfaceC2270281Dmp
    public final void LIZLLL(C694700R6r c694700R6r) {
        this.e.LIZLLL = c694700R6r;
    }

    @Override // X.AbstractC2270291Dmq, X.InterfaceC2270281Dmp
    public final void LJJJLZIJ(Bundle bundle) {
        this.f.LJJJLZIJ(bundle);
    }

    @Override // X.AbstractC2270291Dmq, X.InterfaceC2270281Dmp
    public final void LJFF(Bundle bundle) {
        LIZJ();
        InterfaceC1453760npD interfaceC1453760npD = this.f;
        if (interfaceC1453760npD != null) {
            this.w = bundle;
            interfaceC1453760npD.setBundle(bundle);
            this.f.LLJ();
        }
    }

    @Subscribe
    public void onCameraReverse(C2322281FoV c2322281FoV) {
        InterfaceC1453760npD interfaceC1453760npD;
        boolean z;
        if (this.k && this.f4933m && (interfaceC1453760npD = this.f) != null && interfaceC1453760npD.getCameraType() != (z = c2322281FoV.LIZ)) {
            this.f.LLIIII(z ? 1 : 0);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvnet(C1420630mxm c1420630mxm) {
        InterfaceC1453760npD interfaceC1453760npD;
        HashMap<String, String> map;
        if (this.k && (interfaceC1453760npD = this.f) != null) {
            if (interfaceC1453760npD.getFragment() instanceof InterfaceC2352391Gvy) {
                ((InterfaceC2352391Gvy) this.f.getFragment()).LIZIZ();
            }
            if (LiveOuterService.LLLLLLIL() == null || LiveOuterService.LLLLLLIL().LJJJJZ() == null || (map = LiveOuterService.LLLLLLIL().LJJJJZ().LIZ()) == null) {
                map = new HashMap<>();
            }
            C1447130neW c1447130neW = this.l;
            if (c1447130neW != null && c1447130neW.LIZIZ) {
                map.put("has_commerce_goods", "true");
            }
            if (c1420630mxm != null && c1420630mxm.LIZ == 1 && c1420630mxm.LIZIZ) {
                map.put("live_agreement", ProfileManager.VERSION);
                map.put("live_answer", ProfileManager.VERSION);
            }
            this.f.LJJLJ(map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [X.1Gvv] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0R6K] */
    @Override // X.InterfaceC2270281Dmp
    public final void LJII(Bundle bundle) {
        JSONObject jSONObject;
        C701360RWh aVNationalTaskTips;
        boolean z;
        int i;
        if (this.k) {
            return;
        }
        this.k = true;
        if (this.f == null) {
            if (this.g == null && Live.getService() != null && Live.getService().createStartLiveFragment() != null) {
                this.g = Live.getService().createStartLiveFragment();
            }
            InterfaceC1453760npD interfaceC1453760npD = this.g;
            if (interfaceC1453760npD != null) {
                this.f = interfaceC1453760npD;
                interfaceC1453760npD.L2(this.y);
                this.f.U1(this.z);
                FragmentTransaction fragmentTransactionBeginTransaction = this.b.fragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.o2m, this.f.getFragment());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                this.f.M2();
                this.l = new C1447130neW((ViewGroup) this.c.getParent());
                if (this.f.getFragment() instanceof InterfaceC2352391Gvy) {
                    ((InterfaceC2352391Gvy) this.f.getFragment()).LIZ();
                }
                this.h = new InterfaceC639540Ow1() { // from class: X.1Gvv
                    @Override // X.InterfaceC639540Ow1
                    public final void LJZI() {
                        InterfaceC2352261Gvl interfaceC2352261Gvl = this.a.i;
                        if (interfaceC2352261Gvl != null) {
                            interfaceC2352261Gvl.closeCamera();
                        }
                    }
                };
                if (Live.getService() != null && Live.getService().startLiveManager() != null) {
                    ((C639520Ovz) Live.getService().startLiveManager()).LIZLLL(this.h);
                }
                SimpleDraweeView simpleDraweeViewBackgroundView = this.b.backgroundView();
                this.d = simpleDraweeViewBackgroundView;
                ViewGroup.LayoutParams layoutParams = simpleDraweeViewBackgroundView.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams);
                this.d.setVisibility(8);
            }
        }
        if (this.f != null) {
            if (this.b.getCameraPos() == 0) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC1453760npD interfaceC1453760npD2 = this.f;
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            interfaceC1453760npD2.LLIIII(i);
            if (this.f.getFragment() instanceof InterfaceC2352391Gvy) {
                ((InterfaceC2352391Gvy) this.f.getFragment()).LIZ();
            }
        }
        InterfaceC694530R6a interfaceC694530R6aFilterModule = this.b.filterModule();
        this.j = interfaceC694530R6aFilterModule;
        interfaceC694530R6aFilterModule.LIZ(new Function() { // from class: X.0R6K
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return Float.valueOf(0.0f);
            }
        });
        InterfaceC2352261Gvl interfaceC2352261Gvl = this.i;
        if (interfaceC2352261Gvl != null) {
            this.q = interfaceC2352261Gvl.LIZLLL();
            this.o = this.i.LJIIJJI();
            this.p = this.i.LJI();
            this.r = this.i.LJIJI();
            this.s = this.i.LJIILL();
        }
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null && (aVNationalTaskTips = iExternalService.publishService().getAVNationalTaskTips()) != null) {
            if (!aVNationalTaskTips.LIZJ) {
                DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f11614b).show();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("toast_type", "4");
                eventMapBuilderNewBuilder.appendParam("task_id", aVNationalTaskTips.LIZ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_task_activity_warn_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.sdk.chatroom.ui.TTLiveBroadcastView", "com.ss.android.ugc.aweme.live.sdk.chatroom.ui.TTLiveBroadcastView", "showNationalTaskStickerAndMusic", "()V", "0");
            } else if (!aVNationalTaskTips.LJFF) {
                DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f11614a).show();
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("toast_type", "7");
                eventMapBuilderNewBuilder2.appendParam("task_id", aVNationalTaskTips.LIZ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_task_activity_warn_toast", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.live.sdk.chatroom.ui.TTLiveBroadcastView", "com.ss.android.ugc.aweme.live.sdk.chatroom.ui.TTLiveBroadcastView", "showNationalTaskStickerAndMusic", "()V", "0");
            } else if (!aVNationalTaskTips.LJI) {
                DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f116151).show();
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam("toast_type", "8");
                eventMapBuilderNewBuilder3.appendParam("task_id", aVNationalTaskTips.LIZ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_task_activity_warn_toast", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.live.sdk.chatroom.ui.TTLiveBroadcastView", "com.ss.android.ugc.aweme.live.sdk.chatroom.ui.TTLiveBroadcastView", "showNationalTaskStickerAndMusic", "()V", "0");
            }
        }
        C2352301Gvp c2352301Gvp = this.e;
        if (c2352301Gvp != null) {
            c2352301Gvp.LIZIZ = 1;
            c2352301Gvp.LIZ();
        }
        Task.delay(100L).continueWith(new AContinuationS695S0100000_51(this, 21), Task.UI_THREAD_EXECUTOR);
        SimpleDraweeView simpleDraweeView = this.d;
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(0);
        }
        InterfaceC1453760npD interfaceC1453760npD3 = this.f;
        if (interfaceC1453760npD3 != null) {
            this.w = bundle;
            interfaceC1453760npD3.setBundle(bundle);
            this.f.LLJ();
        }
        InterfaceC2352261Gvl interfaceC2352261Gvl2 = this.i;
        if (interfaceC2352261Gvl2 != null && (jSONObject = this.v) != null) {
            interfaceC2352261Gvl2.LL(jSONObject);
        }
    }

    @Override // X.InterfaceC2270281Dmp
    public final void LIZIZ(int i, Effect effect) {
        InterfaceC1453760npD interfaceC1453760npD = this.f;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.LLII(i, C1434670nKQ.LIZIZ(effect));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Gw1] */
    public C2352271Gvm(Context context, IRecordingOperationPanel iRecordingOperationPanel) {
        new ArrayList();
        new ArrayList();
        this.y = new C2352251Gvk(this);
        this.z = new InterfaceC639670OwE() { // from class: X.1Gw1
            @Override // X.InterfaceC639670OwE
            public final View G() {
                InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.f4934t;
                if (interfaceC2352431Gw2 != null) {
                    return interfaceC2352431Gw2.G();
                }
                return null;
            }

            @Override // X.InterfaceC639670OwE
            public final Point LJIILJJIL() {
                InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.f4934t;
                if (interfaceC2352431Gw2 != null) {
                    return interfaceC2352431Gw2.LJIILJJIL();
                }
                return null;
            }

            @Override // X.InterfaceC639670OwE
            public final boolean LJJJLL() {
                InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.f4934t;
                if (interfaceC2352431Gw2 != null) {
                    return interfaceC2352431Gw2.LJJJLL();
                }
                return true;
            }

            @Override // X.InterfaceC639670OwE
            public final List<Point> LLD() {
                return this.a.f4934t.LLD();
            }

            @Override // X.InterfaceC639670OwE
            public final Point LLIILZL() {
                return this.a.f4934t.LLIILZL();
            }

            @Override // X.InterfaceC639670OwE
            public final float getPreviewFps() {
                return this.a.f4934t.getPreviewFps();
            }

            @Override // X.InterfaceC639670OwE
            public final C637690Ot2 getCameraECInfo() {
                C695820RAz cameraECInfo;
                InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.f4934t;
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
            public final void closeCamera() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("closeCamera mCameraStateListener: ");
                sb.append(this.a.f4934t);
                C1EWD.LIZJ(6, "TTLiveBroadcastView", StringBuilderCache.release(sb));
                InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.f4934t;
                if (interfaceC2352431Gw2 != null) {
                    interfaceC2352431Gw2.LIZIZ();
                }
            }

            @Override // X.InterfaceC639670OwE
            public final void openCamera() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openCamera  mCameraStateListener: ");
                sb.append(this.a.f4934t);
                C1EWD.LIZJ(6, "TTLiveBroadcastView", StringBuilderCache.release(sb));
                InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.f4934t;
                if (interfaceC2352431Gw2 != null) {
                    interfaceC2352431Gw2.LJIIL();
                    Task.delay(500L).continueWith(new AContinuationS695S0100000_51(this.a, 24), Task.UI_THREAD_EXECUTOR);
                }
            }

            @Override // X.InterfaceC639670OwE
            public final void startZoom(float f) {
                this.a.f4934t.startZoom(f);
            }

            @Override // X.InterfaceC639670OwE
            public final void ge(boolean z) {
                InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.f4934t;
                if (interfaceC2352431Gw2 != null) {
                    interfaceC2352431Gw2.LIZLLL(z);
                }
            }

            @Override // X.InterfaceC639670OwE
            public final void x2(int i) {
                InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.f4934t;
                if (interfaceC2352431Gw2 != null) {
                    interfaceC2352431Gw2.LIZJ(i);
                }
            }

            @Override // X.InterfaceC639670OwE
            public final void LLZILL(int i, int i2) {
                this.a.f4934t.LLZILL(i, i2);
            }

            @Override // X.InterfaceC639670OwE
            public final void setPreviewSize(int i, int i2) {
                InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.f4934t;
                if (interfaceC2352431Gw2 != null) {
                    interfaceC2352431Gw2.setPreviewSize(i, i2);
                }
            }

            @Override // X.InterfaceC639670OwE
            public final void nI(float f, float f2, float f3, float f4) {
                InterfaceC2352431Gw2 interfaceC2352431Gw2 = this.a.f4934t;
                if (interfaceC2352431Gw2 != null) {
                    interfaceC2352431Gw2.LIZ(f3, f4);
                }
            }
        };
        if (C01DP.LIZ) {
            LiveInitExecutorProxy.INSTANCE.ensureLazy("TTLiveBroadcastView");
        }
        EventBusWrapper.register(this);
        this.a = context;
        this.b = iRecordingOperationPanel;
        if (iRecordingOperationPanel != null) {
            iRecordingOperationPanel.getLifecycle().addObserver(this);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setVisibility(4);
        FrameLayout frameLayout2 = this.c;
        frameLayout2.setId(R.id.o2m);
        SceneContextHookUtil.setViewInvokePoint(frameLayout2, "com.ss.android.ugc.aweme.live.sdk.chatroom.ui.TTLiveBroadcastView.initView()");
        this.e = new C2352301Gvp(this.c);
        if (Live.getService() != null && Live.getService().createStartLiveFragment() != null) {
            this.g = Live.getService().createStartLiveFragment();
        }
        this.i = iRecordingOperationPanel.videoRecorder();
    }
}
