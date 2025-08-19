package com.bytedance.android.bcm.impl.config;

import X.C2303011EyW;
import X.C2303021EyX;
import X.C2304051F0m;
import X.InterfaceC1532090prY;
import X.InterfaceC2302981EyT;
import com.bytedance.android.bcm.api.BcmHostDependManager;
import com.bytedance.android.bcm.impl.config.BcmConfig;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.tool.BtmDebugTool;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BcmConfig {
    public static C2303021EyX LIZ = new C2303021EyX();
    public static final AtomicInteger LIZIZ = new AtomicInteger(0);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(9));

    public static void LIZ() {
        if (LIZIZ.get() == 0) {
            LIZIZ();
        }
    }

    public static void LIZJ() {
        C2304051F0m c2304051F0m = (C2304051F0m) LIZJ.getValue();
        if (c2304051F0m != null) {
            BtmSetting.LIZLLL.getClass();
            Gson gsonLIZ = BtmSetting.LIZ();
            LIZ();
            c2304051F0m.LIZJ("BcmConfig", GsonProtectorUtils.toJson(gsonLIZ, LIZ));
        }
    }

    public static void LIZIZ() {
        String strLIZIZ;
        Object objOpt;
        JSONObject jSONObject;
        AtomicInteger atomicInteger = LIZIZ;
        if (atomicInteger.compareAndSet(0, 1)) {
            ALogger aLogger = ALogger.INSTANCE;
            aLogger.bcm("BcmConfig", false, AFLambdaS348S0000000_50.get$arr$(10));
            try {
                BtmSetting.LIZLLL.getClass();
                Gson gsonLIZ = BtmSetting.LIZ();
                C2304051F0m c2304051F0m = (C2304051F0m) LIZJ.getValue();
                Object obj = null;
                if (c2304051F0m != null) {
                    strLIZIZ = c2304051F0m.LIZIZ("BcmConfig", "");
                } else {
                    strLIZIZ = null;
                }
                C2303021EyX c2303021EyX = (C2303021EyX) gsonLIZ.fromJson(strLIZIZ, C2303021EyX.class);
                if (c2303021EyX == null) {
                    c2303021EyX = new C2303021EyX();
                    BcmHostDependManager bcmHostDependManager = BcmHostDependManager.LJ;
                    bcmHostDependManager.getClass();
                    InterfaceC2302981EyT interfaceC2302981EyT = (InterfaceC2302981EyT) BcmHostDependManager.LIZJ.getValue(bcmHostDependManager, BcmHostDependManager.LIZ[1]);
                    if (interfaceC2302981EyT != null && (jSONObject = interfaceC2302981EyT.getDefault()) != null) {
                        objOpt = jSONObject.opt("bcm_in_chain");
                    } else {
                        objOpt = null;
                    }
                    if (objOpt instanceof List) {
                        obj = objOpt;
                    }
                    List<String> list = (List) obj;
                    if (list != null) {
                        c2303021EyX.LIZLLL(list);
                    }
                    aLogger.bcm("BcmConfig", false, AFLambdaS348S0000000_50.get$arr$(11));
                }
                LIZ = c2303021EyX;
                BtmDebugTool.INSTANCE.initBcmConfigAbility(new C2303011EyW());
                aLogger.bcm("BcmConfig", false, AFLambdaS348S0000000_50.get$arr$(12));
                atomicInteger.set(2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bc.im.con1.BcmConfig", "loadFromCache", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.INSTANCE.bcm("BcmConfig", false, new ALambdaS833S0100000_2(th, 1));
            }
            BcmHostDependManager bcmHostDependManager2 = BcmHostDependManager.LJ;
            bcmHostDependManager2.getClass();
            InterfaceC2302981EyT interfaceC2302981EyT2 = (InterfaceC2302981EyT) BcmHostDependManager.LIZJ.getValue(bcmHostDependManager2, BcmHostDependManager.LIZ[1]);
            if (interfaceC2302981EyT2 != null) {
                interfaceC2302981EyT2.LIZIZ(new InterfaceC1532090prY() { // from class: com.bytedance.android.bcm.impl.config.BcmConfig$fetchBcmConfig$2
                    @Override // X.InterfaceC1532090prY
                    public final void LIZ(final InputStream inputStream) {
                        ALogger.INSTANCE.bcm("BcmConfig", false, new ALambdaS841S0100000_10(inputStream, 7));
                        if (inputStream != null) {
                            BtmSDK.INSTANCE.getThreadExecutor().submitCPUTask(new Runnable() { // from class: X.1EyV
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C2303021EyX c2303021EyX2 = BcmConfig.LIZ;
                                    InputStream inputStream2 = inputStream;
                                    try {
                                        BtmSetting.LIZLLL.getClass();
                                        Object objFromJson = BtmSetting.LIZ().fromJson((Reader) new InputStreamReader(inputStream2), (Class<Object>) C2303021EyX.class);
                                        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "BtmSetting.gson.fromJson…mConfigModel::class.java)");
                                        BcmConfig.LIZ = (C2303021EyX) objFromJson;
                                        ALogger.INSTANCE.bcm("BcmConfig", false, AFLambdaS348S0000000_50.get$arr$(13));
                                        BcmConfig.LIZIZ.set(3);
                                        BtmDebugTool.INSTANCE.initBcmConfigAbility(new C2303011EyW());
                                        BcmConfig.LIZJ();
                                    } catch (JsonParseException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.bc.im.con1.BcmConfig", "parseGecko", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                                        ALogger.INSTANCE.bcm("BcmConfig", false, new ALambdaS843S0100000_12(e, 3));
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("load bcm error, fetch status: ");
                                        sb.append(BcmConfig.LIZIZ.get());
                                        C2304061F0n.LIZIZ(4004, StringBuilderCache.release(sb), null, null, e, null, 188);
                                        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LIZJ() == 1) {
                                            BcmHostDependManager bcmHostDependManager3 = BcmHostDependManager.LJ;
                                            bcmHostDependManager3.getClass();
                                            InterfaceC2302981EyT interfaceC2302981EyT3 = (InterfaceC2302981EyT) BcmHostDependManager.LIZJ.getValue(bcmHostDependManager3, BcmHostDependManager.LIZ[1]);
                                            if (interfaceC2302981EyT3 != null) {
                                                interfaceC2302981EyT3.LIZ();
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.a.bc.im.con1.BcmConfig", "parseGecko", "java/lang/Throwable", ProfileManager.VERSION);
                                        ALogger.INSTANCE.bcm("BcmConfig", false, new ALambdaS843S0100000_12(th2, 4));
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("load bcm error, fetch status: ");
                                        sb2.append(BcmConfig.LIZIZ.get());
                                        C2304061F0n.LIZIZ(4004, StringBuilderCache.release(sb2), null, null, th2, null, 188);
                                    }
                                }
                            }, true);
                        }
                    }
                });
            }
        }
    }
}
