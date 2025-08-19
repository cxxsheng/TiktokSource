package X;

import android.graphics.Bitmap;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESize;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* renamed from: X.0vqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762200vqh {
    public static final Object LIZ(VERecorder vERecorder, C777830UWk c777830UWk, Continuation<? super Bitmap> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        InterfaceC1756500vhV interfaceC1756500vhV = new InterfaceC1756500vhV() { // from class: X.0vtw
            @Override // X.InterfaceC1756500vhV
            public final void LIZ(int i, int i2, Bitmap bitmap) {
                C1771850w6G.LJI("NowCameraRecorder", "VE#shotScreen callback width=" + i + " height=" + i2);
                try {
                    Continuation<Bitmap> continuation2 = safeContinuation;
                    Result.m1866constructorimpl(bitmap);
                    continuation2.resumeWith(bitmap);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.rec1.in.VEContinuationAdapterKt$shotScreen$2$callback$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                    C1771850w6G.LJIIJ("NowCameraRecorder", "VE#shotScreen resume exception " + e.getMessage());
                }
            }
        };
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shootConfig veFacing = ");
        sb.append(-1);
        sb.append(", width = ");
        sb.append(c777830UWk.LIZ);
        sb.append(", height = ");
        sb.append(c777830UWk.LIZIZ);
        sb.append(", needDelay = ");
        sb.append(c777830UWk.LJFF);
        log.d("shotScreenWithCallback", StringBuilderCache.release(sb));
        C1759690vme c1759690vme = new C1759690vme();
        c1759690vme.LIZ.LJJI = -1;
        VESize vESize = new VESize(c777830UWk.LIZ, c777830UWk.LIZIZ);
        VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
        vEGetFrameSettings.LIZIZ = vESize;
        vEGetFrameSettings.LJ = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        vEGetFrameSettings.LJIIIIZZ = interfaceC1756500vhV;
        vEGetFrameSettings.LJIILL = c777830UWk.LJFF;
        vERecorder.LJ(vEGetFrameSettings);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
