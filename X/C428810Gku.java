package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* renamed from: X.0Gku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428810Gku {
    public static Object LIZ(String str, final String str2, Continuation continuation) {
        final Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        final Bitmap.Config config = Bitmap.Config.ARGB_8888;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (VEUtils.getVideoFrames(str, new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0Gkt
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                if (C1120920fAN.LIZLLL(75, compressFormat, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new File(str2))) {
                    Continuation<Boolean> continuation2 = safeContinuation;
                    Boolean bool = Boolean.TRUE;
                    Result.m1866constructorimpl(bool);
                    continuation2.resumeWith(bool);
                    return false;
                }
                Continuation<Boolean> continuation3 = safeContinuation;
                Boolean bool2 = Boolean.FALSE;
                Result.m1866constructorimpl(bool2);
                continuation3.resumeWith(bool2);
                return false;
            }
        }) != 0) {
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            Result.m1866constructorimpl(boolBoxBoolean);
            safeContinuation.resumeWith(boolBoxBoolean);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
