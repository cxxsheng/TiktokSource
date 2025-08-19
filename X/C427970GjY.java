package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.android.vesdk.VEUtils;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* renamed from: X.0GjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427970GjY {
    public static final Object LIZ(String str, final Bitmap.Config config, Continuation<? super Bitmap> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (VEUtils.getVideoFrames(str, new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0GjX
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                Continuation<Bitmap> continuation2 = safeContinuation;
                Result.m1866constructorimpl(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                continuation2.resumeWith(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                return false;
            }
        }) != 0) {
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
