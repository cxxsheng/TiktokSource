package X;

import Y.ACallableS437S0100000_51;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.qrcode.data.BusinessInfoConfig;
import com.ss.android.ugc.aweme.qrcode.ecom.view.CommodityScanSettings;
import com.ss.android.ugc.aweme.qrcode.ecom.view.PermissionGuideView;
import com.ss.android.ugc.aweme.qrcode.experiment.PhotoSearchTarget15Experiment;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.qrcode.scanner.MediaScanConfigure;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.qrcode.view.QRCodeBottomFunctionView;
import com.ss.android.ugc.aweme.qrcode.view.ScanLineView;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.qrcode.view.ScanTabLayout;
import com.ss.android.ugc.aweme.qrcode.view.ScanViewPager;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS175S1100000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.1HLD, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HLD extends C2358181HCr implements InterfaceC539680KzL, IScanFragmentView {
    public long A;
    public C207616165z e;
    public IScanPresenter f;
    public boolean g;
    public String h;
    public C2343821Gi9 j;
    public InterfaceC2201201Ayh k;
    public MediaScanConfigure l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractScanFragment f4976m;
    public boolean p;
    public ScanViewPager q;
    public ScanTabLayout r;
    public ScanSurfaceView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f4977t;
    public ScanLineView u;
    public LoadingDialog v;
    public QRCodeBottomFunctionView w;
    public QRCodeBottomFunctionView x;
    public PermissionGuideView y;
    public final String c = "2";
    public final String d = "scan_qr_code";
    public final List<AbstractScanFragment> n = new ArrayList();
    public final C1HLG o = new ViewPager.OnPageChangeListener() { // from class: X.1HLG
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            String fragmentTag;
            ScanSurfaceView scanSurfaceView;
            AbstractScanFragment abstractScanFragment = (AbstractScanFragment) CollectionsKt___CollectionsKt.getOrNull(this.a.n, i);
            if (abstractScanFragment == null || (fragmentTag = abstractScanFragment.getFragmentTag()) == null) {
                fragmentTag = "";
            }
            Iterator it = ((ArrayList) this.a.n).iterator();
            while (it.hasNext()) {
                ((AbstractScanFragment) it.next()).onFragmentSelected(i, fragmentTag);
            }
            this.a.AV(i, false);
            ScanSurfaceView scanSurfaceView2 = this.a.s;
            if ((scanSurfaceView2 == null || scanSurfaceView2.getMCameraPosition() != 0) && (scanSurfaceView = this.a.s) != null) {
                scanSurfaceView.LJII(0);
            }
            this.a.uV();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
            if (i < 1) {
                QRCodeBottomFunctionView qRCodeBottomFunctionView = this.a.w;
                if (qRCodeBottomFunctionView != null) {
                    qRCodeBottomFunctionView.setAlpha(1 - f);
                }
                QRCodeBottomFunctionView qRCodeBottomFunctionView2 = this.a.x;
                if (qRCodeBottomFunctionView2 != null) {
                    qRCodeBottomFunctionView2.setAlpha(1 - f);
                }
            }
        }
    };
    public boolean z = true;
    public final C1HLI B = new C1HLI(this);

    @Override // X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/qrcode/ecom/ScanCommodityVesselFragment";
    }

    @Override // X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ScanCommodityVesselFragment";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void mq(boolean z) {
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception exc) {
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView
    public final ScanSurfaceView rJ() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void LLLJL() {
        C0X1W.LIZ(this.v);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void TK() {
        ScanLineView scanLineView = this.u;
        if (scanLineView != null) {
            scanLineView.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView, com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void startScan() {
        ScanSurfaceView scanSurfaceView = this.s;
        if (scanSurfaceView != null) {
            scanSurfaceView.LJIIJ();
        }
    }

    public final void wV() {
        this.A = SystemClock.elapsedRealtime();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void YU() {
        ThreadUtils.LIZJ(4000L, new Runnable() { // from class: X.1HLA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IQRCodeScanner iQRCodeScanner;
                this.a.getClass();
                C2360181HKj.LIZJ(false);
                C2360181HKj.LIZ.storeBoolean(C2360181HKj.LIZJ, false);
                ScanSurfaceView scanSurfaceView = this.a.s;
                if (scanSurfaceView != null && (iQRCodeScanner = scanSurfaceView.b) != null) {
                    iQRCodeScanner.enableCameraScan(true, 65536L);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void stopCamera() {
        ScanSurfaceView scanSurfaceView = this.s;
        if (scanSurfaceView != null) {
            Task.callInBackground(new ACallableS437S0100000_51(scanSurfaceView, 11));
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void vq() {
        C834310WhO c834310WhO;
        AnimatorSet animatorSet;
        ScanLineView scanLineView = this.u;
        if (scanLineView != null && (c834310WhO = scanLineView.e) != null && (animatorSet = c834310WhO.LIZ) != null) {
            animatorSet.cancel();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (this.g) {
            uV();
        }
        IScanPresenter iScanPresenter = this.f;
        if (iScanPresenter != null) {
            iScanPresenter.onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void showLoadingDialog() {
        LoadingDialog loadingDialog = this.v;
        if (loadingDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loadingDialog);
            loadingDialog.showLoading();
            return;
        }
        LoadingDialog loadingDialogShow = LoadingDialog.show(getContext(), "");
        this.v = loadingDialogShow;
        if (loadingDialogShow == null) {
            return;
        }
        loadingDialogShow.setIndeterminate(false);
    }

    public final String vV() {
        if (Build.VERSION.SDK_INT >= 33) {
            Lazy lazy = PhotoSearchTarget15Experiment.LIZ;
            if (((Number) PhotoSearchTarget15Experiment.LIZ.getValue()).intValue() == 1) {
                return "android.permission.READ_MEDIA_IMAGES";
            }
            return "android.permission.READ_EXTERNAL_STORAGE";
        }
        return "android.permission.READ_EXTERNAL_STORAGE";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBus.getDefault().unregister(this);
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.k;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.dismissProgressDialog();
        }
        InterfaceC2201201Ayh interfaceC2201201Ayh2 = this.k;
        if (interfaceC2201201Ayh2 != null) {
            interfaceC2201201Ayh2.bindView(null);
        }
        ScanViewPager scanViewPager = this.q;
        if (scanViewPager != null) {
            scanViewPager.removeOnPageChangeListener(this.o);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        QrCodeScanImpl.LJIIL().LIZIZ();
        super.onResume();
        IScanPresenter iScanPresenter = this.f;
        if (iScanPresenter != null) {
            iScanPresenter.onResume();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && EzPermission.isGranted(activity, "android.permission.CAMERA") && !this.p) {
            xV();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView
    public final void refreshView() {
        if (((ArrayList) this.n).size() <= 1) {
            ScanTabLayout scanTabLayout = this.r;
            if (scanTabLayout != null) {
                scanTabLayout.setVisibility(8);
            }
            C831770WdI.LJFF(getContext(), this.r);
            View view = getView();
            if (view != null) {
                view.requestLayout();
            }
        }
    }

    public final void uV() {
        IQRCodeScanner iQRCodeScanner;
        ScanSurfaceView scanSurfaceView = this.s;
        if (scanSurfaceView != null && (iQRCodeScanner = scanSurfaceView.b) != null) {
            iQRCodeScanner.closeLight();
        }
        this.g = false;
        DmtTextView dmtTextView = this.f4977t;
        if (dmtTextView != null) {
            dmtTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getResources().getDrawable(R.drawable.__res_0x7f0828cd), (Drawable) null, (Drawable) null);
        }
        DmtTextView dmtTextView2 = this.f4977t;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(R.string.__res_0x7f115091);
        }
    }

    public final void xV() {
        View view;
        ViewGroup viewGroup;
        if (this.p) {
            return;
        }
        Context context = getContext();
        if (context != null && (view = getView()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zj__res_0x7f0aa6b4)) != null) {
            ScanSurfaceView scanSurfaceView = new ScanSurfaceView(context, null);
            viewGroup.addView(scanSurfaceView, -1, -1);
            this.s = scanSurfaceView;
            scanSurfaceView.LIZLLL(new ALambdaS882S0100000_51(this, 310), this, this.h);
            ScanViewPager scanViewPager = this.q;
            if (scanViewPager != null) {
                ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(this, 249);
                ALambdaS987S0100000_51 aLambdaS987S0100000_51 = new ALambdaS987S0100000_51(this, 42);
                scanViewPager.b = aLambdaS935S0100000_51;
                scanViewPager.c = aLambdaS987S0100000_51;
            }
            ScanSurfaceView scanSurfaceView2 = this.s;
            if (scanSurfaceView2 != null) {
                scanSurfaceView2.setMISurfaceLifeCycle(new InterfaceC2360231HKo() { // from class: X.1HLV
                    @Override // X.InterfaceC2360231HKo
                    public final void LIZ() {
                        this.LIZ.vq();
                    }

                    @Override // X.InterfaceC2360231HKo
                    public final void LIZIZ() {
                        this.LIZ.TK();
                    }
                });
            }
            ScanSurfaceView scanSurfaceView3 = this.s;
            if (scanSurfaceView3 != null) {
                scanSurfaceView3.LIZIZ(null);
            }
        }
        this.p = true;
        PermissionGuideView permissionGuideView = this.y;
        if (permissionGuideView != null) {
            ViewExtensionsKt.makeGone(permissionGuideView);
        }
        AbstractScanFragment abstractScanFragment = this.f4976m;
        if (abstractScanFragment != null) {
            abstractScanFragment.onCameraPermissionGranted();
        }
        ScanSurfaceView scanSurfaceView4 = this.s;
        if (scanSurfaceView4 != null) {
            scanSurfaceView4.LJI();
        }
        ScanSurfaceView scanSurfaceView5 = this.s;
        if (scanSurfaceView5 != null) {
            scanSurfaceView5.LJIIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void O4(ScanFrom scanFrom) {
        IScanView.DefaultImpls.setFinishScanFrom(this, scanFrom);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView
    public final void chooseImage(int i) {
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.k;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.chooseImage(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView
    public final void Kn(Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IScanPresenter iScanPresenter = this.f;
        if (iScanPresenter != null) {
            iScanPresenter.onActivityResult(10007, -1, data);
        }
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.k;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.onActivityResult(10007, -1, data);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView
    public final void Wz(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (getActivity() == null) {
            return;
        }
        startActivityForResult(intent, 10007);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void Ni(int i) {
        long j;
        if (i < 700 && TextUtils.equals(this.h, "qr_code_detail")) {
            j = 700;
        } else {
            j = i;
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0hrC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentActivity activity;
                    FragmentActivity activity2 = this.a.getActivity();
                    if (activity2 != null && !activity2.isFinishing() && (activity = this.a.getActivity()) != null) {
                        activity.finish();
                    }
                }
            }, j);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNetStateChangeEvent(C459680Htb c459680Htb) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (NetworkStateManager.getInstance().LIZ()) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1xb_res_0x7f0ab56e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            AbstractScanFragment abstractScanFragment = this.f4976m;
            if (abstractScanFragment != null) {
                abstractScanFragment.isNetworkAvailable(true);
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1xb_res_0x7f0ab56e)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        AbstractScanFragment abstractScanFragment2 = this.f4976m;
        if (abstractScanFragment2 == null) {
            return;
        }
        abstractScanFragment2.isNetworkAvailable(false);
    }

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(String str) {
        ActivityResultCaller activityResultCaller = this.f4976m;
        if (activityResultCaller instanceof InterfaceC539680KzL) {
            InterfaceC539680KzL interfaceC539680KzL = (InterfaceC539680KzL) activityResultCaller;
            if (interfaceC539680KzL != null) {
                interfaceC539680KzL.onChooseAvatarSuccess(str);
                return;
            }
            return;
        }
        if (str == null || !CommodityScanSettings.INSTANCE.getFixQr2760()) {
            return;
        }
        C2360181HKj.LIZJ(false);
        C2360181HKj.LIZ.storeBoolean(C2360181HKj.LIZJ, false);
        showLoadingDialog();
        C2360181HKj.LIZLLL(true);
        if (C20717015vJ.LIZIZ()) {
            InterfaceC20719915vm interfaceC20719915vm = (InterfaceC20719915vm) this.B.get();
            if (interfaceC20719915vm == null) {
                return;
            }
            interfaceC20719915vm.LIZIZ(str, C21327618Rr.LIZLLL(this.l), new ALambdaS175S1100000_51(this, str, 6));
            return;
        }
        ScanSurfaceView scanSurfaceView = this.s;
        if (scanSurfaceView == null) {
            return;
        }
        scanSurfaceView.LJIIIZ(str, scanSurfaceView.LIZJ(true));
    }

    public final void AV(int i, boolean z) {
        IScanPresenter scanPresenter;
        C1HLN c1hln;
        ScanLineView scanLineView;
        ScanSurfaceView scanSurfaceView;
        IQRCodeScanner.OnEnigmaScanListener qRCodeListener;
        if (i >= ((ArrayList) this.n).size()) {
            return;
        }
        AbstractScanFragment abstractScanFragment = (AbstractScanFragment) ((ArrayList) this.n).get(i);
        this.f4976m = abstractScanFragment;
        IMessageCenter.Listener patternListener = null;
        if (abstractScanFragment != null) {
            scanPresenter = abstractScanFragment.getScanPresenter(getActivity());
        } else {
            scanPresenter = null;
        }
        this.f = scanPresenter;
        if (CommodityScanSettings.INSTANCE.getFixQr2760() && (scanSurfaceView = this.s) != null) {
            AbstractScanFragment abstractScanFragment2 = this.f4976m;
            if (abstractScanFragment2 != null) {
                qRCodeListener = abstractScanFragment2.getQRCodeListener();
            } else {
                qRCodeListener = null;
            }
            AbstractScanFragment abstractScanFragment3 = this.f4976m;
            if (abstractScanFragment3 != null) {
                patternListener = abstractScanFragment3.getPatternListener();
            }
            scanSurfaceView.LJIIIIZZ(qRCodeListener, patternListener);
        }
        AbstractScanFragment abstractScanFragment4 = this.f4976m;
        if (abstractScanFragment4 == null || (c1hln = abstractScanFragment4.getPageConfig()) == null) {
            c1hln = new C1HLN(false, false, false, false);
        }
        if (c1hln.LIZLLL && (scanLineView = this.u) != null) {
            scanLineView.LJ();
        }
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.k;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.bindView(this);
        }
        zV(this.w, c1hln.LIZ, z);
        zV(this.x, c1hln.LIZIZ, z);
        zV(this.f4977t, c1hln.LIZJ, z);
        zV(this.u, c1hln.LIZLLL, z);
    }

    @Override // X.C2358181HCr
    public final void switchToFragment(String srcFragmentTag, String targetFragmentTag) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        ScanSurfaceView scanSurfaceView;
        AbstractScanFragment abstractScanFragment;
        Intrinsics.checkNotNullParameter(srcFragmentTag, "srcFragmentTag");
        Intrinsics.checkNotNullParameter(targetFragmentTag, "targetFragmentTag");
        if (((ArrayList) this.n).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) this.n).iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((AbstractScanFragment) next).getFragmentTag(), srcFragmentTag)) {
                i2 = i;
            }
            i = i3;
        }
        Iterator it2 = ((ArrayList) BusinessInfoConfig.LJFF).iterator();
        while (it2.hasNext()) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(((C1224460hrN) it2.next()).LIZ).getConstructor(new Class[0]).newInstance(new Object[0]);
                if ((objNewInstance instanceof AbstractScanFragment) && (abstractScanFragment = (AbstractScanFragment) objNewInstance) != null && Intrinsics.areEqual(abstractScanFragment.getFragmentTag(), targetFragmentTag)) {
                    abstractScanFragment.setParentScanView(this);
                    abstractScanFragment.setArguments(getArguments());
                    ((ArrayList) this.n).set(i2, abstractScanFragment);
                }
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.eco.sca14", "swtfr", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            }
        }
        C2343821Gi9 c2343821Gi9 = this.j;
        if (c2343821Gi9 != null) {
            ScanViewPager scanViewPager = this.q;
            if (scanViewPager != null) {
                c2343821Gi9.LJJI(i2, scanViewPager);
            }
            c2343821Gi9.notifyDataSetChanged();
        }
        AV(i2, true);
        ScanSurfaceView scanSurfaceView2 = this.s;
        if ((scanSurfaceView2 == null || scanSurfaceView2.getMCameraPosition() != 0) && this.p && (scanSurfaceView = this.s) != null) {
            scanSurfaceView.LJII(0);
        }
        uV();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0226  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r10, android.os.Bundle r11) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1069
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HLD.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12b0, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        ScanSurfaceView scanSurfaceView;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 10007 && this.p && (scanSurfaceView = this.s) != null) {
            scanSurfaceView.LJI();
        }
        IScanPresenter iScanPresenter = this.f;
        if (iScanPresenter != null) {
            iScanPresenter.onActivityResult(i, i2, intent);
        }
        InterfaceC2201201Ayh interfaceC2201201Ayh = this.k;
        if (interfaceC2201201Ayh != null) {
            interfaceC2201201Ayh.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    public final void zV(View view, boolean z, boolean z2) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator interpolator;
        if (view != null) {
            if (z) {
                view.setVisibility(0);
                if (z2) {
                    view.setAlpha(0.0f);
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (interpolator = viewPropertyAnimatorAlpha.setInterpolator(new AccelerateDecelerateInterpolator())) != null) {
                        interpolator.start();
                        return;
                    }
                    return;
                }
                return;
            }
            view.setVisibility(8);
        }
    }
}
