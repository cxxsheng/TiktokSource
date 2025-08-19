package X;

import android.app.Application;
import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.XResourceTemplateProvider;
import com.bytedance.lynx.hybrid.init.LynxConfig;
import com.bytedance.lynx.hybrid.resource.DefaultLynxRequestProvider;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.lynx.devtoolwrapper.LynxDevtoolGlobalHelper;
import com.lynx.tasm.ClassWarmer;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.BehaviorBundle;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.lynx.tasm.ui.image.FrescoBackgroundImageLoader;
import com.lynx.tasm.ui.image.LynxImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0qeb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562500qeb {
    public static void LIZ(final LynxConfig lynxConfig) {
        ClassWarmer.warmClass();
        INativeLibraryLoader iNativeLibraryLoader = lynxConfig.LIZJ;
        if (iNativeLibraryLoader == null) {
            iNativeLibraryLoader = new INativeLibraryLoader() { // from class: X.0qe0
                @Override // com.lynx.tasm.INativeLibraryLoader
                public final void loadLibrary(String str) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ly.hy.LynxKitEnv$init$_libraryLoader$1", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                        String message = th.getMessage();
                        if (message != null) {
                            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                            C595820NIj.LIZ(LogLevel.E, message, "LynxKitEnv");
                        }
                    }
                }
            };
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        LynxEnv lynxEnvInst = LynxEnv.inst();
        try {
            booleanRef.element = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.lyn58", "in", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new AndroidRuntimeException("Fresco Not Found, Image will not work normally"));
        }
        if (booleanRef.element) {
            if (!Fresco.hasBeenInitialized()) {
                Fresco.initialize(C1562990qfO.LIZ());
            }
            lynxEnvInst.setBackgroundImageLoader(new FrescoBackgroundImageLoader());
        }
        BehaviorBundle behaviorBundle = new BehaviorBundle() { // from class: X.0qfN
            @Override // com.lynx.tasm.behavior.BehaviorBundle
            public final List create() {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(lynxConfig.LJ);
                if (booleanRef.element) {
                    arrayList.addAll(LynxImage.imageBehaviorBundle().create());
                }
                return arrayList;
            }
        };
        LynxEnv lynxEnvInst2 = LynxEnv.inst();
        Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst2, "LynxEnv.inst()");
        lynxEnvInst2.setResProvider(new DefaultLynxRequestProvider());
        LynxEnv lynxEnvInst3 = LynxEnv.inst();
        Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst3, "LynxEnv.inst()");
        lynxEnvInst3.setCheckPropsSetter(lynxConfig.LIZ);
        LynxEnv lynxEnvInst4 = LynxEnv.inst();
        Application applicationLIZ = C1562990qfO.LIZ();
        AbsTemplateProvider xResourceTemplateProvider = lynxConfig.LIZLLL;
        if (xResourceTemplateProvider == null) {
            xResourceTemplateProvider = new XResourceTemplateProvider();
        }
        lynxEnvInst4.init(applicationLIZ, iNativeLibraryLoader, xResourceTemplateProvider, behaviorBundle, null);
        LynxEnv lynxEnvInst5 = LynxEnv.inst();
        Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst5, "LynxEnv.inst()");
        if (lynxEnvInst5.isNativeLibraryLoaded()) {
            LLog.initALog(C1562070qdu.LIZ);
            LLog.addLoggingDelegate(new C1562070qdu());
        }
        Iterator<T> it = lynxConfig.LJFF.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            LynxEnv.inst().registerModule((String) entry.getKey(), ((C1563380qg1) entry.getValue()).LIZ, ((C1563380qg1) entry.getValue()).LIZIZ);
        }
        Function1<LynxEnv, Unit> function1 = lynxConfig.LJI;
        LynxEnv lynxEnvInst6 = LynxEnv.inst();
        Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst6, "LynxEnv.inst()");
        function1.invoke(lynxEnvInst6);
        if (!C1562990qfO.LIZ) {
            LynxEnv.inst().enableRedBox(false);
            LynxEnv.inst().enableLynxDebug(false);
            return;
        }
        LynxEnv.inst().enableLynxDebug(true);
        LynxEnv.inst().enableRedBox(true);
        List<InterfaceC1563740qgb> list = lynxConfig.LIZIZ;
        if (list.size() <= 0) {
            return;
        }
        LynxEnv.inst().enableLynxDebug(true);
        LynxEnv.inst().enableDevtool(true);
        LynxDevtoolGlobalHelper.getInstance().registerCardListener(C1563190qfi.LIZIZ);
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            ((ArrayList) C1563190qfi.LIZ).add(it2.next());
        }
    }
}
