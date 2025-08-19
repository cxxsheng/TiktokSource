package X;

import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.scanner.IScanController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.teen.smartscan.NoResultStage;
import com.ss.android.ugc.aweme.teen.smartscan.view.TeenSmartScanGuideView;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.algorithm.VEBachQRCodeParam;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEScanResult;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0RMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698860RMr extends LogicComponent<InterfaceC688210QsK> implements InterfaceC688210QsK, InterfaceC680210QfQ {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f2074t;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public int i;
    public boolean j;
    public boolean k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2075m;
    public final C698860RMr n;
    public final C694510R5y<Unit> o;
    public final C694510R5y<Unit> p;
    public final C694510R5y<NoResultStage> q;
    public final C694510R5y<List<C698610RLs>> r;
    public int s;

    @Override // X.InterfaceC688210QsK
    public final C694510R5y O60() {
        return this.p;
    }

    @Override // X.InterfaceC688210QsK
    public final C694510R5y Ya1() {
        return this.o;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.n;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC688210QsK
    public final C694510R5y l61() {
        return this.q;
    }

    @Override // X.InterfaceC688210QsK
    public final C694510R5y mt0() {
        return this.r;
    }

    public final IScanController s0() {
        return (IScanController) this.f.getValue();
    }

    public final C0RNI t0() {
        return (C0RNI) this.f2075m.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        String str;
        super.onPause();
        if (t0().f) {
            str = "click_exit_button";
        } else {
            str = "enter_background";
        }
        u0(this.i, str, null, false);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C698860RMr.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C698860RMr.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        f2074t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC688210QsK
    public final void hide() {
        TeenSmartScanGuideView teenSmartScanGuideView = null;
        u0(this.i, "select_shoot_subpage", null, false);
        C0RNI c0rniT0 = t0();
        c0rniT0.b = false;
        TeenSmartScanGuideView teenSmartScanGuideView2 = c0rniT0.l;
        if (teenSmartScanGuideView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanGuideView");
        } else {
            teenSmartScanGuideView = teenSmartScanGuideView2;
        }
        TimonTransmit.android_view_View_removeCallbacks(teenSmartScanGuideView, c0rniT0.f2076m);
        if (this.b.isAdded(t0())) {
            this.b.remove(t0());
        }
    }

    @Override // X.InterfaceC688210QsK
    public final void startScan() {
        if (this.l) {
            C0RNJ.LIZ(0, 0, "auto", "fail", "");
            return;
        }
        this.i = 0;
        this.l = true;
        this.o.LJFF(Unit.INSTANCE);
        if (this.j) {
            this.k = true;
            this.s = s0().addAlgorithm((VEBaseAlgorithmParam) this.g.getValue());
        }
        s0().setAlgorithmCallback(new IScanController.VEScanAlgorithmCallback() { // from class: X.0RM4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.asve.scanner.IScanController.VEScanAlgorithmCallback
            public final void onResult(List<? extends VEScanResult> list) {
                C698610RLs c698610RLs;
                Boolean boolValueOf;
                String str;
                String str2;
                Float fValueOf;
                C698860RMr c698860RMr = this.LIZ;
                c698860RMr.i++;
                ((List) c698860RMr.h.getValue()).clear();
                if (list != null) {
                    C698860RMr c698860RMr2 = this.LIZ;
                    for (VEScanResult vEScanResult : list) {
                        if (vEScanResult.getRetCode() == 0) {
                            if (vEScanResult instanceof C698610RLs) {
                                c698610RLs = (C698610RLs) vEScanResult;
                            } else {
                                c698610RLs = null;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("isValid: ");
                            if (c698610RLs != null) {
                                boolValueOf = Boolean.valueOf(c698610RLs.LJIIJ);
                            } else {
                                boolValueOf = null;
                            }
                            sb.append(boolValueOf);
                            sb.append(" lable: ");
                            if (c698610RLs != null) {
                                str = c698610RLs.LJ;
                            } else {
                                str = null;
                            }
                            sb.append(str);
                            sb.append(" wikiId:");
                            if (c698610RLs != null) {
                                str2 = c698610RLs.LIZLLL;
                            } else {
                                str2 = null;
                            }
                            sb.append(str2);
                            sb.append(" prob:");
                            if (c698610RLs != null) {
                                fValueOf = Float.valueOf(c698610RLs.LJFF);
                            } else {
                                fValueOf = null;
                            }
                            sb.append(fValueOf);
                            CreativeMonitorExperiment.LIZIZ(4, "TeenSmartScanComponent", StringBuilderCache.release(sb));
                            if (c698610RLs != null && c698610RLs.LJIIJ && !TextUtils.isEmpty(c698610RLs.LIZLLL)) {
                                ((List) c698860RMr2.h.getValue()).add(c698610RLs);
                            }
                        }
                    }
                }
                if (((List) this.LIZ.h.getValue()).isEmpty()) {
                    C698860RMr c698860RMr3 = this.LIZ;
                    if (c698860RMr3.i < 100) {
                        c698860RMr3.q.LJFF(NoResultStage.BEFORE_LAST_TIME);
                        return;
                    } else {
                        c698860RMr3.q.LJFF(NoResultStage.LAST_TIME);
                        c698860RMr3.u0(c698860RMr3.i, "auto", null, false);
                        return;
                    }
                }
                C698860RMr c698860RMr4 = this.LIZ;
                c698860RMr4.u0(c698860RMr4.i, "auto", (List) c698860RMr4.h.getValue(), true);
                c698860RMr4.r.LJFF(c698860RMr4.h.getValue());
            }
        });
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, new String[]{"tt_object_detection_smart_scan", "nh_packed_js_tracking"}, new FetchResourcesListener() { // from class: X.0RMs
            @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
            public final void onSuccess() {
                CreativeMonitorExperiment.LIZIZ(4, "TeenSmartScanComponent", "available from net");
                C698860RMr c698860RMr = this.LIZ;
                c698860RMr.j = true;
                if (c698860RMr.l) {
                    C698860RMr c698860RMr2 = this.LIZ;
                    if (!c698860RMr2.k) {
                        c698860RMr2.s = c698860RMr2.s0().addAlgorithm((VEBaseAlgorithmParam) this.LIZ.g.getValue());
                    }
                }
            }

            @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
            public final void onFailed(Exception exc) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download res fail, error : ");
                sb.append(exc);
                CreativeMonitorExperiment.LIZIZ(4, "TeenSmartScanComponent", StringBuilderCache.release(sb));
            }
        });
        IScanController iScanControllerS0 = s0();
        C698850RMq c698850RMq = new C698850RMq();
        c698850RMq.LIZ.LIZ = true;
        VESize vESize = new VESize(C423810Gcq.LIZ(248.0d), C423810Gcq.LIZ(248.0d));
        C698840RMp c698840RMp = c698850RMq.LIZ;
        c698840RMp.LIZIZ = vESize;
        VEBachQRCodeParam.Builder builder = new VEBachQRCodeParam.Builder();
        builder.LIZ.LIZLLL = true;
        int iLIZ = C423810Gcq.LIZ(248.0d);
        int iLIZ2 = C423810Gcq.LIZ(248.0d);
        VEBachQRCodeParam vEBachQRCodeParam = builder.LIZ;
        vEBachQRCodeParam.getClass();
        vEBachQRCodeParam.LJ = new VESize(iLIZ, iLIZ2);
        VEBachQRCodeParam vEBachQRCodeParamBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEBachQRCodeParamBuild, "build(...)");
        iScanControllerS0.initScanAlgorithm(c698840RMp, vEBachQRCodeParamBuild);
    }

    @Override // X.InterfaceC688210QsK
    public final void show() throws Resources.NotFoundException {
        if (!this.b.isAdded(t0())) {
            this.b.add(this.c, t0(), "SmartScanScene");
        }
        if (!this.b.isShowing(t0())) {
            this.b.show(t0());
        }
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = f2074t;
        if (((C0R1H) c680150QfK.getValue(this, kPropertyArr[0])).isCameraFacingFront()) {
            C0R1H c0r1h = (C0R1H) this.d.getValue(this, kPropertyArr[0]);
            C685620Qo9 c685620Qo9LIZIZ = C685620Qo9.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(c685620Qo9LIZIZ, "toRear(...)");
            c0r1h.Db1(c685620Qo9LIZIZ, C1496380ovx.LIZ("bpea-camera_tools_smart_scan_switch_to_back"), null);
        }
        if (((InterfaceC688630Qt0) this.e.getValue(this, kPropertyArr[1])).De().LIZ() != null) {
            ((IStickerModule) this.e.getValue(this, kPropertyArr[1])).z().LJFF(C708970Rki.LIZ(RequestSource.UI_CLICK, null, null, 6));
        }
    }

    public C698860RMr(ObjectContainer diContainer, AbstractC2274651Dts parent) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = diContainer;
        this.b = parent;
        this.c = R.id.vok;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC688630Qt0.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 933));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(743));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(744));
        this.f2075m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 934));
        this.n = this;
        this.o = new C694510R5y<>();
        this.p = new C694510R5y<>();
        this.q = new C694510R5y<>();
        this.r = new C694510R5y<>();
        this.s = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a A[PHI: r3
      0x005a: PHI (r3v1 int) = (r3v0 int), (r3v3 int) binds: [B:6:0x002e, B:8:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0(int r14, java.lang.String r15, java.util.List r16, boolean r17) {
        /*
            r13 = this;
            java.lang.String r0 = "endMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            boolean r0 = r13.l
            if (r0 != 0) goto La
            return
        La:
            com.ss.android.ugc.asve.scanner.IScanController r0 = r13.s0()
            r0.removeAlgorithmCallback()
            com.ss.android.ugc.asve.scanner.IScanController r2 = r13.s0()
            kotlin.Lazy r0 = r13.g
            java.lang.Object r1 = r0.getValue()
            com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam r1 = (com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam) r1
            int r0 = r13.s
            r2.removeAlgorithm(r1, r0)
            r3 = 0
            r13.k = r3
            r13.l = r3
            X.0R5y<kotlin.Unit> r1 = r13.p
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.LJFF(r0)
            if (r16 == 0) goto L5a
            int r3 = r16.size()
            boolean r0 = r16.isEmpty()
            if (r0 != 0) goto L5a
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r16.iterator()
        L43:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r2.next()
            X.0RLs r0 = (X.C698610RLs) r0
            java.lang.String r1 = r0.LIZLLL
            java.lang.String r0 = "getWikiId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.add(r1)
            goto L43
        L5a:
            java.lang.String r1 = ""
            goto L6b
        L5d:
            java.lang.String r5 = ","
            r6 = 0
            r8 = 0
            r11 = 62
            r7 = r6
            r9 = r6
            r10 = r6
            r12 = r6
            java.lang.String r1 = kotlin.collections.CollectionsKt.joinToString$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L6b:
            if (r17 == 0) goto L73
            java.lang.String r0 = "success"
        L6f:
            X.C0RNJ.LIZ(r14, r3, r15, r0, r1)
            return
        L73:
            java.lang.String r0 = "fail"
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C698860RMr.u0(int, java.lang.String, java.util.List, boolean):void");
    }
}
