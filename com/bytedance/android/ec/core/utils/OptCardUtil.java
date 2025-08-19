package com.bytedance.android.ec.core.utils;

import X.C345060DXx;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.opt.messagequeue.ForceDoFrameMessage;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.HandlerExecutorServiceImpl;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OptCardUtil {
    public static final OptCardUtil INSTANCE = new OptCardUtil();
    public static final boolean LIZ = ECAppInfoService.INSTANCE.isLocalTest();
    public static final TransmitHandler LIZIZ;
    public static final C345060DXx LIZJ;
    public static final Lazy LIZLLL;
    public static boolean LJ;

    public final boolean getPendingCardOnMeasure() {
        return LJ;
    }

    public final void forceDoFrame() {
        debug(null, "call forceDoFrame");
        ForceDoFrameMessage.INSTANCE.forceDoFrame();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0DXx] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OptCardUtil_<clinit>_uiHandler");
        final TransmitHandler transmitHandler2 = transmitHandler;
        LIZIZ = transmitHandler2;
        LIZJ = new HandlerExecutorServiceImpl(transmitHandler2) { // from class: X.0DXx
            @Override // com.facebook.common.executors.HandlerExecutorServiceImpl, java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                if (runnable != null) {
                    if (isHandlerThread()) {
                        runnable.run();
                    } else {
                        AsyncStackHandler.postAtFrontOfQueue(OptCardUtil.LIZIZ, runnable);
                    }
                }
            }
        };
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(161));
    }

    public final void setPendingCardOnMeasure(boolean z) {
        LJ = z;
    }

    public final void changeFrescoExecutor(Object controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        try {
            Lazy lazy = LIZLLL;
            Field field = (Field) lazy.getValue();
            if (field != null) {
                field.set(controller, LIZJ);
            }
            if (((Field) lazy.getValue()) != null) {
                debug("image", "change executor success");
            } else {
                debug("image", "change executor fail: field is null");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.opt14", "chafre4exe2", "java/lang/Exception", ProfileManager.VERSION);
            debug("image", "change executor fail " + e);
        }
    }

    @JvmStatic
    public static final void debug(String str, String msg) {
        String strRelease;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ) {
            ECLogService eCLogService = ECLogService.INSTANCE;
            if (str == null) {
                strRelease = "ec-opt-card";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ec-opt-card_");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            }
            eCLogService.tag(strRelease).i(msg);
        }
    }
}
