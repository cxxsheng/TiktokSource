package X;

import Y.ACallableS403S0100000_16;
import Y.AContinuationS665S0100000_16;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiQRCodeCountExp;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.QRCodeAutoZoomHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.QRCodeResultHandler;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.ScanQRIntermediateScene;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeAutoZoomItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResultModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.SearchScanOptNetworkExp;
import defpackage.SearchScanOptNetworkTimeExp;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0RLL, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RLL extends LogicComponent<C0RLV> implements C0RLV, InterfaceC680210QfQ, InterfaceC698440RLb {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2069m;
    public final Lazy n;
    public final Lazy o;
    public final ScanQRIntermediateScene p;
    public final TransmitHandler q;
    public final Lazy r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final RunnableC684550QmQ f2070t;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        this.f2069m.getValue();
        this.n.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        this.f2069m.getValue();
        this.n.getValue();
    }

    public final InterfaceC698430RLa t0() {
        return (InterfaceC698430RLa) this.r.getValue();
    }

    public final C0R17 u0() {
        return (C0R17) this.c.getValue(this, u[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        QmiHandler.removeCallbacks2(this.q, this.f2070t);
    }

    public final void s0() {
        ((InterfaceC698560RLn) this.o.getValue()).d("ScanQRIntermediateScene", "closeCamera");
        this.q.post(new Runnable() { // from class: X.0RLN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventBus.getDefault().post(new HandleSuccessEvent(3, 0, null, 6, null));
                C0RLL c0rll = this.a;
                ((InterfaceC687550QrG) c0rll.d.getValue(c0rll, C0RLL.u[1])).Kf1(C1496380ovx.LIZ("bpea-camera_tools_album_scene_release"), true, false);
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0RLL.class, "scanCoreApiComponent", "getScanCoreApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0RLL.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0RLL.class, "gestureComponent", "getGestureComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/gesture/ScanGestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0RLL.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0RLL.class, "album", "getAlbum()Lcom/ss/android/ugc/aweme/album/als/AlbumApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C0RLL.class, "delegateLogicActivity", "getDelegateLogicActivity()Lcom/ss/android/ugc/aweme/shortvideo/record/IDelegateLogicActivity;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C0RLL.class, "lifecycleOwner", "getLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C0RLL.class, "intent", "getIntent()Landroid/content/Intent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C0RLL.class, "albumGuide", "getAlbumGuide()Lcom/ss/android/ugc/aweme/shortvideo/scan/ScanAlbumGuideApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C0RLL.class, "tabApiComponent", "getTabApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tab/ScanBottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC684120Qlj interfaceC684120Qlj;
        C694510R5y c694510R5yR0;
        super.onCreate();
        EventBus.getDefault().register(this);
        u0().T21(this);
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        t0().log();
        C697550RHq c697550RHq = C697550RHq.LIZ;
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = u;
        this.p.j = new QRCodeResultHandler((FragmentActivity) activityLJ, c697550RHq, ((ShortVideoContext) c680150QfK.getValue(this, kPropertyArr[3])).LJJ().j, (LifecycleOwner) this.i.getValue(this, kPropertyArr[6]), (Intent) this.j.getValue(this, kPropertyArr[7]), (InterfaceC694490R5w) this.h.getValue(this, kPropertyArr[5]));
        C692300Qyv c692300QyvP20 = ((C0RLP) this.e.getValue(this, kPropertyArr[2])).P20();
        Activity activityLJ2 = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c692300QyvP20.observe((ComponentActivity) activityLJ2, new AObjectS286S0100000_16(this, 233));
        t0().config();
        if (C0RN7.LIZ.LJIIL() && (interfaceC684120Qlj = (InterfaceC684120Qlj) this.l.getValue(this, kPropertyArr[9])) != null && (c694510R5yR0 = interfaceC684120Qlj.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 234));
        }
    }

    @Override // X.C0RLV
    public final void BU(Bitmap bitmap) {
        this.p.n = bitmap;
    }

    @Override // X.InterfaceC698440RLb
    public final boolean LLLLLLZZ(ScanResultModel resultModel) {
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        handleQRCodeScan(new Pair<>(resultModel, Boolean.FALSE));
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleNetworkStatus(C1297560jlH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != 0 && NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) && ((Boolean) SearchScanOptNetworkExp.LIZ.getValue()).booleanValue()) {
            C0R17 c0r17U0 = u0();
            String strLIZIZ = ScanMobHelper.LIZIZ();
            ArrayList<AbstractC698790RMk> arrayList = new ArrayList<>();
            arrayList.add(C698880RMt.LIZLLL);
            arrayList.add(C698900RMv.LIZLLL);
            c0r17U0.cd0(strLIZIZ, arrayList);
        }
    }

    public final void x0(boolean z) {
        if (!this.a.isAdded(this.p)) {
            if (z) {
                this.a.add(R.id.vo7, this.p, "ScanQRIntermediateScene");
            } else {
                this.a.add(R.id.vo8, this.p, "ScanQRIntermediateScene");
            }
        }
        this.a.show(this.p);
        ScanQRIntermediateScene scanQRIntermediateScene = this.p;
        if (scanQRIntermediateScene.o && scanQRIntermediateScene.n != null) {
            View view = scanQRIntermediateScene.i;
            if (view != null) {
                view.setVisibility(0);
            }
            C0RLO c0rlo = scanQRIntermediateScene.j;
            if (c0rlo != null) {
                c0rlo.showLoading();
            }
            ImageView imageView = scanQRIntermediateScene.f;
            if (imageView != null) {
                imageView.setImageBitmap(scanQRIntermediateScene.n);
            }
            View view2 = scanQRIntermediateScene.d;
            if (view2 != null) {
                view2.setVisibility(0);
                Button button = scanQRIntermediateScene.k;
                if (button != null) {
                    button.setVisibility(0);
                }
                ScanQRIntermediateScene.LLJLIL(view2);
                TextView textView = scanQRIntermediateScene.g;
                if (textView != null) {
                    textView.setVisibility(0);
                    ScanQRIntermediateScene.LLJLIL(textView);
                }
                Button button2 = scanQRIntermediateScene.k;
                if (button2 != null) {
                    ScanQRIntermediateScene.LLJLIL(button2);
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleQRCodeScan(Pair<ScanResultModel, Boolean> pair) {
        ScanFrom scanFrom;
        QRCodeAutoZoomItem qrCodeAutoZoomItem;
        QRCodeAutoZoomHelper qRCodeAutoZoomHelper;
        Intrinsics.checkNotNullParameter(pair, "pair");
        ScanResultModel first = pair.getFirst();
        final boolean zBooleanValue = pair.getSecond().booleanValue();
        t0().config();
        if (C0RN7.LIZ.LJIIL() && (qrCodeAutoZoomItem = first.getQrCodeAutoZoomItem()) != null && (qRCodeAutoZoomHelper = (QRCodeAutoZoomHelper) this.n.getValue()) != null) {
            qRCodeAutoZoomHelper.LIZ(qrCodeAutoZoomItem);
        }
        if (first.getQrcodeItems().isEmpty()) {
            return;
        }
        if (((Boolean) SearchScanOptNetworkExp.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(ScanMobHelper.LIZLLL(), "qr_code") && !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            if (this.s) {
                return;
            }
            this.s = true;
            this.q.post(new Runnable() { // from class: X.0QmP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.u0().Nh(ScanMobHelper.LIZIZ());
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    String string = C2274291DtI.LJFF(this.a).getString(R.string.__res_0x7f117792);
                    C677860Qbd c677860Qbd = c677850Qbc.LIZ;
                    c677860Qbd.LIZ = string;
                    c677860Qbd.LJFF = 3000;
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(applicationContext, c677850Qbc).show();
                    C0RLL c0rll = this.a;
                    c0rll.q.postDelayed(c0rll.f2070t, ((Number) SearchScanOptNetworkTimeExp.LIZ.getValue()).longValue());
                }
            });
            return;
        }
        C684050Qlc c684050Qlc = C684050Qlc.LIZ;
        if (zBooleanValue) {
            scanFrom = ScanFrom.SCAN_ALBUM;
        } else {
            scanFrom = ScanFrom.SCAN_CAMERA;
        }
        String sourceType = scanFrom.getSourceType();
        c684050Qlc.getClass();
        Intrinsics.checkNotNullParameter(sourceType, "<set-?>");
        C684050Qlc.LIZJ = sourceType;
        ScanQRIntermediateScene scanQRIntermediateScene = this.p;
        scanQRIntermediateScene.o = zBooleanValue;
        scanQRIntermediateScene.c.clear();
        this.q.post(new Runnable() { // from class: X.0RLI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0RLJ c0rlj;
                this.a.u0().Nh(ScanMobHelper.LIZIZ());
                C0RLL c0rll = this.a;
                C680160QfL c680160QfL = c0rll.k;
                KProperty<?>[] kPropertyArr = C0RLL.u;
                C0RLJ c0rlj2 = (C0RLJ) c680160QfL.getValue(c0rll, kPropertyArr[8]);
                if (c0rlj2 != null && c0rlj2.isShowing() && (c0rlj = (C0RLJ) c0rll.k.getValue(c0rll, kPropertyArr[8])) != null) {
                    c0rlj.iN();
                }
                if (zBooleanValue) {
                    C0RLL c0rll2 = this.a;
                    ((InterfaceC681950QiE) c0rll2.g.getValue(c0rll2, kPropertyArr[4])).Fp0(true);
                    this.a.x0(true);
                }
            }
        });
        ScanMobHelper.LJIILIIL(first.getQrcodeItems().size(), ScanMobHelper.LIZIZ(), ScanMobHelper.LIZJ());
        int i = SearchMultiQRCodeCountExp.get();
        if (i != -1 && first.getQrcodeItems().size() > i) {
            first.setQrcodeItems(new ArrayList<>(first.getQrcodeItems().subList(0, i)));
        }
        if (first.getQrcodeItems().size() > 1) {
            ArrayList<QRCodeItem> qrcodeItems = first.getQrcodeItems();
            Intrinsics.checkNotNullParameter(qrcodeItems, "qrcodeItems");
            InterfaceC698560RLn interfaceC698560RLn = (InterfaceC698560RLn) this.o.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showMultiGreenDot: start-0: qrcodeItems= ");
            sb.append(qrcodeItems);
            sb.append('}');
            interfaceC698560RLn.d("ScanQRIntermediateScene", StringBuilderCache.release(sb));
            this.p.LLJJL(qrcodeItems);
            if (zBooleanValue) {
                ACallableS403S0100000_16 aCallableS403S0100000_16 = new ACallableS403S0100000_16(this, 8);
                Executor executor = Task.UI_THREAD_EXECUTOR;
                Task.call(aCallableS403S0100000_16, executor).continueWith(new AContinuationS665S0100000_16(this, 1), executor);
                return;
            } else {
                ACallableS403S0100000_16 aCallableS403S0100000_162 = new ACallableS403S0100000_16(this, 9);
                Executor executor2 = Task.UI_THREAD_EXECUTOR;
                Task.call(aCallableS403S0100000_162, executor2).continueWith(new AContinuationS665S0100000_16(this, 2), executor2).continueWith(new AContinuationS665S0100000_16(this, 3), executor2);
                return;
            }
        }
        ArrayList<QRCodeItem> qrcodeItems2 = first.getQrcodeItems();
        Intrinsics.checkNotNullParameter(qrcodeItems2, "qrcodeItems");
        QRCodeItem qRCodeItem = qrcodeItems2.get(0);
        Intrinsics.checkNotNullExpressionValue(qRCodeItem, "get(...)");
        this.p.LLJJL(qrcodeItems2);
        Bitmap currentPreViewFrame = qRCodeItem.getCurrentPreViewFrame();
        if (currentPreViewFrame != null) {
            this.p.n = currentPreViewFrame;
        }
        if (zBooleanValue) {
            Task.call(new ACallableS403S0100000_16(this, 10), Task.UI_THREAD_EXECUTOR);
            return;
        }
        ACallableS403S0100000_16 aCallableS403S0100000_163 = new ACallableS403S0100000_16(this, 11);
        Executor executor3 = Task.UI_THREAD_EXECUTOR;
        Task.call(aCallableS403S0100000_163, executor3).continueWith(new AContinuationS665S0100000_16(this, 4), executor3).continueWith(new AContinuationS665S0100000_16(this, 5), executor3);
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [X.0QmQ] */
    public C0RLL(ScanRecordRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, C0R17.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = C680170QfM.LIZ(diContainer, C0RLP.class);
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC681950QiE.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC694490R5w.class);
        this.i = C680170QfM.LIZ(diContainer, LifecycleOwner.class);
        this.j = C680170QfM.LIZ(diContainer, Intent.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0RLJ.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC684120Qlj.class);
        this.f2069m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 597));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 596));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 598));
        this.p = new ScanQRIntermediateScene(diContainer);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScanQRCodeResultComponent2_<init>_handler");
        this.q = transmitHandler;
        C2268221DjV.LIZ().LJLJJLL();
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(574));
        this.f2070t = new Runnable() { // from class: X.0QmQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0RLL c0rll = this.a;
                c0rll.s = false;
                C0R17 c0r17U0 = c0rll.u0();
                String strLIZIZ = ScanMobHelper.LIZIZ();
                ArrayList<AbstractC698790RMk> arrayList = new ArrayList<>();
                arrayList.add(C698880RMt.LIZLLL);
                arrayList.add(C698900RMv.LIZLLL);
                c0r17U0.cd0(strLIZIZ, arrayList);
            }
        };
    }
}
