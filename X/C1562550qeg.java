package X;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.lynx.hybrid.LynxKitView;
import com.bytedance.lynx.hybrid.init.LynxConfig;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.lynx.tasm.common.LepusBuffer;
import com.lynx.tasm.fontface.FontFace;
import com.lynx.tasm.loader.LynxFontFaceLoader;
import com.lynx.tasm.utils.TypefaceUtils;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qeg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562550qeg {
    public static boolean LIZIZ;
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final ConcurrentHashMap<String, Typeface> LIZJ = new ConcurrentHashMap<>();

    public static void LIZ(LynxConfig lynxConfig) {
        if (lynxConfig.LJII) {
            LIZIZ = true;
            LIZ.compareAndSet(false, true);
            C595820NIj.LIZIZ("Lynx has been initialized at other place", null, null, 6);
            return;
        }
        if (!LIZIZ && !LIZ.compareAndSet(false, true)) {
            return;
        }
        try {
            LynxFontFaceLoader.setLoader(new LynxFontFaceLoader.Loader() { // from class: X.0qeK
                @Override // com.lynx.tasm.loader.LynxFontFaceLoader.Loader
                public final Typeface onLoadFontFace(LynxContext lynxContext, FontFace.TYPE type, String str) {
                    boolean z;
                    LynxView lynxView;
                    Response responseExecute;
                    HybridContext hybridContext;
                    boolean z2;
                    if (str != null && str.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        return null;
                    }
                    InterfaceC1563890qgq interfaceC1563890qgqLIZIZ = C1562430qeU.LIZIZ(null, null);
                    if (interfaceC1563890qgqLIZIZ instanceof IResourceService) {
                        TaskConfig taskConfig = new TaskConfig(0);
                        taskConfig.LJIILIIL = "sub_source";
                        ResourceInfo resourceInfoLoadSync = ((IResourceService) interfaceC1563890qgqLIZIZ).loadSync(str, taskConfig);
                        if (resourceInfoLoadSync != null) {
                            String filePath = resourceInfoLoadSync.getFilePath();
                            if (filePath != null && filePath.length() != 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                return null;
                            }
                            try {
                                String filePath2 = resourceInfoLoadSync.getFilePath();
                                if (filePath2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(new File(filePath2));
                                if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null) {
                                    C1562550qeg.LIZJ.put(str, typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile);
                                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("cache font for ");
                                    sb.append(str);
                                    C595820NIj.LIZ(LogLevel.I, StringBuilderCache.release(sb), "Lynx");
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ly.hy.LynxKit$setFontLoader$1", "onLoadFontFace", "java/lang/Exception", ProfileManager.VERSION);
                                InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("get font:{ ");
                                sb2.append(str);
                                sb2.append(" } error, msg = {");
                                sb2.append(e.getMessage());
                                sb2.append('}');
                                C595820NIj.LIZ(LogLevel.I, StringBuilderCache.release(sb2), "Lynx");
                            }
                        }
                    } else if (interfaceC1563890qgqLIZIZ instanceof C1562180qe5) {
                        RequestParams requestParams = new RequestParams(Scene.LYNX_FONT);
                        if (lynxContext != null) {
                            lynxView = lynxContext.getLynxView();
                        } else {
                            lynxView = null;
                        }
                        if (!(lynxView instanceof LynxKitView)) {
                            lynxView = null;
                        }
                        LynxKitView lynxKitView = (LynxKitView) lynxView;
                        if (lynxKitView != null && (hybridContext = lynxKitView.getHybridContext()) != null) {
                            requestParams.LIZIZ().put("rl_container_uuid", hybridContext.getContainerId());
                            C1562430qeU.LJ(requestParams, hybridContext);
                        }
                        String strLIZLLL = C1562430qeU.LIZLLL(str, requestParams);
                        boolean z3 = true;
                        if (!Intrinsics.areEqual(strLIZLLL, str)) {
                            requestParams.LIZIZ().put("resource_url", str);
                        }
                        C1562180qe5 c1562180qe5 = (C1562180qe5) interfaceC1563890qgqLIZIZ;
                        requestParams.LJIILLIIL = c1562180qe5.LIZJ;
                        RequestOperation requestOperationCreateSyncRequest = c1562180qe5.LIZ.createSyncRequest(strLIZLLL, requestParams);
                        if (requestOperationCreateSyncRequest != null && (responseExecute = requestOperationCreateSyncRequest.execute()) != null) {
                            String filePath3 = responseExecute.getFilePath();
                            if (filePath3 != null && filePath3.length() != 0) {
                                z3 = false;
                            }
                            if (z3) {
                                return null;
                            }
                            try {
                                String filePath4 = responseExecute.getFilePath();
                                if (filePath4 == null) {
                                    Intrinsics.throwNpe();
                                }
                                Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile2 = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(new File(filePath4));
                                if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile2 != null) {
                                    C1562550qeg.LIZJ.put(str, typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile2);
                                    InterfaceC595830NIk interfaceC595830NIk3 = C595820NIj.LIZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("cache font for ");
                                    sb3.append(str);
                                    C595820NIj.LIZ(LogLevel.I, StringBuilderCache.release(sb3), "Lynx");
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ly.hy.LynxKit$setFontLoader$1", "onLoadFontFace", "java/lang/Exception", ProfileManager.VERSION);
                                InterfaceC595830NIk interfaceC595830NIk4 = C595820NIj.LIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("get font:{ ");
                                sb4.append(str);
                                sb4.append(" } error, msg = {");
                                sb4.append(e2.getMessage());
                                sb4.append('}');
                                C595820NIj.LIZ(LogLevel.I, StringBuilderCache.release(sb4), "Lynx");
                            }
                        }
                    }
                    Typeface typeface = C1562550qeg.LIZJ.get(str);
                    if (typeface == null) {
                        if (!TextUtils.isEmpty(str) && type != FontFace.TYPE.LOCAL) {
                            if (str == null) {
                                Intrinsics.throwNpe();
                            }
                            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "base64,", 0, false, 6, (Object) null);
                            Typeface typefaceCreateFromBytes = null;
                            if (!StringsKt__StringsJVMKt.startsWith$default(str, "data:", false, 2, null) || iIndexOf$default == -1) {
                                return null;
                            }
                            String strSubstring = str.substring(iIndexOf$default + 7);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                            try {
                                typefaceCreateFromBytes = TypefaceUtils.createFromBytes(lynxContext, Base64.decode(strSubstring, 0));
                                return typefaceCreateFromBytes;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.ly.hy.LynxKit$setFontLoader$1", "loadFromBase64", "java/lang/Exception", ProfileManager.VERSION);
                                reportException(lynxContext, e3.getMessage());
                                return typefaceCreateFromBytes;
                            }
                        }
                        return null;
                    }
                    return typeface;
                }
            });
            TypefaceCache.addLazyProvider(new TypefaceCache.LazyProvider() { // from class: X.0qfQ
                @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.LazyProvider
                public final Typeface getTypeface(String str, int i) {
                    return TypefaceCache.getTypefaceFromAssets(C1562990qfO.LIZ().getAssets(), str, i, "font/");
                }
            });
            LepusBuffer.INSTANCE.setDebug(C1562990qfO.LIZ);
            C1562500qeb.LIZ(lynxConfig);
            LynxEnv lynxEnvInst = LynxEnv.inst();
            Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst, "LynxEnv.inst()");
            if (lynxEnvInst.isNativeLibraryLoaded()) {
                LIZIZ = true;
            } else {
                LIZ.set(false);
                throw new RuntimeException("Lynx so Init Failed");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.lyn129", "in", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ.set(false);
            C595820NIj.LIZJ(th, "LynxKit Init Failed", 4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
