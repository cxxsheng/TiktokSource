package com.bytedance.android.livesdk.chatroom.ui.framework.widget.util;

import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.chatroom.ui.framework.widget.util.BlackFrameDetectionUtil$isBitmapMostlyBlack$1$deferred$1", f = "BlackFrameDetectionUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BlackFrameDetectionUtil$isBitmapMostlyBlack$1$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ int $i;
    public final /* synthetic */ int $j;
    public final /* synthetic */ int $partHeight;
    public final /* synthetic */ int $partWidth;
    public final /* synthetic */ Ref.IntRef $sample;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlackFrameDetectionUtil$isBitmapMostlyBlack$1$deferred$1(int i, int i2, int i3, int i4, Bitmap bitmap, Ref.IntRef intRef, Continuation<? super BlackFrameDetectionUtil$isBitmapMostlyBlack$1$deferred$1> continuation) {
        super(2, continuation);
        this.$i = i;
        this.$partWidth = i2;
        this.$j = i3;
        this.$partHeight = i4;
        this.$bitmap = bitmap;
        this.$sample = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BlackFrameDetectionUtil$isBitmapMostlyBlack$1$deferred$1(this.$i, this.$partWidth, this.$j, this.$partHeight, this.$bitmap, this.$sample, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = this.$i;
            int i3 = this.$partWidth;
            int i4 = i2 * i3;
            int i5 = (i2 + 1) * i3;
            int i6 = this.$j;
            int i7 = this.$partHeight;
            int i8 = i6 * i7;
            int i9 = (i6 + 1) * i7;
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(this.$bitmap, i4, i8) == 0) {
                i = 0;
            } else {
                i = ViewCompat.MEASURED_STATE_MASK;
            }
            while (i4 < i5) {
                while (i8 < i9) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(this.$bitmap, i4, i8) != i) {
                        return Boxing.boxBoolean(false);
                    }
                    i8 += this.$sample.element;
                }
                i4 += this.$sample.element;
            }
            return Boxing.boxBoolean(true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
