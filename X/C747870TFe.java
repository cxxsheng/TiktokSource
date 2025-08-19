package X;

import Y.AObjectS284S0100000_13;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.perf.EditKitPackEditorReportFixCrash;
import com.ss.android.ugc.aweme.tools.infini.perf.InfiniPackEditorReportComponent$report$1;
import com.ss.android.ugc.aweme.tools.infini.perf.InfiniPackEditorReportConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0TFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747870TFe extends LogicComponent<InterfaceC747890TFg> implements InterfaceC747890TFg, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final C747880TFf h;
    public static final /* synthetic */ KProperty<Object>[] i;
    public static final Map<String, C747920TFj> j;
    public final ObjectContainer a;
    public final C747870TFe b;
    public final String c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C747910TFi g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, i[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        j.clear();
        ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 744);
        aLambdaS849S0100000_18.invoke();
        ((InfiniWindowsPreviewApi) this.d.getValue(this, i[0])).Ph().observe(this, new AObjectS284S0100000_13(aLambdaS849S0100000_18, 2));
        s0("onCreate");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0TFf] */
    static {
        Map<String, C747920TFj> mapSynchronizedMap;
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C747870TFe.class, "preview", "getPreview()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C747870TFe.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C747870TFe.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        h = new Object() { // from class: X.0TFf
        };
        if (((Boolean) EditKitPackEditorReportFixCrash.LIZ.getValue()).booleanValue()) {
            mapSynchronizedMap = new ConcurrentHashMap<>();
        } else {
            mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        }
        j = mapSynchronizedMap;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        try {
            Iterator<InterfaceC741680SwN> it = ((InterfaceC756950Tfu) this.e.getValue(this, i[1])).LJJIJLIJ().iterator();
            while (it.hasNext()) {
                it.next().getEditor().LJIILL().LIZLLL(this.g);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.per1.InfiniPackEditorReportComponent", "unRegisterOperationListener", "java/lang/Throwable", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            s0(stackTraceString);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InfiniPackEditorReportComponent_onDestroy");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0TFh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C747870TFe c747870TFe = this.a;
                c747870TFe.getClass();
                if (InfiniPackEditorReportConfig.LIZ().LIZIZ()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, C747920TFj> entry : C747870TFe.j.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniPackEditorReportComponent$report$1(c747870TFe, linkedHashMap, null), 3, null);
                }
            }
        }, 5000L);
        s0("onDestroy");
    }

    public final void s0(String str) {
        ToolsLogger.LIZ.LJII(C761940Tnx.LIZIZ, "PackEditorReport", str);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0TFi] */
    public C747870TFe(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "InfiniPackEditorReportComponent";
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = new C0SR8() { // from class: X.0TFi
            public final Map<BaseOperation, Long> LIZ = new LinkedHashMap();

            @Override // X.C0SR8
            public final void LIZIZ(PackEditor editor, INLEEditor subEditor, BaseOperation operation) {
                Intrinsics.checkNotNullParameter(editor, "editor");
                Intrinsics.checkNotNullParameter(subEditor, "subEditor");
                Intrinsics.checkNotNullParameter(operation, "operation");
                if (!editor.LJIILLIIL().LJFF) {
                    this.LIZ.put(operation, Long.valueOf(System.currentTimeMillis()));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
            @Override // X.C0SR8
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor r23, com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor r24, com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation r25) {
                /*
                    Method dump skipped, instructions count: 365
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C747910TFi.LIZ(com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor, com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor, com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation):void");
            }
        };
    }
}
