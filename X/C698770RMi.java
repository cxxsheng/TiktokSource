package X;

import Y.AObjectS286S0100000_16;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.als.LogicComponent;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.scanner.IScanController;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiQRCodeExp;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import com.ss.android.vesdk.algorithm.IVEAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0RMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698770RMi extends LogicComponent<C0R17> implements C0R17, InterfaceC680210QfQ, SensorEventListener {
    public static final /* synthetic */ KProperty<Object>[] G;
    public final C694510R5y<Unit> A;
    public final C694510R5y B;
    public final C694510R5y<Unit> C;
    public final C694510R5y D;
    public final C694510R5y<Unit> E;
    public final C694510R5y F;
    public final ObjectContainer a;
    public final Function0<C0GDR> b;
    public final Cert c;
    public final boolean d;
    public final C698770RMi e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public volatile boolean j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f2072m;
    public boolean n;
    public long o;
    public Disposable p;
    public ArrayList<AbstractC698790RMk> q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2073t;
    public final HashMap<AbstractC698790RMk, IVEAlgorithmParam> u;
    public final HashMap<AbstractC698790RMk, IVEAlgorithmParam> v;
    public final HashMap<AbstractC698790RMk, Integer> w;
    public final Lazy x;
    public final C431470GpC<Boolean> y;
    public final C431470GpC z;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // X.C0R17
    public final C694510R5y FE0() {
        return this.B;
    }

    @Override // X.C0R17
    public final boolean Ft() {
        return this.d;
    }

    @Override // X.C0R17
    public final C694510R5y JU0() {
        return this.D;
    }

    @Override // X.C0R17
    public final C431470GpC M91() {
        return this.z;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0R17
    public final C694510R5y nQ0() {
        return this.F;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.f2072m.getValue(this, G[6]);
    }

    public final InterfaceC687550QrG t0() {
        return (InterfaceC687550QrG) this.f.getValue(this, G[0]);
    }

    public final InterfaceC698430RLa u0() {
        return (InterfaceC698430RLa) this.k.getValue(this, G[4]);
    }

    public final InterfaceC698560RLn x0() {
        return (InterfaceC698560RLn) this.r.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        t0().CN().observe(this, new AObjectS286S0100000_16(this, 247));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Nh("onDestroy");
        ((ArrayList) ((C0RLZ) this.x.getValue()).LJ).clear();
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C698770RMi.class, "cameraCoreApiComponent", "getCameraCoreApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C698770RMi.class, "scanBEFViewApi", "getScanBEFViewApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanBEFViewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C698770RMi.class, "scanGuideApi", "getScanGuideApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/ScanGuideApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C698770RMi.class, "qrIntermediateComponent", "getQrIntermediateComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/qrcode/ScanQRCodeResultComponent2;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C698770RMi.class, "scanContext", "getScanContext()Lcom/ss/android/ugc/aweme/shortvideo/scan/IScanBaseContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C698770RMi.class, "scanRepo", "getScanRepo()Lcom/ss/android/ugc/aweme/shortvideo/scan/result/IScanResultRepo;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C698770RMi.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl7);
        G = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        t0().l0().getScanController().onSensorChanged(sensorEvent);
    }

    @Override // X.C0R17
    public final void T21(InterfaceC698440RLb scanResultProcessor) {
        Intrinsics.checkNotNullParameter(scanResultProcessor, "scanResultProcessor");
        ((ArrayList) ((C0RLZ) this.x.getValue()).LJ).add(scanResultProcessor);
    }

    @Override // X.C0R17
    public final void Nh(String enterFrom) {
        VEBaseAlgorithmParam vEBaseAlgorithmParam;
        int iIntValue;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!this.j) {
            return;
        }
        this.j = false;
        x0().d("scan-core", "stop scan from " + enterFrom);
        this.C.LJI(Unit.INSTANCE);
        for (Pair pair : MapsKt___MapsKt.toList(this.v)) {
            try {
                x0().d("scan-core", "remove algo " + pair.getFirst() + " from ve");
                Object second = pair.getSecond();
                if ((second instanceof VEBaseAlgorithmParam) && (vEBaseAlgorithmParam = (VEBaseAlgorithmParam) second) != null) {
                    IScanController scanController = t0().l0().getScanController();
                    Integer num = this.w.get(pair.getFirst());
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    scanController.removeAlgorithm(vEBaseAlgorithmParam, iIntValue);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sca.rec.sca27", "stosca", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        ((SensorManager) this.f2073t.getValue()).unregisterListener(this);
        t0().l0().getScanController().removeAlgorithmCallback();
        this.y.LJI(null);
    }

    public final void s0(AbstractC698790RMk abstractC698790RMk, IVEAlgorithmParam iVEAlgorithmParam) {
        VEBaseAlgorithmParam vEBaseAlgorithmParam;
        InterfaceC698560RLn interfaceC698560RLnX0 = x0();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add algo ");
        sb.append(abstractC698790RMk);
        sb.append(" to ve");
        interfaceC698560RLnX0.d("scan-core", StringBuilderCache.release(sb));
        if ((iVEAlgorithmParam instanceof VEBaseAlgorithmParam) && (vEBaseAlgorithmParam = (VEBaseAlgorithmParam) iVEAlgorithmParam) != null) {
            this.w.put(abstractC698790RMk, Integer.valueOf(t0().l0().getScanController().addAlgorithm(vEBaseAlgorithmParam)));
        }
    }

    public final void z0(final InterfaceC698940RMz interfaceC698940RMz, final boolean z) {
        InterfaceC698560RLn interfaceC698560RLnX0 = x0();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare ");
        sb.append(interfaceC698940RMz.LIZ());
        sb.append(", model ");
        sb.append(interfaceC698940RMz.LIZ().LIZ);
        sb.append(", needDownload ");
        sb.append(interfaceC698940RMz.LIZ().LIZIZ);
        interfaceC698560RLnX0.d("scan-core", StringBuilderCache.release(sb));
        final IVEAlgorithmParam iVEAlgorithmParamLIZIZ = interfaceC698940RMz.LIZIZ(Boolean.valueOf(SearchMultiQRCodeExp.INSTANCE.isOpen()));
        this.u.put(interfaceC698940RMz.LIZ(), iVEAlgorithmParamLIZIZ);
        if (interfaceC698940RMz.LIZ().LIZIZ) {
            if (interfaceC698940RMz.LIZ().LIZJ) {
                DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, interfaceC698940RMz.LIZ().LIZ, new FetchResourcesListener() { // from class: X.0RMj
                    @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                    public final void onSuccess() {
                        InterfaceC698560RLn interfaceC698560RLnX02 = this.LIZ.x0();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("available from net for ");
                        sb2.append(interfaceC698940RMz.LIZ());
                        interfaceC698560RLnX02.d("scan-core", StringBuilderCache.release(sb2));
                        if (z) {
                            AbstractC698790RMk abstractC698790RMkLIZ = interfaceC698940RMz.LIZ();
                            this.LIZ.v.put(abstractC698790RMkLIZ, iVEAlgorithmParamLIZIZ);
                            if (this.LIZ.j) {
                                ArrayList<AbstractC698790RMk> arrayList = this.LIZ.q;
                                if (arrayList != null && arrayList.contains(abstractC698790RMkLIZ)) {
                                    return;
                                }
                                this.LIZ.s0(interfaceC698940RMz.LIZ(), iVEAlgorithmParamLIZIZ);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                    public final void onFailed(Exception exc) {
                        InterfaceC698560RLn interfaceC698560RLnX02 = this.LIZ.x0();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("download res fail ");
                        sb2.append(interfaceC698940RMz.LIZ());
                        sb2.append(", error : ");
                        sb2.append(exc);
                        interfaceC698560RLnX02.e("scan-core", StringBuilderCache.release(sb2));
                    }
                });
                return;
            }
            InterfaceC698560RLn interfaceC698560RLnX02 = x0();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("available for ");
            sb2.append(interfaceC698940RMz.LIZ());
            interfaceC698560RLnX02.d("scan-core", StringBuilderCache.release(sb2));
            this.v.put(interfaceC698940RMz.LIZ(), iVEAlgorithmParamLIZIZ);
            DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, interfaceC698940RMz.LIZ().LIZ, new FetchResourcesListener() { // from class: X.0RNB
                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                public final void onFailed(Exception exc) {
                }

                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                public final void onSuccess() {
                }
            });
            return;
        }
        InterfaceC698560RLn interfaceC698560RLnX03 = x0();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("available for ");
        sb3.append(interfaceC698940RMz.LIZ());
        interfaceC698560RLnX03.d("scan-core", StringBuilderCache.release(sb3));
        this.v.put(interfaceC698940RMz.LIZ(), iVEAlgorithmParamLIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0137  */
    @Override // X.C0R17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cd0(java.lang.String r22, java.util.ArrayList<X.AbstractC698790RMk> r23) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C698770RMi.cd0(java.lang.String, java.util.ArrayList):void");
    }

    public C698770RMi(ObjectContainer diContainer, Function0 effectPlatformSupplier, TokenCert tokenCert, boolean z) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(effectPlatformSupplier, "effectPlatformSupplier");
        this.a = diContainer;
        this.b = effectPlatformSupplier;
        this.c = tokenCert;
        this.d = z;
        this.e = this;
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC684450QmG.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC692980R0b.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0RLL.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC698430RLa.class);
        this.l = C680170QfM.LIZ(diContainer, C0RLX.class);
        this.f2072m = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 606));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 607));
        this.f2073t = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 608));
        this.u = new HashMap<>();
        this.v = new HashMap<>();
        this.w = new HashMap<>();
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 605));
        C431470GpC<Boolean> c431470GpC = new C431470GpC<>();
        this.y = c431470GpC;
        this.z = c431470GpC;
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.A = c694510R5y;
        this.B = c694510R5y;
        C694510R5y<Unit> c694510R5y2 = new C694510R5y<>();
        this.C = c694510R5y2;
        this.D = c694510R5y2;
        C694510R5y<Unit> c694510R5y3 = new C694510R5y<>();
        this.E = c694510R5y3;
        this.F = c694510R5y3;
    }
}
