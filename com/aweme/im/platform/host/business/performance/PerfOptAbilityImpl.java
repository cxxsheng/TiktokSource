package com.aweme.im.platform.host.business.performance;

import X.C0I2R;
import X.C1065710djK;
import X.C1238830iEY;
import X.C1259300ilZ;
import X.C1267820izJ;
import X.C1276810jDo;
import X.C1277010jE8;
import X.C16GM;
import X.C1760580vo5;
import X.C19929112rW;
import X.C20123413hl;
import X.C205113157s;
import X.C2065907wM;
import X.C2248171CsG;
import X.C2248191CsI;
import X.C2248201CsJ;
import X.C2319031FjG;
import X.C235300om;
import X.C3050010b;
import X.C554210Lhg;
import X.C674802dT;
import X.C800620VMb;
import X.C818850VxY;
import X.C887703Se;
import X.C997103oM;
import X.InterfaceC1866480yYt;
import X.InterfaceC20123613hn;
import X.InterfaceC2248221CsL;
import Y.AConsumerS135S0100000_48;
import android.os.Debug;
import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.apimetric.WindowCallback;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.ugc.aweme.ab.IMMessageModelTimeOut;
import com.ss.android.ugc.aweme.ab.ImPushEnterRemovePreloadExp;
import com.ss.android.ugc.aweme.classpreload.TriggerEvent;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeSearchDegradeAB;
import com.ss.android.ugc.aweme.experiment.ABGsonParcelOptAB;
import com.ss.android.ugc.aweme.experiment.App32BitPreloadOpt;
import com.ss.android.ugc.aweme.experiment.AppLogOptAB;
import com.ss.android.ugc.aweme.experiment.IMColdLaunchExperiment;
import com.ss.android.ugc.aweme.experiment.JsonAggregationOptAB;
import com.ss.android.ugc.aweme.experiment.NPreCreateV2AB;
import com.ss.android.ugc.aweme.experiment.RedPointOptExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.launch.IMInitOptManager;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.memory.MemoryStateRig;
import com.ss.android.ugc.aweme.notification.view.NotificationRecyclerView;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.aweme.text.TextSpanOpt;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.im.performer.ImReportUseJarvisExperiment;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PerfOptAbilityImpl implements InterfaceC1866480yYt {
    public static final PerfOptAbilityImpl LIZ = new PerfOptAbilityImpl();

    @Override // X.InterfaceC1866480yYt
    public final void LJI() {
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJIJJLI() {
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJIFFI() {
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJIJIL() {
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJIZ() {
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJJIL() {
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJJJ() {
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJJJL() {
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJIIIIZZ() {
        return C674802dT.LIZ;
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJJJI() {
        return C554210Lhg.LIZ;
    }

    @Override // X.InterfaceC1866480yYt
    public final void LIZJ() {
        C1065710djK.LIZ.LJIIIZ("message");
    }

    @Override // X.InterfaceC1866480yYt
    public final void LIZLLL() {
        C1065710djK.LIZ.LJII("message");
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJ() {
        return NPreCreateV2AB.LJ();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJIIJ() {
        return RedPointOptExperiment.LIZ();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJIILJJIL() {
        return TextSpanOpt.LIZ();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJIJI() {
        return IMColdLaunchExperiment.INSTANCE.getPrivateInnerPushDefaultValue();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJIJJ() {
        return JsonAggregationOptAB.LIZ();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJIL() {
        return App32BitPreloadOpt.LIZ();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJJ() {
        return IMColdLaunchExperiment.INSTANCE.getGroupInnerPushDefaultValue();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJJI() {
        boolean z = C3050010b.LIZ;
        return C3050010b.LIZ;
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJJIIZI() {
        return IMColdLaunchExperiment.INSTANCE.getInnerPushDefaultValue();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJJIL() {
        return C235300om.LIZ();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJJJ() {
        return ABGsonParcelOptAB.LIZ();
    }

    @Override // X.InterfaceC1866480yYt
    public final InterfaceC20123613hn LJJJJLL() {
        return C20123413hl.LJ("chat");
    }

    @Override // X.InterfaceC1866480yYt
    public final C1238830iEY LJIIZILJ() {
        Intrinsics.checkNotNullParameter(IMInitOptManager.LIZ, "<this>");
        return new C1238830iEY();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJJIII() {
        AppLogOptAB.LIZJ.getClass();
        return AppLogOptAB.LJI();
    }

    @Override // X.InterfaceC1866480yYt
    public final C2248171CsG LJJIJIIJI() {
        Intrinsics.checkNotNullParameter(C1276810jDo.LIZ, "<this>");
        return new C2248171CsG();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJJIJIIJIL() {
        Lazy lazy = ImPushEnterRemovePreloadExp.LIZ;
        return ((Boolean) ImPushEnterRemovePreloadExp.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1866480yYt
    public final long LJJJJZI() {
        Lazy lazy = IMMessageModelTimeOut.LIZ;
        return ((Number) IMMessageModelTimeOut.LIZ.getValue()).longValue();
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJJJJI() {
        if (C2319031FjG.LJ()) {
            return true;
        }
        return ABManager.getInstance().getBooleanValue(true, "red_point_lazy_init", 31744, false);
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJJJLI() {
        if (!Lego.INSTANCE.isBootFinish()) {
            C997103oM.LIZ.LIZIZ("im_pre_task_execute", 1);
        }
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJIJ(boolean z) {
        IMColdLaunchExperiment.INSTANCE.saveGroupInnerPushValue(z);
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJIIJ(boolean z) {
        IMColdLaunchExperiment.INSTANCE.savePrivateInnerPushValue(z);
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJJJJL(boolean z) {
        IMColdLaunchExperiment.INSTANCE.saveInnerPushValue(z);
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJII(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        RedPointOptExperiment.LIZIZ(runnable);
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJIILIIL(NotificationRecyclerView notificationRecyclerView) {
        FpsMonitorFactory.Companion.create("general_notice_list").startRecyclerView(notificationRecyclerView);
    }

    @Override // X.InterfaceC1866480yYt
    public final boolean LJJJJJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return AwemeSearchDegradeAB.LIZ(key);
    }

    @Override // X.InterfaceC1866480yYt
    public final C2248191CsI LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        FpsMonitorFactory.Companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(type);
        if (fpsMonitorLIZ != null) {
            return new C2248191CsI(fpsMonitorLIZ);
        }
        return null;
    }

    @Override // X.InterfaceC1866480yYt
    public final C2248191CsI LJJII(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(type);
        Intrinsics.checkNotNullParameter(fpsMonitorCreate, "<this>");
        return new C2248191CsI(fpsMonitorCreate);
    }

    @Override // X.InterfaceC1866480yYt
    public final C16GM LJJIJLIJ(int i) {
        if (ImReportUseJarvisExperiment.LIZ()) {
            return new C16GM(new C1259300ilZ(i));
        }
        return null;
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJJJIZL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ClassList classListFindClassList = SnapBoost.findClassList(name);
        Intrinsics.checkNotNullExpressionValue(classListFindClassList, "findClassList(...)");
        C0I2R.LIZIZ(classListFindClassList);
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJFF(C205113157s action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (NunkiOptAB.LIZ()) {
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                if (!C800620VMb.LIZ()) {
                    action.invoke();
                    return;
                } else {
                    C1277010jE8.LIZLLL(action, new ALambdaS209S1100000_33("enable_tab_redpoint_degrade", action, 0));
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nunki is not working!!!hasInit:");
            sb.append(nunki.LJII);
            NunkiLog.LIZIZ(StringBuilderCache.release(sb));
            action.invoke();
            return;
        }
        long jLIZ = C2065907wM.LIZ("enable_tab_redpoint_degrade");
        if (jLIZ > 0) {
            BizDegradeStrategy.LIZIZ(jLIZ, "enable_tab_redpoint_degrade", action);
        } else {
            BizDegradeStrategy.LIZJ("enable_tab_redpoint_degrade", action);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00af  */
    @Override // X.InterfaceC1866480yYt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJZ(android.content.Context r19) {
        /*
            r18 = this;
            java.lang.String r0 = "context"
            r14 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "audio"
            java.lang.Object r0 = r14.getSystemService(r0)
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            r3 = 2
            android.media.AudioDeviceInfo[] r7 = r0.getDevices(r3)
            r2 = 1
            r8 = 0
            if (r7 == 0) goto L31
            int r6 = r7.length
            r5 = 0
        L1a:
            if (r5 >= r6) goto L31
            r4 = r7[r5]
            int r1 = r4.getType()
            r0 = 3
            if (r1 == r0) goto L2f
            int r1 = r4.getType()
            r0 = 4
            if (r1 == r0) goto L2f
            int r5 = r5 + 1
            goto L1a
        L2f:
            r9 = 1
            goto L32
        L31:
            r9 = 0
        L32:
            android.bluetooth.BluetoothAdapter r4 = android.bluetooth.BluetoothAdapter.getDefaultAdapter()
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            if (r1 < r0) goto La6
            r1 = 102608(0x190d0, float:1.43784E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r14)
            java.lang.String r5 = "android.permission.BLUETOOTH_CONNECT"
            if (r0 != 0) goto La1
            java.lang.Object[] r15 = new java.lang.Object[r2]
            r15[r8] = r5
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r14, r15)
            if (r0 != 0) goto La1
            com.bytedance.helios.statichook.api.HeliosApiHook r10 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r10.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r7 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r7.<init>(r8, r0)
            r6 = 167870597(0xa018085, float:6.235296E-33)
            java.lang.String r1 = java.lang.String.valueOf(r6)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r7.proxyCallerToken = r0
            r7.setHashTokenValue(r6)
            r7.psm = r8
            r11 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r12 = "android/content/Context"
            java.lang.String r13 = "checkSelfPermission"
            java.lang.String r16 = "int"
            r17 = r7
            com.bytedance.helios.statichook.api.Result r1 = r10.preInvoke(r11, r12, r13, r14, r15, r16, r17)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto La1
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L90:
            if (r0 != 0) goto Laf
            if (r4 == 0) goto Laf
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(r4, r2)
            if (r3 != r0) goto Laf
        L9a:
            r0 = 1
        L9b:
            if (r9 != 0) goto La0
            if (r0 != 0) goto La0
            r2 = 0
        La0:
            return r2
        La1:
            int r0 = r14.checkSelfPermission(r5)
            goto L90
        La6:
            if (r4 == 0) goto Laf
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(r4, r2)
            if (r3 != r0) goto Laf
            goto L9a
        Laf:
            r0 = 0
            goto L9b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aweme.im.platform.host.business.performance.PerfOptAbilityImpl.LJJJJZ(android.content.Context):boolean");
    }

    @Override // X.InterfaceC1866480yYt
    public final C1760580vo5 LJIILLIIL(String str, String str2) {
        PortraitCenterService.LJIIJ.getClass();
        return C19929112rW.LIZ().LJFF(PortraitType.USER, str, str2, null);
    }

    @Override // X.InterfaceC1866480yYt
    public final long LJJIIJZLJL(int i, Debug.MemoryInfo memInfo) {
        Intrinsics.checkNotNullParameter(memInfo, "memInfo");
        Long lLIZIZ = MemoryStateRig.LIZIZ(i, memInfo, null);
        if (lLIZIZ != null) {
            return lLIZIZ.longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJIIZ(String sceneTag, boolean z) {
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        if (z) {
            MemoryStateRig.LJII = sceneTag;
        } else {
            if (!MemoryStateRig.LJII.equals(sceneTag)) {
                return;
            }
            MemoryStateRig.LJII = "";
        }
    }

    @Override // X.InterfaceC1866480yYt
    public final WindowCallback LJJJLIIL(Window.Callback callback, final Function1 cb) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(cb, "cb");
        WindowCallback windowCallback = new WindowCallback(callback);
        windowCallback.b = new Function1<Boolean, Unit>() { // from class: com.aweme.im.platform.host.business.performance.PerfOptAbilityImpl$getWindowCallback$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                cb.invoke(Boolean.valueOf(zBooleanValue));
                IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addWindowCallback onWindowFocusChanged ");
                sb.append(zBooleanValue);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return Unit.INSTANCE;
            }
        };
        return windowCallback;
    }

    @Override // X.InterfaceC1866480yYt
    public final Disposable LJIIIZ(Function1<? super String, Unit> onNext, final Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Intrinsics.checkNotNullParameter(onError, "onError");
        PublishSubject<TriggerEvent> publishSubject = C1267820izJ.LIZ;
        PublishSubject<TriggerEvent> publishSubject2 = C1267820izJ.LIZ;
        if (publishSubject2 != null) {
            return publishSubject2.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS911S0100000_27(onNext, (Function1<? super String, Unit>) 0), 0), new AConsumerS135S0100000_48((Function1) new Function1<Throwable, Unit>() { // from class: com.aweme.im.platform.host.business.performance.PerfOptAbilityImpl$observePreloadTriggerEvent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    Function1<Throwable, Unit> function1 = onError;
                    Intrinsics.checkNotNull(th2);
                    function1.invoke(th2);
                    return Unit.INSTANCE;
                }
            }, 0));
        }
        return null;
    }

    @Override // X.InterfaceC1866480yYt
    public final C2248201CsJ LJJIJL(RecyclerView recyclerView, InterfaceC2248221CsL listener, String scene) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new C2248201CsJ(recyclerView, listener, scene);
    }

    @Override // X.InterfaceC1866480yYt
    public final Object LIZIZ(boolean z, Class abClazz, Class valueClazz, Object obj) {
        Intrinsics.checkNotNullParameter(abClazz, "abClazz");
        Intrinsics.checkNotNullParameter(valueClazz, "valueClazz");
        IABParcelWrapperService.LIZ.getClass();
        return C887703Se.LIZ().LIZIZ(z, abClazz, valueClazz, obj);
    }

    @Override // X.InterfaceC1866480yYt
    public final void LJJIJ(Class abClazz, Class valueClazz, Object obj, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(abClazz, "abClazz");
        Intrinsics.checkNotNullParameter(valueClazz, "valueClazz");
        IABParcelWrapperService.LIZ.getClass();
        C887703Se.LIZ().LIZJ(abClazz, valueClazz, obj, z);
    }
}
