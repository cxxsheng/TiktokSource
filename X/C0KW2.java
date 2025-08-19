package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.FileNotFoundException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.0KW2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KW2 {
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0KVz] */
    public static final Object LIZ(Context context, String str, Continuation<? super Bitmap> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final ?? r2 = new C0KW1() { // from class: X.0KVz
            @Override // X.C0KW1
            public final void onFail() {
                CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl;
                Object objCreateFailure = ResultKt.createFailure(new FileNotFoundException("preload bitmap error"));
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation.resumeWith(objCreateFailure);
            }

            @Override // X.C0KW1
            public final void onSuccess(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl;
                Result.m1866constructorimpl(bitmap);
                cancellableContinuation.resumeWith(bitmap);
            }
        };
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0KW0
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                r2.onFail();
                CrashlyticsWrapper.log("ElderModeDialogController", "bitmap preload failed, image url illegal");
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap != null) {
                    r2.onSuccess(bitmap);
                    CrashlyticsWrapper.log("ElderModeDialogController", "bitmap preload successful");
                } else {
                    r2.onFail();
                    CrashlyticsWrapper.log("ElderModeDialogController", "bitmap preload failed, bitmap = null");
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
