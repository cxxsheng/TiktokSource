package com.bytedance.android.ec.common.impl.image;

import X.C0OL0;
import android.graphics.drawable.Animatable;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.image.IECImageOptService;
import com.bytedance.android.ec.core.imagex.opt.ECImageMainHandlerOpt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSubscriber;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ECImageOptService implements IECImageOptService {
    public static final ECImageOptService INSTANCE = new ECImageOptService();

    @Override // com.bytedance.android.ec.common.api.image.IECImageOptService
    public void initMainHandlerOptConfig() {
        ECImageMainHandlerOpt eCImageMainHandlerOpt = ECImageMainHandlerOpt.LIZ;
        eCImageMainHandlerOpt.getClass();
        ECImageMainHandlerOpt.LJ.getValue(eCImageMainHandlerOpt, ECImageMainHandlerOpt.LIZIZ[0]);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageOptService
    public void onFinalImageSet(String str, Object obj, Animatable animatable, ImageRequest imageRequest, Map<?, ?> map) {
        Object obj2;
        if (map != null) {
            obj2 = map.get("scene_tag");
        } else {
            obj2 = null;
        }
        C0OL0.LIZ(obj, imageRequest, obj2);
    }

    @Override // com.bytedance.android.ec.common.api.image.IECImageOptService
    public boolean notifyDataSubscriber(DataSubscriber<?> dataSubscriber, Executor executor, boolean z, boolean z2, Object obj) {
        Intrinsics.checkNotNullParameter(dataSubscriber, "dataSubscriber");
        Intrinsics.checkNotNullParameter(executor, "executor");
        ECImageMainHandlerOpt eCImageMainHandlerOpt = ECImageMainHandlerOpt.LIZ;
        eCImageMainHandlerOpt.getClass();
        boolean zLIZ = false;
        if (((Boolean) ECImageMainHandlerOpt.LIZLLL.getValue()).booleanValue() && !z && !z2 && (dataSubscriber instanceof BaseDataSubscriber) && (executor instanceof UiThreadImmediateExecutorService)) {
            try {
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ECImageMainHandlerOpt_isMainThread");
                if (threadCurrentThread != ThreadMethodProxy.getLooperThread(transmitHandler.getLooper())) {
                    zLIZ = eCImageMainHandlerOpt.LIZ((BaseDataSubscriber) dataSubscriber, obj);
                    return zLIZ;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.op.eci3", "nodsub6", "java/lang/Throwable", ProfileManager.VERSION);
                Ensure.ensureNotReachHere(th);
            }
        }
        return zLIZ;
    }
}
